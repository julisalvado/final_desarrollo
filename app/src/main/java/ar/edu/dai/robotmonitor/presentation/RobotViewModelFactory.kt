
package ar.edu.dai.robotmonitor.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ar.edu.dai.robotmonitor.domain.repository.RobotRepository
import ar.edu.dai.robotmonitor.domain.usecase.GetOperatorUseCase
import ar.edu.dai.robotmonitor.domain.usecase.ObserveRobotsUseCase
import ar.edu.dai.robotmonitor.domain.usecase.RequestOperationUseCase
import ar.edu.dai.robotmonitor.domain.usecase.UpdateFleetUseCase

class RobotViewModelFactory(
    private val repository: RobotRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(RobotViewModel::class.java)) {

            val viewModel = RobotViewModel(
                observeRobotsUseCase = ObserveRobotsUseCase(repository),
                updateFleetUseCase = UpdateFleetUseCase(repository),
                getOperatorUseCase = GetOperatorUseCase(repository),
                requestOperationUseCase = RequestOperationUseCase(repository)
            )

            @Suppress("UNCHECKED_CAST")
            return viewModel as T
        }

        throw IllegalArgumentException(
            "ViewModel desconocido: ${modelClass.name}"
        )
    }
}
