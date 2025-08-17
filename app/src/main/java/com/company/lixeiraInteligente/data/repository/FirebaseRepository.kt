package com.company.lixeiraInteligente.data.repository

import android.util.Log
import com.company.lixeiraInteligente.data.model.Lixeira
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class FirebaseRepository {

    private val db = Firebase.firestore


    fun fetchLixeiras(callback: (List<Lixeira>) -> Unit) {
        db.collection("Localizacao") // <--- nome correto da coleção
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("FirebaseRepository", "Erro ao buscar lixeiras", error)
                    callback(emptyList())
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val lista = snapshot.documents.mapNotNull { it.toObject(Lixeira::class.java) }
                    Log.d("FirebaseRepository", "Lixeiras carregadas: ${lista.size}")
                    callback(lista)
                }
            }
    }


}
