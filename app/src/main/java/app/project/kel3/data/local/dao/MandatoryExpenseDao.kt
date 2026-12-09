package app.project.kel3.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import app.project.kel3.data.local.entity.MandatoryExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MandatoryExpenseDao {
    @Query("SELECT * FROM mandatory_expenses ORDER BY isDefaultTemplate DESC, id ASC")
    fun observeAll(): Flow<List<MandatoryExpenseEntity>>

    @Query("SELECT COUNT(*) FROM mandatory_expenses")
    suspend fun countAll(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<MandatoryExpenseEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: MandatoryExpenseEntity)

    @Update
    suspend fun updateAll(items: List<MandatoryExpenseEntity>)

    @Query("DELETE FROM mandatory_expenses WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM mandatory_expenses")
    suspend fun deleteAll()
}
