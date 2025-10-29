package com.el.post337

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Entity harus sama dengan tabel yang kamu pakai di Warga.kt
@Database(entities = [Warga::class], version = 1, exportSchema = false)
abstract class AppDatabaseWarga : RoomDatabase() {

    // DAO yang mengakses tabel warga
    abstract fun wargaDao(): WargaDao

    companion object {
        // INSTANCE bersifat volatile agar thread-safe
        @Volatile
        private var INSTANCE: AppDatabaseWarga? = null

        // Fungsi singleton untuk mendapatkan instance database
        fun getDatabase(context: Context): AppDatabaseWarga {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabaseWarga::class.java,
                    "warga_database" // nama file database di penyimpanan
                )
                    .fallbackToDestructiveMigration() // jika ada update versi, reset otomatis
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
