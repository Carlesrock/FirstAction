package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import android.content.Context
import kotlinx.serialization.json.Json

//Utilizo un json
data class Categorias(
    val id: String,
    val nombre:String,
    val hijos: List<Categorias>
)

//Función para cargar el json
fun cargarCategoriaJSON(context: Context):List<Categorias>{
    val jsonFile = context.assets.open("categorias.json")
        .bufferedReader()
        .use { it.readText() }
    return Json.decodeFromString(jsonFile)//TODO() Necesito utilizar el método y guardar los datos de categorias.json y Marcas.json
}
