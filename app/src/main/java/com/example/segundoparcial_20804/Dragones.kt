package com.example.segundoparcial_20804

@Composable
fun PantallaA_View(navegante: NavHostController) {
    Column {
        Text("")

        Button(onClick = {
            navegante.navigate(informacion)
        }) { Text("ir a pantalla informacion") }
    }
}
