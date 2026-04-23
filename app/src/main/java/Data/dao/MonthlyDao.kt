package Data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.tracker.data.MonthlyGoal

@Dao
interface MonthlyDao {
    @Insert
    suspend fun insertGoal(expense: MonthlyGoal)

    @Update()
    suspend fun updateGoal():List<MonthlyGoal>

    @Query("SELECT * FROM monthly_goals LIMIT 1")
    suspend fun getGoal():MonthlyGoal?
}