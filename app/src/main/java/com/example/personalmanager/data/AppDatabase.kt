package com.example.personalmanager.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [TaskEntity::class, TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "personal_manager.db"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val instance = getInstance(context)
                                seedInitialData(instance)
                            }
                        }
                    })
                    .build()
                    .also { INSTANCE = it }
            }
        }

        private suspend fun seedInitialData(db: AppDatabase) {
            val now = System.currentTimeMillis()
            val hour = 3_600_000L
            val day = 86_400_000L

            db.taskDao().insertAll(
                listOf(
                    TaskEntity(title = "Ôn tập kiểm tra giữa kỳ", contextType = "STUDY", dueTime = now + day, remindBeforeMin = 15),
                    TaskEntity(title = "Nộp báo cáo môn học", contextType = "WORK", dueTime = now + 2 * day, remindBeforeMin = 30),
                    TaskEntity(title = "Dọn phòng & mua đồ dùng", contextType = "PERSONAL", dueTime = now + 3 * day + 3 * hour, remindBeforeMin = 15)
                )
            )

            db.transactionDao().insertAll(
                listOf(
                    TransactionEntity(amount = 1_500_000.0, type = "INCOME", category = "Làm thêm", note = "Phụ cấp / làm thêm tuần", date = now - 2 * day),
                    TransactionEntity(amount = 120_000.0, type = "EXPENSE", category = "Học phí/Tài liệu", note = "In tài liệu & photo", date = now - day),
                    TransactionEntity(amount = 45_000.0, type = "EXPENSE", category = "Ăn uống", note = "Ăn trưa giữa ca", date = now)
                )
            )
        }
    }
}