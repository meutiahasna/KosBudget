package app.project.kel3.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import app.project.kel3.data.local.entity.DailyExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyExpenseDao {
    @Query("SELECT * FROM daily_expenses ORDER BY dateMillis DESC, createdAtMillis DESC, id DESC")
    fun observeAll(): Flow<List<DailyExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: DailyExpenseEntity)

    @Query("DELETE FROM daily_expenses WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM daily_expenses")
    suspend fun deleteAll()
}
