package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class ClotheList(val clotheId: Int) : NavKey

@Serializable
data object OutfitList : NavKey

@Serializable
data object Closet : NavKey

@Serializable
data object Profile : NavKey