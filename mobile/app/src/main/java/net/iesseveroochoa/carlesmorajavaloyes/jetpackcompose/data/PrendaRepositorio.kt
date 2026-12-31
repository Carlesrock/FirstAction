package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Categorias
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Color
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.DetalleCuidado
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Favorito
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estado
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Etiqueta
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Marca
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Material
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Ocasion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Talla
import java.time.LocalDate

object PrendaRepositorio {
    private val favoritos = mutableSetOf<Favorito>()

    private val examplePrendas = listOf(
        Prenda(
            id = 1,
            fotoPrenda = "https://auctions.afimg.jp/j1089432070/ya/image/j1089432070.1.jpg",
            nombre = "Camiseta básica",
            usuarioId = 1,
            categoria = Categorias("1", "Camisetas", emptyList()),
            color = Color.BLANCO,
            etiqueta = Etiqueta.MANGA_CORTA,
            marca = Marca(1, "First Action", 5),
            talla = Talla.M,
            precio = 19.99,
            fecha = LocalDate.of(2024, 6, 1),
            estacion = Estacion.VERANO,
            estado = Estado.NUEVO,
            ocasion = Ocasion.CINE,
            comentario = "",
            material = Material.ALGODON,
            detalleCuidado = DetalleCuidado(1, "lavado", "Lavar a máquina")
        ),
        Prenda(
            id = 2,
            fotoPrenda = "https://sakazen-online-cdn.cbpaas.net/w/assets/products/7674206010/7674206010-15-1.jpg",
            nombre = "Chaqueta vaquera",
            usuarioId = 1,
            categoria = Categorias("2", "Chaquetas", emptyList()),
            color = Color.NEGRO,
            etiqueta = Etiqueta.CALLEJERO,
            marca = Marca(2, "Denim Co.", 4),
            talla = Talla.M,
            precio = 59.99,
            fecha = LocalDate.of(2024, 3, 15),
            estacion = Estacion.PRIMAVERA,
            estado = Estado.USADO,
            ocasion = Ocasion.NOCHE,
            comentario = "",
            material = Material.DENIM,
            detalleCuidado = DetalleCuidado(2, "lavado-suave", "Lavar del revés")
        ),
        Prenda(
            id = 3,
            fotoPrenda = "https://sakazen-online-cdn.cbpaas.net/w/assets/products/7589221240/7589221240-15-2.jpg?type=img&quality=80",
            nombre = "Abrigo de lana",
            usuarioId = 1,
            categoria = Categorias("3", "Abrigos", emptyList()),
            color = Color.MORADO,
            etiqueta = Etiqueta.MANGA_LARGA,
            marca = Marca(3, "North Wear", 4),
            talla = Talla.L,
            precio = 119.99,
            fecha = LocalDate.of(2023, 11, 10),
            estacion = Estacion.INVIERNO,
            estado = Estado.USADO,
            ocasion = Ocasion.TRABAJO,
            comentario = "",
            material = Material.LANA,
            detalleCuidado = DetalleCuidado(3, "lavado-seco", "Limpieza en seco")
        ),
        Prenda(
            id = 4,
            fotoPrenda = "https://tse1.mm.bing.net/th/id/OIP.dGF26P2Va_GQABHlsuc-5QHaJQ?r=0&rs=1&pid=ImgDetMain&o=7&rm=3",
            nombre = "Chubasquero",
            usuarioId = 1,
            categoria = Categorias("4", "Chubasqueros", emptyList()),
            color = Color.NARANJA,
            etiqueta = Etiqueta.MANGA_LARGA,
            marca = Marca(4, "Rainy Day", 4),
            talla = Talla.L,
            precio = 44.99,
            fecha = LocalDate.of(2024, 10, 5),
            estacion = Estacion.OTONO,
            estado = Estado.NUEVO,
            ocasion = Ocasion.TRABAJO,
            comentario = "Impermeable",
            material = Material.SINTETICO,
            detalleCuidado = DetalleCuidado(4, "secado-aire", "Secar al aire")
        ),
        Prenda(
            id = 5,
            fotoPrenda = "https://img.giglio.com/images/prodZoom/B89075.045_1.jpg",
            nombre = "Sudadera con capucha",
            usuarioId = 1,
            categoria = Categorias("5", "Sudaderas", emptyList()),
            color = Color.MARRON,
            etiqueta = Etiqueta.CALLEJERO,
            marca = Marca(5, "Urban Fit", 4),
            talla = Talla.L,
            precio = 39.99,
            fecha = LocalDate.of(2024, 9, 20),
            estacion = Estacion.OTONO,
            estado = Estado.NUEVO,
            ocasion = Ocasion.CINE,
            comentario = "",
            material = Material.ALGODON,
            detalleCuidado = DetalleCuidado(5, "lavado", "Lavar a máquina")
        )
    )

    fun getAllClothes(): List<Prenda> = examplePrendas

    fun getClotheById(id: Int): Prenda? = examplePrendas.firstOrNull { it.id == id }

    fun esFavorita(usuarioId: Int, prendaId: Int): Boolean =
        Favorito(usuarioId, prendaId) in favoritos

    fun alternarFavorito(usuarioId: Int, prendaId: Int): Boolean {
        val favorito = Favorito(usuarioId, prendaId)
        return if (favoritos.remove(favorito)) {
            false
        } else {
            favoritos.add(favorito)
            true
        }
    }

    fun obtenerFavoritas(usuarioId: Int): List<Prenda> {
        val idsFavoritos = favoritos
            .filter { it.usuarioId == usuarioId }
            .map { it.prendaId }
            .toSet()
        return examplePrendas.filter { it.id in idsFavoritos }
    }
}
