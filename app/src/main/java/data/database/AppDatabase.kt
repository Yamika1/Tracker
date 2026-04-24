package data.database

import data.dao.ExpenseDao
import data.dao.MonthlyDao
import data.dao.UserDao
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tracker.data.MonthlyGoal
import android.content.Context
import androidx.room.Database
import com.example.tracker.data.User
import com.example.tracker.data.Expense

@Database(
    entities=[User::class,Expense::class,MonthlyGoal::class],
    version=1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun monthlyGoal() : MonthlyDao

    companion object{
        @Volatile
        private var INSTANCE:AppDatabase? = null

        fun getDatabase(context:Context):AppDatabase{
            return INSTANCE?:synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tracker_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}