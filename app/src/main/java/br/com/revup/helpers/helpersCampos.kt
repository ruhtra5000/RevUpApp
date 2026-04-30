package br.com.revup.helpers

import android.util.Patterns

fun validarEmail (email: String) : Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}