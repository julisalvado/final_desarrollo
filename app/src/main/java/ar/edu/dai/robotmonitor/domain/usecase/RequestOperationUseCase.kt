
package ar.edu.dai.robotmonitor.domain.usecase

import ar.edu.dai.robotmonitor.domain.repository.RobotRepository

class RequestOperationUseCase(
    private val repository: RobotRepository
) {
    suspend operator fun invoke(id: String) =
        repository.solicitarOperacion(id)
}
