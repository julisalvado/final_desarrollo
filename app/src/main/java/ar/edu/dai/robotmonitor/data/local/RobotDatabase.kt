
package ar.edu.dai.robotmonitor.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [RobotEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RobotDatabase : RoomDatabase() {

    abstract fun robotDao(): RobotDao

    companion object {

        @Volatile
        private var instance: RobotDatabase? = null

        fun get(context: Context): RobotDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    RobotDatabase::class.java,
                    "robots.db"
                ).build().also {
                    instance = it
                }
            }
        }
    }
}