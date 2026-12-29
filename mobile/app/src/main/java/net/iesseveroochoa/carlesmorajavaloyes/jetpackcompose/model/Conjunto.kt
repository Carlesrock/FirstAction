package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import java.time.LocalDateTime


data class Conjunto (
    val id: Int,
    val usuarioId: Int,
    val nombre:String,
    val fecha: LocalDateTime = LocalDateTime.now(),
    val prendas: List<Prenda>,
   // val ocasion:
    val estacion: Estaciones?
)