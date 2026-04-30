package br.com.revup.fragments

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import br.com.revup.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun returnTopBar(navegacao: NavController) {
    TopAppBar(
        title = {},
        navigationIcon = {
            IconButton(
                onClick = { navegacao.popBackStack() }
            ) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back24),
                    contentDescription = "Icone Voltar"
                )
            }
        }
    )
}