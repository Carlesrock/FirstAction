package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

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
    val color: Colores,
    val etiqueta: Estilos,
    val marca: Marca,
    val talla: Tallas,
    val precio: Double,
    val fecha: LocalDate,
    val estacion: Estaciones,
    val estado: Estados,
    val ocasion: Ocasion,
    val comentarios: String,
    val material: Material,
    val detalleCuidado: DetalleCuidado
)