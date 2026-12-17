
package ar.edu.dai.robotmonitor.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "robots")
data class RobotEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
)