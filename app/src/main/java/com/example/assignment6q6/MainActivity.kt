package com.example.assignment6q6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.assignment6q6.ui.theme.Assignment6Q6Theme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Assignment6Q6Theme {
                MapScreen()
            }
        }
    }
}

@Composable
fun MapScreen() {
    var polylineColor by remember { mutableStateOf(androidx.compose.ui.graphics.Color.Blue) }
    var polylineWidth by remember { mutableStateOf(10f) }
    var polygonColor by remember { mutableStateOf(androidx.compose.ui.graphics.Color.Green) }
    var showPolylineInfo by remember { mutableStateOf(false) }
    var showPolygonInfo by remember { mutableStateOf(false) }

    val hikingTrailPoints = listOf(
        LatLng(40.7829, -73.9654),
        LatLng(40.7850, -73.9655),
        LatLng(40.7870, -73.9640),
        LatLng(40.7880, -73.9620),
        LatLng(40.7885, -73.9600),
        LatLng(40.7880, -73.9580),
        LatLng(40.7870, -73.9570)
    )

    val parkArea = listOf(
        // Now covers a section of Central Park
        LatLng(40.7680, -73.9810),
        LatLng(40.7720, -73.9810),
        LatLng(40.7720, -73.9750),
        LatLng(40.7680, -73.9750)
    )

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(40.7750, -73.9625), 13f)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Text("Polyline Width: ${polylineWidth.toInt()}")
                Slider(
                    value = polylineWidth,
                    onValueChange = { polylineWidth = it },
                    valueRange = 5f..30f
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { polylineColor = androidx.compose.ui.graphics.Color.Blue }) {
                        Text("Blue Trail")
                    }
                    Button(onClick = { polylineColor = androidx.compose.ui.graphics.Color.Red }) {
                        Text("Red Trail")
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { polygonColor = androidx.compose.ui.graphics.Color.Green }) {
                        Text("Green Park")
                    }
                    Button(onClick = { polygonColor = androidx.compose.ui.graphics.Color.Yellow }) {
                        Text("Yellow Park")
                    }
                }
            }
        }

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            Polyline(
                points = hikingTrailPoints,
                color = polylineColor,
                width = polylineWidth,
                clickable = true,
                onClick = {
                    showPolylineInfo = true
                }
            )

            Polygon(
                points = parkArea,
                fillColor = polygonColor.copy(alpha = 0.3f),
                strokeColor = polygonColor,
                strokeWidth = 5f,
                clickable = true,
                onClick = {
                    showPolygonInfo = true
                }
            )
        }
    }

    if (showPolylineInfo) {
        AlertDialog(
            onDismissRequest = { showPolylineInfo = false },
            title = { Text("Hiking Trail") },
            text = { Text("Central Park Trails") },
            confirmButton = {
                Button(onClick = { showPolylineInfo = false }) {
                    Text("OK")
                }
            }
        )
    }

    if (showPolygonInfo) {
        AlertDialog(
            onDismissRequest = { showPolygonInfo = false },
            title = { Text("Park Area") },
            text = { Text("Central Park") },
            confirmButton = {
                Button(onClick = { showPolygonInfo = false }) {
                    Text("OK")
                }
            }
        )
    }
}