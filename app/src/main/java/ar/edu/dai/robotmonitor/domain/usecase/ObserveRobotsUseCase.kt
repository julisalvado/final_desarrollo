
package ar.edu.dai.robotmonitor.domain.usecase

import ar.edu.dai.robotmonitor.domain.repository.RobotRepository

class ObserveRobotsUseCase(
    private val repository: RobotRepository
) {
    operator fun invoke() = repository.observarRobots()
}
