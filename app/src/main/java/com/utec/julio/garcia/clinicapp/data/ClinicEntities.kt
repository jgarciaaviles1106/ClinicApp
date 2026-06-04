package com.utec.julio.garcia.clinicapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(tableName = "pacientes")
data class Paciente(
    @PrimaryKey(autoGenerate = true) val pacienteId: Long = 0,
    val nombres: String,
    val apellidos: String,
    val fechaNacimiento: String,
    val telefono: String,
    val historialMedico: String = ""
)

@Entity(
    tableName = "citas",
    foreignKeys = [
        ForeignKey(
            entity = Paciente::class,
            parentColumns = ["pacienteId"],
            childColumns = ["pacienteId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Cita(
    @PrimaryKey(autoGenerate = true) val citaId: Long = 0,
    val pacienteId: Long,
    val fecha: String,      // Formato "YYYY-MM-DD"
    val hora: String,       // Formato "HH:MM"
    val motivo: String,
    val estado: String = "Pendiente" // Pendiente, Completada, Cancelada
)