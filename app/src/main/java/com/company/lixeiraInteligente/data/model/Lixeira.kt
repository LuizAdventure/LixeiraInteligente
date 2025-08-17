package com.company.lixeiraInteligente.data.model

import com.google.firebase.firestore.PropertyName

data class Lixeira(
    val id: String = "",
    @PropertyName("Latitude") val latitude: Double = 0.0,
    @PropertyName("Longitude") val longitude: Double = 0.0,
    @PropertyName("Nivel") val nivel: Int = 0,
    @PropertyName("Nome") val nome: String = "",
    @PropertyName("Tipo") val tipo: String = ""
)
