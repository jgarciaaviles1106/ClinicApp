package com.utec.julio.garcia.clinicapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utec.julio.garcia.clinicapp.data.ClinicDao
import com.utec.julio.garcia.clinicapp.data.Paciente
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ClinicViewModel(private val clinicDao: ClinicDao) : ViewModel() {

    // Observa la lista de todos los pacientes en tiempo real desde la base de datos
    val listaPacientes: StateFlow<List<Paciente>> = clinicDao.obtenerTodosLosPacientes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Función para registrar un nuevo paciente usando Corrutinas
    fun agregarPaciente(nombres: String, apellidos: String, fechaNacimiento: String, telefono: String) {
        viewModelScope.launch {
            val nuevoPaciente = Paciente(
                nombres = nombres,
                apellidos = apellidos,
                fechaNacimiento = fechaNacimiento,
                telefono = telefono
            )
            clinicDao.insertarPaciente(nuevoPaciente)
        }
    }
}