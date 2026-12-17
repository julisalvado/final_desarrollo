
package ar.edu.dai.robotmonitor.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.usecase.GetOperatorUseCase
import ar.edu.dai.robotmonitor.domain.usecase.ObserveRobotsUseCase
import ar.edu.dai.robotmonitor.domain.usecase.RequestOperationUseCase
import ar.edu.dai.robotmonitor.domain.usecase.UpdateFleetUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RobotUiState(
    val robots: List<Robot> = emptyList(),
    val loading: Boolean = false,
    val message: String = "Cargando flota...",
    val hasSuccessfulSync: Boolean = false,
    val syncError: String? = null,
    val operatorLoading: Boolean = false,
    val operatorMessage: String = "Sin consulta",
    val operationsInProgress: Set<String> = emptySet(),
    val operationMessage: String = "Sin solicitudes",
    val showCriticalOnly: Boolean = false
)

class RobotViewModel(
    private val observeRobotsUseCase: ObserveRobotsUseCase,
    private val updateFleetUseCase: UpdateFleetUseCase,
    private val getOperatorUseCase: GetOperatorUseCase,
    private val requestOperationUseCase: RequestOperationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RobotUiState())
    val uiState: StateFlow<RobotUiState> = _uiState.asStateFlow()

    init {
        observarRobots()
    }

    private fun observarRobots() {
        viewModelScope.launch {
            observeRobotsUseCase().collect { robots ->
                _uiState.value = _uiState.value.copy(
                    robots = robots
                )
                actualizarMensajeFlota()
            }
        }
    }

    fun cambiarFiltroCriticos(activar: Boolean) {
        _uiState.value = _uiState.value.copy(
            showCriticalOnly = activar
        )
    }

    fun actualizarFlota() {
        if (_uiState.value.loading) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                loading = true,
                message = "Actualizando flota...",
                syncError = null
            )

            try {
                val result = updateFleetUseCase()

                result.onSuccess {
                    _uiState.value = _uiState.value.copy(
                        hasSuccessfulSync = true,
                        syncError = null
                    )
                }.onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        syncError = error.message ?: "Error desconocido"
                    )
                }

            } catch (e: CancellationException) {
                throw e
            } finally {
                _uiState.value = _uiState.value.copy(
                    loading = false
                )
                actualizarMensajeFlota()
            }
        }
    }

    private fun actualizarMensajeFlota() {
        val state = _uiState.value

        val message = when {
            state.loading && !state.hasSuccessfulSync ->
                "Cargando flota..."

            state.syncError != null && state.robots.isEmpty() ->
                "Error al consultar la flota. No hay datos almacenados."

            state.syncError != null ->
                "Error al actualizar. Se conservan los ${state.robots.size} robots almacenados."

            !state.hasSuccessfulSync ->
                "Esperando la primera consulta..."

            state.robots.isEmpty() ->
                "Flota vacía confirmada."

            else ->
                "Robots disponibles: ${state.robots.size}"
        }

        _uiState.value = _uiState.value.copy(
            message = message
        )
    }

    fun consultarOperador() {
        if (_uiState.value.operatorLoading) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                operatorLoading = true,
                operatorMessage = "Consultando operador..."
            )

            try {
                val result = getOperatorUseCase()

                result.onSuccess { operator ->
                    _uiState.value = _uiState.value.copy(
                        operatorMessage =
                            "${operator.name} (${operator.username})"
                    )
                }.onFailure {
                    _uiState.value = _uiState.value.copy(
                        operatorMessage = "No se pudo consultar el operador."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } finally {
                _uiState.value = _uiState.value.copy(
                    operatorLoading = false
                )
            }
        }
    }

    fun solicitarOperacion(id: String) {
        val state = _uiState.value

        // Verificar que el robot exista.
        val robot = state.robots.find { it.id == id } ?: return

        // Evitar solicitudes duplicadas.
        if (id in state.operationsInProgress) {
            _uiState.value = state.copy(
                operationMessage = "Ya hay una solicitud en curso para $id."
            )
            return
        }

        // Validar estado.
        if (robot.status != "IDLE") {
            _uiState.value = state.copy(
                operationMessage = "Solicitud no permitida para $id: el robot no está en estado IDLE."
            )
            return
        }

        // Validar batería.
        if (robot.battery < 20) {
            _uiState.value = state.copy(
                operationMessage = "Solicitud no permitida para $id: batería inferior al 20%."
            )
            return
        }

        // Validar antigüedad de telemetría.
        val age = System.currentTimeMillis() - robot.updatedAt

        if (age > 30_000L || age < 0L) {
            _uiState.value = state.copy(
                operationMessage = "Solicitud no permitida para $id: telemetría desactualizada."
            )
            return
        }

        // Reservar el robot inmediatamente, antes de iniciar la corrutina.
        _uiState.value = _uiState.value.copy(
            operationsInProgress = _uiState.value.operationsInProgress + id,
            operationMessage = "Solicitud en curso para $id..."
        )

        viewModelScope.launch {
            try {
                val result = requestOperationUseCase(id)

                result.onSuccess { reply ->
                    _uiState.value = _uiState.value.copy(
                        operationMessage = if (reply.accepted) {
                            "Solicitud aceptada para $id. ${reply.detail} La aceptación no confirma ejecución física."
                        } else {
                            "Solicitud rechazada para $id. ${reply.detail}"
                        }
                    )
                }.onFailure {
                    _uiState.value = _uiState.value.copy(
                        operationMessage = "Resultado desconocido para $id por falla de comunicación. No se reintentará automáticamente."
                    )
                }

            } catch (e: CancellationException) {
                throw e
            } finally {
                _uiState.value = _uiState.value.copy(
                    operationsInProgress =
                        _uiState.value.operationsInProgress - id
                )
            }
        }
    }
}
