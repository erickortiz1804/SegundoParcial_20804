package com.example.segundoparcial_20804

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object  Dragones

@Serializable
data class informacion(val Clase: Boolean,
                       val NivelPeligro: Boolean,
                       val Queharas: Boolean)

@Preview(showBackground = true)
@Composable

fun NavManager(innerPadding: PaddingValues = PaddingValues(16.dp)) {
    val navController = rememberNavController()
    NavHost (navegante,startDestination = home){
        composable <home>{
            home_View(navegante=navController)
        }

        composable <Dragones>{
            Dragones_view(navegante=navController)
        }

        composable <informacion>{
            val datos : informacion = it.toRoute()

        }
    }

