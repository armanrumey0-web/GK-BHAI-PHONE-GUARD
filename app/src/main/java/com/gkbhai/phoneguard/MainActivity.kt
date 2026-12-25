package com.gkbhai.phoneguard

import android.os.Bundle
import android.app.KeyguardManager
import android.content.Context
import android.os.Build
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBlack = Color(0xFF050505)
private val CardBlack = Color(0xFF151515)
private val Orange = Color(0xFFFF7900)
private val Muted = Color(0xFFAAAAAA)
private val White = Color(0xFFF5F5F5)
private val AlertRed = Color(0xFFFF3838)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GKPhoneGuardApp()
        }
    }
}

@Composable
fun GKPhoneGuardApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var selectedFeature by remember { mutableStateOf("") }
    var autoDefense by remember { mutableStateOf(false) }

    MaterialTheme {
        Scaffold(
            containerColor = AppBlack,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF101010),
                    contentColor = Orange
                ) {
                    listOf("Home", "Security", "Status", "About").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = {
                                selectedTab = tab
                                selectedFeature = ""
                            },
                            icon = {
                                Text(
                                    when (tab) {
                                        "Home" -> "⌂"
                                        "Security" -> "◈"
                                        "Status" -> "▥"
                                        else -> "ⓘ"
                                    },
                                    fontSize = 22.sp
                                )
                            },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Orange,
                                selectedTextColor = Orange,
                                indicatorColor = Color(0xFF302015),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(AppBlack)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Header()

                when (selectedTab) {
                    "Home" -> {
                        if (selectedFeature.isEmpty()) {
                            SecurityScore()
                            PhoneStatus()
                            AutoDefense(autoDefense) {
                                autoDefense = it
                            }

                            SectionTitle("MANUAL DEFENSE")

                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                FeatureCard(
                                    "⌕",
                                    "Security Scan",
                                    "Device security checks",
                                    Modifier.weight(1f)
                                ) { selectedFeature = "Security Scan" }

                                FeatureCard(
                                    "◎",
                                    "Global Threat Intelligence",
                                    "Global threat information",
                                    Modifier.weight(1f)
                                ) { selectedFeature = "Global Threat Intelligence" }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                FeatureCard(
                                    "▤",
                                    "Security Reports",
                                    "View security reports",
                                    Modifier.weight(1f)
                                ) { selectedFeature = "Security Reports" }

                                FeatureCard(
                                    "☁",
                                    "Cloud Connection",
                                    "Cloud service status",
                                    Modifier.weight(1f)
                                ) { selectedFeature = "Cloud Connection" }
                            }

                            AlertCard()
                            Footer()
                        } else {
                            FeatureDetails(selectedFeature) {
                                selectedFeature = ""
                            }
                        }
                    }

                    "Security" -> {
                        SecurityScore()
                        PhoneStatus()
                        AutoDefense(autoDefense) {
                            autoDefense = it
                        }
                        AlertCard()
                    }

                    "Status" -> {
                        SectionTitle("SYSTEM STATUS")
                        StatusItem("Cloud Connection", "Not connected")
                        StatusItem("Security Scan", "Not assessed")
                        StatusItem("Threat Intelligence", "Not connected")
                        StatusItem("Protection Status", "Not configured")
                    }

                    "About" -> {
                        SectionTitle("ABOUT MALWARE ANALYSTS")
                        StatusItem("Application", "MALWARE ANALYSTS")
                        StatusItem("Version", "1.2.0")
                        StatusItem("Platform", "Android")
                        StatusItem("Development", "In progress")
                    }
                }
            }
        }
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("⬡", color = Orange, fontSize = 48.sp)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "GK-BHAI",
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "MALWARE ANALYSTS",
                color = Orange,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "GLOBAL MOBILE SECURITY SYSTEM",
                color = Muted,
                fontSize = 10.sp
            )
        }
        Text("⚙", color = White, fontSize = 27.sp)
    }
}

@Composable
fun SecurityScore() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(245.dp)
                .border(8.dp, Orange, CircleShape)
                .padding(12.dp)
                .border(2.dp, Color(0xFF713400), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("⬡", color = Orange, fontSize = 34.sp)
                Text(
                    "—",
                    color = White,
                    fontSize = 66.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "SECURITY SCORE",
                    color = White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "NOT ASSESSED",
                    color = Orange,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Text(
            "Score will appear after real security checks.",
            color = Muted,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 10.dp)
        )
    }
}

@Composable
fun PhoneStatus() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardBlack,
        border = androidx.compose.foundation.BorderStroke(1.dp, Orange)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("⬡", color = Orange, fontSize = 35.sp)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    "PHONE SECURITY STATUS",
                    color = White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Protection is not configured",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun AutoDefense(enabled: Boolean, onChange: (Boolean) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardBlack,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF713400))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "▌  AUTO DEFENSE",
                    color = White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = enabled,
                    onCheckedChange = onChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = White,
                        checkedTrackColor = Orange,
                        uncheckedThumbColor = Muted
                    )
                )
            }
            Text(
                if (enabled) "Demo enabled — real protection is not active."
                else "Demo control only — real protection is not active.",
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        "▌ $title",
        color = White,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun FeatureCard(
    symbol: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(145.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = CardBlack,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFF713400)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(symbol, color = Orange, fontSize = 30.sp)
            Text(
                title,
                color = White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
            Text(
                subtitle,
                color = Muted,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun AlertCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFF1B1010),
        border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("⚠", color = AlertRed, fontSize = 30.sp)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    "SECURITY ALERTS",
                    color = White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "No security alerts available.",
                    color = Muted,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun StatusItem(title: String, value: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = CardBlack,
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = White, fontWeight = FontWeight.Bold)
            Text(value, color = Orange, fontSize = 12.sp)
        }
    }
}


data class DeviceAuditResult(
    val secureLockConfigured: Boolean,
    val developerOptionsEnabled: Boolean,
    val androidVersion: String,
    val apiLevel: Int
)

fun runDeviceSecurityAudit(context: Context): DeviceAuditResult {
    val keyguardManager =
        context.getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager

    val developerOptionsEnabled = Settings.Global.getInt(
        context.contentResolver,
        Settings.Global.DEVELOPMENT_SETTINGS_ENABLED,
        0
    ) == 1

    return DeviceAuditResult(
        secureLockConfigured = keyguardManager.isDeviceSecure,
        developerOptionsEnabled = developerOptionsEnabled,
        androidVersion = Build.VERSION.RELEASE ?: "Unknown",
        apiLevel = Build.VERSION.SDK_INT
    )
}

@Composable
fun DeviceSecurityAudit() {
    val context = LocalContext.current
    var result by remember { mutableStateOf<DeviceAuditResult?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Basic device configuration checks", color = Muted, fontSize = 13.sp)

        Button(
            onClick = { result = runDeviceSecurityAudit(context) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Orange,
                contentColor = AppBlack
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("RUN SECURITY CHECK", fontWeight = FontWeight.Bold)
        }

        val audit = result
        if (audit == null) {
            StatusItem("Scan Status", "No scan has been run yet")
        } else {
            StatusItem(
                "Secure Screen Lock",
                if (audit.secureLockConfigured) "Configured" else "Not detected"
            )
            StatusItem(
                "Developer Options",
                if (audit.developerOptionsEnabled) "Enabled — review if needed" else "Disabled"
            )
            StatusItem("Android Version", audit.androidVersion)
            StatusItem("API Level", audit.apiLevel.toString())
        }

        Text(
            "Basic configuration check only; this is not a malware scan or full protection assessment.",
            color = Muted,
            fontSize = 13.sp
        )
    }
}

@Composable
fun FeatureDetails(feature: String, onBack: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            "‹  BACK",
            color = Orange,
            modifier = Modifier.clickable { onBack() }
        )
        SectionTitle(feature.uppercase())
        if (feature == "Security Scan") {
            DeviceSecurityAudit()
        } else {
            StatusItem("Current Status", "Not configured")
        }
        if (feature != "Security Scan") {
            Text(
                "This feature is under development. It will only report results from supported Android APIs and connected cloud services.",
                color = Muted,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun Footer() {
    Text(
        "MALWARE ANALYSTS • VERSION 1.2.0",
        color = Muted,
        fontSize = 10.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    )
}
