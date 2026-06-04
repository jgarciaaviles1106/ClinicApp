package com.utec.julio.garcia.clinicapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ClinicDao {

    // Pacientes
    @Query("SELECT * FROM pacientes ORDER BY apellidos ASC")
    fun obtenerTodosLosPacientes(): Flow<List<Paciente>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarPaciente(paciente: Paciente)

    // Citas
    @Query("SELECT * FROM citas ORDER BY fecha ASC, hora ASC")
    fun obtenerTodasLasCitas(): Flow<List<Cita>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCita(cita: Cita)
}