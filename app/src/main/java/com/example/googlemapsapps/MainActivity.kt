package com.example.googlemapsapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.googlemapsapps.ui.theme.GoogleMapsAppsTheme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.Circle
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoogleMapsAppsTheme {
                Scaffold(
                    topBar = {
                        MyAppBar()
                    }
                ) { innerPadding ->
                    MapScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar() {
    TopAppBar(
        title = { Text("Google Maps App") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF6200EE),
            titleContentColor = Color.White
        )
    )
}

@Composable
fun MapScreen(modifier: Modifier = Modifier) {
    val tanjungpinang = LatLng(0.918349, 104.461922)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(tanjungpinang, 10f)
    }
    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = MarkerState(position = tanjungpinang),
            title = "Tanjungpinang",
            snippet = "Ibukota Kepulauan Riau",
        )
        Marker(
            state = MarkerState(position = LatLng(0.92089, 104.4532)),
            title = "Kampus STTI Tanjungpinang",
            snippet = "Jl. Pompa Air No. 28, Kota Tanjungpinang, Kepulauan Riau"
        )
    }
}

@Composable
fun MapScreenAll(modifier: Modifier = Modifier) {
    val tanjungpinang = LatLng(0.918349, 104.461922)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(tanjungpinang, 10f)
    }
    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        // --- MARKER ---
        Marker(
            state = MarkerState(position = LatLng(0.92089, 104.4532)),
            title = "Kampus STTI Tanjungpinang",
            snippet = "Jl. Pompa Air No. 28, Kota Tanjungpinang, Kepulauan Riau"
        )

        // --- POLYGON (Area tertutup dengan warna isi) ---
        Polygon(
            points = listOf(
                LatLng(0.92104, 104.45395),
                LatLng(0.92104, 104.45382),
                LatLng(0.92085, 104.45381),
                LatLng(0.92085, 104.45410),
                LatLng(0.92095, 104.45410),
                LatLng(0.92096, 104.45394)
            ),
            strokeColor = Color.Red,
            fillColor = Color.Red.copy(alpha = 0.2f),
            strokeWidth = 5f
        )

        // --- POLYLINE (Garis antar dua titik atau lebih) ---
        Polyline(
            points = listOf(
                LatLng(0.92146, 104.45423),
                LatLng(0.92089, 104.45417),
                LatLng(0.92090, 104.45410),
            ),
            color = Color.Blue,
            width = 10f
        )

        // --- CIRCLE (Lingkaran dengan radius meter) ---
        Circle(
            center = LatLng(0.92089, 104.45392),
            radius = 200.0, // dalam meter
            fillColor = Color.Green.copy(alpha = 0.3f),
            strokeColor = Color.DarkGray,
            strokeWidth = 2f
        )
    }
}