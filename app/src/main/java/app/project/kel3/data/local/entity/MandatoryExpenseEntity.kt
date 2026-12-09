package app.project.kel3.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mandatory_expenses")
data class MandatoryExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val amount: Long,
    val categoryKey: String,
    val isSelected: Boolean = true,
    val isDefaultTemplate: Boolean = false,
)
