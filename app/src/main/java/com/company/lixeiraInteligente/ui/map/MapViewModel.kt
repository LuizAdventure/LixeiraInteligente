package com.company.lixeiraInteligente.ui.map

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.company.lixeiraInteligente.data.model.Lixeira
import com.google.firebase.firestore.FirebaseFirestore

class MapViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    private val _lixeiras = MutableLiveData<List<Lixeira>>()
    val lixeiras: LiveData<List<Lixeira>> = _lixeiras

    fun carregarLixeiras() {
        db.collection("Localizacao")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.map { doc ->
                    val latitude = doc.get("Latitude")?.toString()?.toDoubleOrNull() ?: 0.0
                    val longitude = doc.get("Longitude")?.toString()?.toDoubleOrNull() ?: 0.0
                    val nivel = doc.get("Nivel")?.toString()?.toIntOrNull() ?: 0
                    val nome = doc.getString("Nome") ?: "Sem nome"
                    val tipo = doc.getString("Tipo") ?: "Desconhecido"

                    Lixeira(
                        id = doc.id,
                        latitude = latitude,
                        longitude = longitude,
                        nivel = nivel,
                        nome = nome,
                        tipo = tipo
                    )
                }
                _lixeiras.value = lista
                Log.d("MapViewModel", "Lixeiras carregadas: ${lista.size}")
            }
            .addOnFailureListener { e ->
                Log.e("MapViewModel", "Erro ao buscar lixeiras", e)
            }
    }

}
