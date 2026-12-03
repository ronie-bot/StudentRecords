package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        // Runs only when the database file is first created.
        private val sampleStudents = listOf(
            Student(name = "Ana Reyes", course = "BSIT", yearLevel = 1),
            Student(name = "Ben Santos", course = "BSCS", yearLevel = 2),
            Student(name = "Carla Lim", course = "BSIT", yearLevel = 3),
            Student(name = "Dino Cruz", course = "BSIS", yearLevel = 4),
            Student(name = "Ella Tan", course = "BSCS", yearLevel = 5)
        )

        // Runs only when the database file is first created.
        private val seedCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                sampleStudents.forEach {
                    db.execSQL(
                        "INSERT INTO students (name, course, yearLevel) VALUES (?, ?, ?)",
                        arrayOf<Any>(it.name, it.course, it.yearLevel)
                    )
                }
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                ).addCallback(seedCallback).build().also { INSTANCE = it }
            }
    }
}
