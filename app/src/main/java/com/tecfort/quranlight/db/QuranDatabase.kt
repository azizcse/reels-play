package com.tecfort.quranlight.db
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tecfort.quranlight.dao.QuranDao
import com.tecfort.quranlight.entity.Ayah
import com.tecfort.quranlight.entity.Surah
import java.io.File
import java.io.FileOutputStream

@Database(
    entities = [Surah::class, Ayah::class],
    version = 1,
    exportSchema = false
)
abstract class QuranDatabase : RoomDatabase() {
    abstract fun quranDao(): QuranDao

    companion object {
        @Volatile
        private var INSTANCE: QuranDatabase? = null
        private const val DATABASE_NAME = "quran_main.db"

        fun getInstance(context: Context): QuranDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = buildDatabase(context)
                INSTANCE = instance
                instance
            }
        }

        private fun buildDatabase(context: Context): QuranDatabase {
            val dbFile = context.getDatabasePath(DATABASE_NAME)

            // Copy database from assets if it doesn't exist
            if (!dbFile.exists()) {
                "Database file not found. Copying from assets.".also { println(it) }
                copyDatabaseFromAssets(context, dbFile)
            }else{
                "Database file found.".also { println(it) }
            }

            return Room.databaseBuilder(
                context.applicationContext,
                QuranDatabase::class.java,
                DATABASE_NAME
            )
                .createFromAsset(DATABASE_NAME)
                .fallbackToDestructiveMigration()
                .build()
        }

        private fun copyDatabaseFromAssets(context: Context, dbFile: File) {
            try {
                dbFile.parentFile?.mkdirs()
                context.assets.open(DATABASE_NAME).use { input ->
                    FileOutputStream(dbFile).use { output ->
                        input.copyTo(output)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}