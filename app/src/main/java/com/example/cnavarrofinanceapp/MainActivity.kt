package com.example.cnavarrofinanceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cnavarrofinanceapp.data.TarjetaResumen
import com.example.cnavarrofinanceapp.data.Transaccion
import com.example.cnavarrofinanceapp.data.Usuario
import com.example.cnavarrofinanceapp.ui.*
import com.example.cnavarrofinanceapp.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CNavarroFinanceAPPTheme {
                PantallaPrincipal()
            }
        }
    }
}

@Composable
fun PantallaPrincipal() {
    val usuario = Usuario("Christian", 2500.0)
    
    val tarjetaActividad = TarjetaResumen(
        titulo = "Actividad",
        subtitulo = "de la Semana",
        monto = 0.0,
        colorFondo = ColorActividad,
        icono = Icons.Default.Face
    )

    val tarjetaVentas = TarjetaResumen(
        titulo = "Ventas",
        monto = 280.99,
        colorFondo = ColorVentas
    )

    val tarjetaGanancias = TarjetaResumen(
        titulo = "Ganancias",
        monto = 280.99,
        colorFondo = ColorGanancias
    )

    // Usamos íconos que están en la librería básica de material icons para evitar errores
    val transacciones = listOf(
        Transaccion(1, "Supermarket", "Groceries", 45.99, "10:30 AM", Icons.Default.ShoppingCart),
        Transaccion(2, "Gas Station", "Fuel", -30.5, "12:15 PM", Icons.Default.LocationOn),
        Transaccion(3, "Coffee Shop", "Food & Drinks", 5.75, "8:00 AM", Icons.Default.Favorite),
        Transaccion(4, "Electronics Store", "Electronics", 120.0, "3:45 PM", Icons.Default.Info),
        Transaccion(5, "Bookstore", "Books", 25.99, "2:00 PM", Icons.Default.Edit),
        Transaccion(6, "Restaurant", "Dining", 60.0, "7:30 PM", Icons.Default.Star)
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SeccionEncabezado(usuario.nombre)
            
            // Sección de Tarjetas Resumen (Diseño 1 grande + 2 pequeñas)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    TarjetaResumenGrande(tarjetaActividad)
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TarjetaResumenPequena(tarjetaVentas)
                    TarjetaResumenPequena(tarjetaGanancias)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección de Transacciones
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Transactions",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "See All",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lista de transacciones
                transacciones.forEach { transaccion ->
                    ItemTransaccion(transaccion)
                }
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPrincipalPreview() {
    CNavarroFinanceAPPTheme {
        PantallaPrincipal()
    }
}
