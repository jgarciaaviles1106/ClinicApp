package com.utec.julio.garcia.clinicapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Paciente::class, Cita::class], version = 1, exportSchema = false)
abstract class ClinicDatabase : RoomDatabase() {

    abstract fun clinicDao(): ClinicDao

    companion object {
        @Volatile
        private var Instance: ClinicDatabase? = null

        fun obtenerBaseDatos(context: Context): ClinicDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    ClinicDatabase::class.java,
                    "clinic_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
