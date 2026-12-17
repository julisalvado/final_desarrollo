
package ar.edu.dai.robotmonitor.data.repository

import androidx.room.withTransaction
import ar.edu.dai.robotmonitor.data.remote.ApiClient
import ar.edu.dai.robotmonitor.data.remote.RobotDto
import ar.edu.dai.robotmonitor.domain.model.Operator
import ar.edu.dai.robotmonitor.domain.model.OperationResult
import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.repository.RobotRepository as RobotRepositoryContract
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.mock.OperatorSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RobotRepository(
    private val apiClient: ApiClient,
    private val database: RobotDatabase
) : RobotRepositoryContract {

    private val dao = database.robotDao()

    override fun observarRobots(): Flow<List<Robot>> {
        return dao.observarTodos().map { entities ->
            entities.map { entity ->
                Robot(
                    id = entity.id,
                    name = entity.name,
                    sector = entity.sector,
                    battery = entity.battery,
                    status = entity.status,
                    updatedAt = entity.updatedAt
                )
            }
        }
    }

    override suspend fun actualizarFlota(): Result<Int> {
        return try {
            val robots = apiClient.api.obtenerRobots()

            val entities = robots.map { robot ->
                RobotEntity(
                    id = robot.id,
                    name = robot.name,
                    sector = robot.sector,
                    battery = robot.battery,
                    status = robot.status,
                    updatedAt = robot.updatedAt
                )
            }

            database.withTransaction {
                dao.eliminarTodos()

                if (entities.isNotEmpty()) {
                    dao.insertarTodos(entities)
                }
            }

            Result.success(entities.size)

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun consultarOperador(): Result<Operator> {
        return try {
            val isPublic =
                apiClient.operatorSource() == OperatorSource.PUBLIC

            val api = if (isPublic) {
                apiClient.publicOperator
            } else {
                apiClient.mockOperator
            }

            val dto = api.consultarOperador()

            Result.success(
                Operator(
                    name = dto.name,
                    username = dto.username
                )
            )

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun solicitarOperacion(
        id: String
    ): Result<OperationResult> {
        return try {
            val reply = apiClient.api.solicitarOperacion(id)

            Result.success(
                OperationResult(
                    accepted = reply.accepted,
                    detail = reply.detail
                )
            )

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
