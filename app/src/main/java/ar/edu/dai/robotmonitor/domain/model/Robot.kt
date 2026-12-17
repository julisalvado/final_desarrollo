
package ar.edu.dai.robotmonitor.domain.model

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
)
