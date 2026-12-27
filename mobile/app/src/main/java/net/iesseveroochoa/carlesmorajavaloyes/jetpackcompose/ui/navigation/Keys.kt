package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object MainOutfit: NavKey


@Serializable
data class PrendaDetalle(val prendaId: Int): NavKey


@Serializable
data object Perfil: NavKey


@Serializable
data object CrearPrenda: NavKey


@Serializable
data object Armario: NavKey



