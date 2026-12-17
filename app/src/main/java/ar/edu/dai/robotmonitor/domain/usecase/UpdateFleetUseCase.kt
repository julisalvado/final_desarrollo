
package ar.edu.dai.robotmonitor.domain.usecase

import ar.edu.dai.robotmonitor.domain.repository.RobotRepository

class UpdateFleetUseCase(
    private val repository: RobotRepository
) {
    suspend operator fun invoke() = repository.actualizarFlota()
}
