
package ar.edu.dai.robotmonitor.domain.repository

import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.model.Operator
import ar.edu.dai.robotmonitor.domain.model.OperationResult
import kotlinx.coroutines.flow.Flow

interface RobotRepository {

    fun observarRobots(): Flow<List<Robot>>

    suspend fun actualizarFlota(): Result<Int>

    suspend fun consultarOperador(): Result<Operator>

    suspend fun solicitarOperacion(id: String): Result<OperationResult>
}
