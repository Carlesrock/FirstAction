package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import androidx.compose.ui.graphics.Color
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Clothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Stations
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Styles

object ClotheRepository {
    private val exampleClothes = mutableListOf(
        Clothe(
            id = 1,
            usuario_id = 1,
            nombre = "Camiseta básica",
            color = Color.White,
            marca = "First Action",
            rando_temperatura_id = 1,
            categoria_id = 1,
            impermeable = false,
            estilo = Styles.DAILYSTYLE,
            material = "Algodón",
            estacion = Stations.SUMMER,
            foto_prenda = R.drawable.noimage_icon
        ),
        Clothe(
            id = 2,
            usuario_id = 1,
            nombre = "Chaqueta vaquera",
            color = Color(0xFF3F51B5),
            marca = "Denim Co.",
            rando_temperatura_id = 2,
            categoria_id = 2,
            impermeable = false,
            estilo = Styles.STREETSTYLE,
            material = "Denim",
            estacion = Stations.SPRING,
            foto_prenda = R.drawable.noimage_icon
        ),
        Clothe(
            id = 3,
            usuario_id = 1,
            nombre = "Abrigo de lana",
            color = Color(0xFF424242),
            marca = "North Wear",
            rando_temperatura_id = 3,
            categoria_id = 3,
            impermeable = false,
            estilo = Styles.WORKSTYLE,
            material = "Lana",
            estacion = Stations.WINTER,
            foto_prenda = R.drawable.noimage_icon
        ),
        Clothe(
            id = 4,
            usuario_id = 1,
            nombre = "Chubasquero",
            color = Color(0xFF77816A),
            marca = "Rainy Day",
            rando_temperatura_id = 2,
            categoria_id = 4,
            impermeable = true,
            estilo = Styles.DAILYSTYLE,
            material = "Poliéster",
            estacion = Stations.AUTUMN,
            foto_prenda = R.drawable.noimage_icon
        ),
        Clothe(
            id = 5,
            usuario_id = 1,
            nombre = "Sudadera con capucha",
            color = Color(0xFFB85F40),
            marca = "Urban Fit",
            rando_temperatura_id = 2,
            categoria_id = 5,
            impermeable = false,
            estilo = Styles.STREETSTYLE,
            material = "Felpa de algodón",
            estacion = Stations.AUTUMN,
            foto_prenda = R.drawable.noimage_icon
        )
    )


    /*
    Método for getting all the clothes
     */

    fun getAllClothes(): List<Clothe> {
        return exampleClothes.toList();
    }

    //Method for getting a clothe by Id
    fun getClotheById(id: Int): Clothe? {
        return exampleClothes.find { it.id == id }
    }


}
