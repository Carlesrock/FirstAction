package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

data class Favorito(
    val usuarioId: Int,
    val prendaId: Int? = null,//TODO() Esto se cambia en el viewModel
    val conjutntoId: Int? = null
)
