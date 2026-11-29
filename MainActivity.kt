package com.nitropk.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.net.URLEncoder
import java.util.UUID

private val Navy = Color(0xFF102A56)
private val Blue = Color(0xFF246BFD)
private val Pale = Color(0xFFF3F6FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NitropkApp { amount, orderId -> openUpi(amount, orderId) } }
    }

    private fun openUpi(amount: Int, orderId: String) {
        val note = URLEncoder.encode("Nitropk task order $orderId", "UTF-8")
        val uri = Uri.parse(
            "upi://pay?pa=sanjay-s4974@ptyes&pn=Nitropk&am=$amount&cu=INR&tn=$note"
        )
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            startActivity(Intent.createChooser(intent, "Pay with UPI app"))
        } catch (_: Exception) {
            // If no UPI app is installed, the UI continues to show the order as pending.
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NitropkApp(onPay: (Int, String) -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var notice by remember { mutableStateOf("Choose a task package to create an order.") }
    var latestOrder by remember { mutableStateOf("No orders yet") }
    val packages = listOf(
        100 to "Starter task package",
        110 to "Quick task package",
        500 to "Standard task package",
        1000 to "Premium task package"
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            secondary = Navy,
            background = Pale,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Pale,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("Nitropk", fontWeight = FontWeight.ExtraBold, color = Navy, fontSize = 22.sp)
                            Text("TASK MARKETPLACE", fontSize = 10.sp, color = Color.Gray, letterSpacing = 1.5.sp)
                        }
                    },
                    actions = {
                        Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Wallet", tint = Blue,
                            modifier = Modifier.padding(end = 18.dp))
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.TaskAlt, contentDescription = "Tasks") },
                        label = { Text("Tasks") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.History, contentDescription = "Orders") },
                        label = { Text("My orders") }
                    )
                }
            }
        ) { padding ->
            if (selectedTab == 0) {
                LazyColumn(
                    modifier = Modifier.padding(padding).fillMaxSize(),
                    contentPadding = PaddingValues(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Column(
                            Modifier.fillMaxWidth().background(
                                color = Navy, shape = RoundedCornerShape(24.dp)
                            ).padding(22.dp)
                        ) {
                            Text("WELCOME TO", color = Color(0xFFB9D0FF), fontSize = 11.sp, letterSpacing = 2.sp)
                            Text("Get tasks done.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                            Text("Select a package and place your order.", color = Color(0xFFE0E9FF), fontSize = 13.sp)
                            Spacer(Modifier.height(16.dp))
                            Text("PAYMENT UPI", color = Color(0xFFB9D0FF), fontSize = 10.sp)
                            Text("sanjay-s4974@ptyes", color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    item {
                        Text("Choose a task package", color = Navy, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("Package descriptions and task deliverables should be configured by the app owner.",
                            color = Color.Gray, fontSize = 12.sp)
                    }
                    items(packages.size) { index ->
                        val (amount, title) = packages[index]
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                Modifier.fillMaxWidth().padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(title, color = Navy, fontWeight = FontWeight.SemiBold)
                                    Text("₹$amount", color = Blue, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                                    Text("UPI payment • verification required", color = Color.Gray, fontSize = 11.sp)
                                }
                                Button(
                                    onClick = {
                                        val id = UUID.randomUUID().toString().take(8).uppercase()
                                        latestOrder = "Order #$id • ₹$amount • Pending verification"
                                        notice = "UPI app opened if available. Complete payment, then wait for verification."
                                        onPay(amount, id)
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                ) { Text("Order") }
                            }
                        }
                    }
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF4DA)),
                            shape = RoundedCornerShape(14.dp)) {
                            Text(
                                "Important: returning from a UPI app does not prove payment. Orders remain pending until the recipient verifies the transaction.",
                                Modifier.padding(14.dp), color = Color(0xFF795400), fontSize = 12.sp
                            )
                        }
                    }
                    item { Text(notice, color = Color.Gray, fontSize = 12.sp) }
                }
            } else {
                Column(
                    Modifier.padding(padding).fillMaxSize().padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("My orders", color = Navy, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(18.dp)) {
                            Text(latestOrder, color = Navy, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(6.dp))
                            Text("Status: Pending verification", color = Color(0xFF9A6700), fontSize = 13.sp)
                            Text("This starter app stores only the latest order in memory. A secure backend is needed for persistent order history and admin verification.",
                                color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
