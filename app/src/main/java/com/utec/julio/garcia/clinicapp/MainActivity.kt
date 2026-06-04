package com.utec.julio.garcia.clinicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.utec.julio.garcia.clinicapp.data.ClinicDatabase
import com.utec.julio.garcia.clinicapp.ui.ClinicViewModel
import com.utec.julio.garcia.clinicapp.ui.RegistroPacienteScreen

class MainActivity : ComponentActivity() {

    private val clinicViewModel: ClinicViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val database = ClinicDatabase.obtenerBaseDatos(applicationContext)
                return ClinicViewModel(database.clinicDao()) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 👇 Invocamos la pantalla pasándole el ViewModel directamente
                    RegistroPacienteScreen(viewModel = clinicViewModel)
                }
            }
        }
    }
}