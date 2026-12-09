package app.project.kel3.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_expenses")
data class DailyExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val amount: Long,
    val dateMillis: Long,
    val categoryKey: String = "makan",
    val createdAtMillis: Long = System.currentTimeMillis(),
)
