package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import androidx.compose.ui.graphics.Color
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
            foto_prenda = "https://auctions.afimg.jp/j1089432070/ya/image/j1089432070.1.jpg"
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
            foto_prenda = "https://www.bing.com/images/search?view=detailV2&ccid=l8EzxXQp&id=A6D573E38EAD1586A7E37B33F48BDF3A85B9BDBE&thid=OIP.l8EzxXQpiuJQsHkhvCwiIQHaJ4&mediaurl=https%3a%2f%2fsakazen-online-cdn.cbpaas.net%2fw%2fassets%2fproducts%2f7674206010%2f7674206010-15-1.jpg&cdnurl=https%3a%2f%2fth.bing.com%2fth%2fid%2fR.97c133c574298ae250b07921bc2c2221%3frik%3dvr25hTrfi%252fQzew%26pid%3dImgRaw%26r%3d0&exph=1000&expw=750&q=amiparis&FORM=IRPRST&ck=2038C09B8C14809802D22E89E023C134&selectedIndex=43&itb=0"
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
            foto_prenda = "https://sakazen-online-cdn.cbpaas.net/w/assets/products/7589221240/7589221240-15-2.jpg?type=img&quality=80"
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
            foto_prenda = "https://tse1.mm.bing.net/th/id/OIP.dGF26P2Va_GQABHlsuc-5QHaJQ?r=0&rs=1&pid=ImgDetMain&o=7&rm=3"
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
            foto_prenda = "https://www.bing.com/images/search?view=detailV2&ccid=iynsywwt&id=1AD3BB13C5B410ED373B36BFC0F12707ACDA82FF&thid=OIP.iynsywwtYGCfAmQ6HxHFRQHaJ4&mediaurl=https%3a%2f%2fimg.giglio.com%2fimages%2fprodZoom%2fB89075.045_1.jpg&cdnurl=https%3a%2f%2fth.bing.com%2fth%2fid%2fR.8b29eccb0c2d60609f02643a1f11c545%3frik%3d%252f4LarAcn8cC%252fNg%26pid%3dImgRaw%26r%3d0&exph=1500&expw=1125&q=amiparis&FORM=IRPRST&ck=A1ADEF11E358977C3F7ECAEB62E45BD3&selectedIndex=9&itb=0"
        )
    )


    /*
    Método for getting all the clothes
     */

    fun getAllClothes(): List<Clothe> {
        return exampleClothes.toList()
    }

    //Method for getting a clothe by id
    fun getClotheById(id: Int): Clothe? {
        return exampleClothes.find { it.id == id }
    }


}
