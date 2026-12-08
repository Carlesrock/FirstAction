package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Clothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Closet
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.OutfitList
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Profile
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ClosetScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.MainScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ProfileScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun FirstActionApp(){

    val backStack = remember { mutableStateListOf<Any>(OutfitList) }

    JetPackComposeTheme {
        //Topbar
        Scaffold(
        ){ innerpadding ->
            NavDisplay(
                backStack = backStack,
                onBack = {backStack.removeLastOrNull()},
                modifier = Modifier.padding(innerpadding),
                entryProvider = entryProvider {
                    entry<OutfitList> {
                        MainScreen(

                        )

                    }
                    entry<Closet> {
                        ClosetScreen()
                    }
                    entry<Profile>{
                        ProfileScreen()
                    }
                }
            )


        }
    }
}



@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview(){
    FirstActionApp()
}