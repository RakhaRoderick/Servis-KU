package com.rakha.servisku.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Pelanggan::class, Perangkat::class, RiwayatServis::class],
    version = 1,
    exportSchema = false
)
abstract class ServisDatabase : RoomDatabase() {

    abstract fun servisDao(): ServisDao

    companion object {
        @Volatile
        private var INSTANCE: ServisDatabase? = null

        fun getDatabase(context: Context): ServisDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ServisDatabase::class.java,
                    "servisku_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
