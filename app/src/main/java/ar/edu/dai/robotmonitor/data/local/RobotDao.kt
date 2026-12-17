
package ar.edu.dai.robotmonitor.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RobotDao {

    @Query("SELECT * FROM robots ORDER BY id")
    fun observarTodos(): Flow<List<RobotEntity>>

    @Query("DELETE FROM robots")
    suspend fun eliminarTodos()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(robots: List<RobotEntity>)
}