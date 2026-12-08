package com.example.ciudadalerta.ui.pantallas

object Rutas {
    // grupos
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"

    // acceso
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    // area principal de momento una sola pantalla: lista + detalle por estado
    const val INICIO = "inicio"
    const val INCIDENCIAS = "incidencias"

    // Detalle de una incidencia
    const val DETALLE = "detalle/{incidenciaId}"

    fun detalle(incidenciaId: Int): String {
        return "detalle/$incidenciaId"
    }

}