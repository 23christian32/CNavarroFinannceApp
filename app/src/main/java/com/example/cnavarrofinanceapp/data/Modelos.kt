package com.example.cnavarrofinanceapp.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Usuario(
    val nombre: String,
    val saldoActual: Double
)

data class TarjetaResumen(
    val titulo: String,
    val subtitulo: String? = null,
    val monto: Double,
    val colorFondo: Color,
    val icono: ImageVector? = null
)

data class Transaccion(
    val id: Int,
    val nombreEstablecimiento: String,
    val categoria: String,
    val monto: Double,
    val hora: String,
    val icono: ImageVector
)
