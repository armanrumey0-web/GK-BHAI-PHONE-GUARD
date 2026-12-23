package com.gkbhai.phoneguard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val CardBlue = Color(0xFF10243D)
private val AccentBlue = Color(0xFF3B82F6)
private val SafeGreen = Color(0xFF22C55E)
private val Muted = Color(0xFF9CAFC5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhoneGuardDashboard()
        }
    }
}

@Composable
fun PhoneGuardDashboard() {
    var autoDefense by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column {
                    Text(
                        "GK-BHAI",
                        color = AccentBlue,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "PHONE GUARD",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "GLOBAL MOBILE SECURITY SYSTEM",
                        color = Muted,
                        fontSize = 10.sp
                    )
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBlue),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "SECURITY OVERVIEW",
                            color = Muted,
                            fontSize = 12.sp
                        )
                        Text(
                            "Protection is not configured",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Connect cloud services and configure defense to begin.",
                            color = Muted,
                            fontSize = 12.sp
                        )
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBlue),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "AUTO DEFENSE",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                if (autoDefense) "Enabled" else "Disabled",
                                color = if (autoDefense) SafeGreen else Muted,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = autoDefense,
                                onCheckedChange = { autoDefense = it }
                            )
                        }
                        Text(
                            "Demo control only. Real protection is not active yet.",
                            color = Muted,
                            fontSize = 11.sp
                        )
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBlue),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "MANUAL DEFENSE",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedButton(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Security Scan")
                        }
                        OutlinedButton(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Threat Intelligence")
                        }
                        OutlinedButton(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Security Reports")
                        }
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBlue),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "CLOUD CONNECTION",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Not connected",
                            color = Muted
                        )
                        Text(
                            "Cloud backend setup is pending.",
                            color = Muted,
                            fontSize = 11.sp
                        )
                    }
                }

                Text(
                    "SECURITY ALERTS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "No security alerts available.",
                    color = Muted,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "GK-BHAI PHONE GUARD • VERSION 1.0.0",
                    color = Muted,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
