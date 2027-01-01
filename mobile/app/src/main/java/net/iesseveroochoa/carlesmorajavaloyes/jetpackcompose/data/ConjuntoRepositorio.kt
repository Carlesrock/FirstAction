package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Conjunto
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Favorito
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Estilo
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Etiqueta
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.enums.Ocasion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import java.time.LocalDateTime

object ConjuntoRepositorio {
    private val prendasPorId = PrendaRepositorio.getAllClothes().associateBy(Prenda::id)

    private val favoritos = mutableSetOf<Favorito>()

    private fun getClothes(vararg ids: Int): List<Prenda> = ids.map { id ->
        requireNotNull(prendasPorId[id]) { "No existe una prenda con id $id" }
    }

    private val outfits = listOf(
        Conjunto(
            id = 1,
            fotoConjunto = requireNotNull(prendasPorId[2]).fotoPrenda,
            usuarioId = 1,
            nombre = "Look vaquero de primavera",
            fecha = LocalDateTime.of(2024, 3, 15, 9, 0),
            etiqueta = Etiqueta.CALLEJERO,
            prendas = getClothes(1, 2),
            ocasion = Ocasion.NOCHE,
            estilo = Estilo.CALLEJERO,
            estacion = Estacion.PRIMAVERA
        ),
        Conjunto(
            id = 2,
            fotoConjunto = requireNotNull(prendasPorId[3]).fotoPrenda,
            usuarioId = 1,
            nombre = "Abrigo para el trabajo",
            fecha = LocalDateTime.of(2023, 11, 10, 8, 0),
            etiqueta = Etiqueta.MANGA_LARGA,
            prendas = getClothes(1, 3),
            ocasion = Ocasion.TRABAJO,
            estilo = Estilo.ELEGANTE,
            estacion = Estacion.INVIERNO
        ),
        Conjunto(
            id = 3,
            fotoConjunto = requireNotNull(prendasPorId[4]).fotoPrenda,
            usuarioId = 1,
            nombre = "Día lluvioso y casual",
            fecha = LocalDateTime.of(2024, 10, 5, 9, 0),
            etiqueta = Etiqueta.CALLEJERO,
            prendas = getClothes(4, 5),
            ocasion = Ocasion.CINE,
            estilo = Estilo.CALLEJERO,
            estacion = Estacion.OTONO
        )
    )

    fun getAllOutfits(): List<Conjunto> = outfits

    fun getOutfitById(id: Int): Conjunto? = outfits.firstOrNull { it.id == id }

    fun esFavorita(usuarioId: Int,conjuntoId: Int): Boolean = Favorito(usuarioId,conjuntoId) in favoritos

    fun alternarFavorito(usuarioId: Int,conjuntoId: Int): Boolean{
        val favorito = Favorito(usuarioId = usuarioId, conjutntoId = conjuntoId)
        return if (favoritos.remove(favorito)){
            false
        }else{
            favoritos.add(favorito)
            true
        }
    }

    fun obtenerFavoritos(usuarioId: Int):List<Conjunto>{
        val idsFavoritos = favoritos.filter {
            it.usuarioId == usuarioId
        }.map { it.conjutntoId }.toSet()
        return outfits.filter { it.id in idsFavoritos }
    }

}
