package br.com.revup.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.revup.screens.TelaCadastro
import br.com.revup.screens.TelaLogin

@Composable
fun Navegacao () {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "telaLogin") {
        composable ("telaLogin") {
            TelaLogin(navController)
        }

        composable ("telaCadastro") {
            TelaCadastro(navController)
        }
    }
}