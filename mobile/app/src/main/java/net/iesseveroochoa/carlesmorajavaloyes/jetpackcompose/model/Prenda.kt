package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Color
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estado
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Etiqueta
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Material
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Ocasion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Talla
import java.time.LocalDate

/**
 * Here is where we add the properties of the object
 * we are using at the app
 */


data class Prenda(
    val id:Int,
    val fotoPrenda:String,
    val nombre:String,
    val usuarioId: Int,
    val categoria: Categorias,
    val color: Color,
    val etiqueta: Etiqueta,
    val marca: Marca,
    val talla: Talla,
    val precio: Double,
    val fecha: LocalDate,
    val estacion: Estacion,
    val estado: Estado,
    val ocasion: Ocasion,
    val comentario: String,
    val material: Material,
    val detalleCuidado: DetalleCuidado
)