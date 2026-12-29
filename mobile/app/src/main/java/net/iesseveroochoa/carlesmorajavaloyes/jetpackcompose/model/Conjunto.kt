package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estilo
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Etiqueta
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Ocasion
import java.time.LocalDateTime


data class Conjunto (
    val id: Int,
    val fotoConjunto:String,
    val usuarioId: Int,
    val nombre:String,
    val fecha: LocalDateTime = LocalDateTime.now(),
    val etiqueta: Etiqueta,
    val prendas: List<Prenda>,
    val ocasion: Ocasion,
    val estilo: Estilo,
    val estacion: Estacion?
)