package app.project.kel3.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budget")
data class BudgetEntity(
    @PrimaryKey val id: Int = 1,
    val monthlyAmount: Long,
    val startDateMillis: Long = 0L,
    val endDateMillis: Long,
    val updatedAtMillis: Long = System.currentTimeMillis(),
)
