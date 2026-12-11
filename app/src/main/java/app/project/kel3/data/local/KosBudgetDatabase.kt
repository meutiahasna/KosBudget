package app.project.kel3.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import app.project.kel3.data.local.dao.BudgetDao
import app.project.kel3.data.local.dao.DailyExpenseDao
import app.project.kel3.data.local.dao.MandatoryExpenseDao
import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.data.local.entity.MandatoryExpenseEntity


@Database(
    entities = [
        BudgetEntity::class,
        MandatoryExpenseEntity::class,
        DailyExpenseEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class KosBudgetDatabase : RoomDatabase() {
    abstract fun budgetDao(): BudgetDao
    abstract fun mandatoryExpenseDao(): MandatoryExpenseDao
    abstract fun dailyExpenseDao(): DailyExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: KosBudgetDatabase? = null

        fun getInstance(context: Context): KosBudgetDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    KosBudgetDatabase::class.java,
                    "kosbudget_database",
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
        }
    }
}
