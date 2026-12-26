package com.example.a211588_aisyah_drnorizal_lab2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.TextFieldDefaults

private val DarkGreen = Color(0xFF124C45)
private val Green = Color(0xFF26966F)
private val LightGreen = Color(0xFFEAF6ED)
private val Background = Color(0xFFF6F8F5)
private val DarkText = Color(0xFF183B37)
private val GreyText = Color(0xFF71817D)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Background
                ) {
                    SmartBillHome()
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun SmartBillHome() {
    var billInput by remember { mutableStateOf("") }
    var billAmount by remember { mutableStateOf("156.40") }
    var billMessage by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(LightGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "⚡", fontSize = 25.sp)
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                ) {
                    Text(
                        text = "SmartBill",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen
                    )
                    Text(
                        text = "Smarter Energy, Brighter Future",
                        fontSize = 11.sp,
                        color = GreyText
                    )
                }

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFDDEFE2)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👤", fontSize = 23.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(2.dp))
                    .background(LightGreen)
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Good Morning,",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Aisyah!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Manage your bills, track your usage and save energy.",
                        fontSize = 10.sp,
                        color = DarkText,
                        lineHeight = 20.sp
                    )
                }

                Text(text = "🌱", fontSize = 35.sp)
            }
            Text(
                text = "Matric No: A211588",
                fontSize = 12.sp,
                color = GreyText
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Electricity bill card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(DarkGreen)
                    .padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "⚡", fontSize = 28.sp)
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = "Electricity Bill",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                        Text(
                            text = "Current Month",
                            fontSize = 12.sp,
                            color = Color(0xFFD1E6DF)
                        )
                    }
                    Text(text = "›", fontSize = 30.sp, color = White)
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "RM $billAmount",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(Green)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "◷  Due in 5 days",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Keep track of your electricity expenses.",
                    fontSize = 12.sp,
                    color = Color(0xFFD1E6DF)
                )
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Update Electricity Bill",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Yellow
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = billInput,
                    onValueChange = { billInput = it },
                    label = { Text("Enter bill amount (RM)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        focusedLabelColor = White,
                        unfocusedLabelColor = White,
                        focusedIndicatorColor = White,
                        unfocusedIndicatorColor = White,
                        focusedContainerColor = DarkGreen,
                        unfocusedContainerColor = DarkGreen
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        val amount = billInput.toDoubleOrNull()

                        if (amount != null && amount >= 0) {
                            billAmount = String.format("%.2f", amount)
                            billMessage = "Your bill has been updated successfully!"
                            billInput = ""
                        } else {
                            billMessage = "Please enter a valid amount."
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update Bill")
                }

                if (billMessage.isNotEmpty()) {
                    Text(
                        text = billMessage,
                        color = Color.Yellow,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.height(15.dp))

            // Quick actions
            Text(
                text = "Quick Actions",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ActionCard(
                    emoji = "🧾",
                    title = "Add Bill",
                    color = Color(0xFFFFEEEE),
                    modifier = Modifier.weight(1f)
                )
                ActionCard(
                    emoji = "📊",
                    title = "View History",
                    color = Color(0xFFEAF6ED),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ActionCard(
                    emoji = "🔔",
                    title = "Reminder",
                    color = Color(0xFFFFF4D9),
                    modifier = Modifier.weight(1f)
                )
                ActionCard(
                    emoji = "🌿",
                    title = "Energy Tips",
                    color = Color(0xFFF0EAFE),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // Bottom navigation UI
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(White)
                .padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationItem("⌂", "Home", true)
            NavigationItem("▤", "Bills", false)
            NavigationItem("▥", "Analytics", false)
            NavigationItem("⚙", "Settings", false)
        }
    }
}

@Composable
fun ActionCard(
    emoji: String,
    title: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .height(112.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(color)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = emoji, fontSize = 30 .sp)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = DarkText
        )
    }
}

@Composable
fun NavigationItem(
    emoji: String,
    title: String,
    selected: Boolean
) {
    Column(
        modifier = Modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = emoji,
            fontSize = 22.sp,
            color = if (selected) Green else GreyText
        )
        Text(
            text = title,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) Green else GreyText
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SmartBillHomePreview() {
    MaterialTheme {
        SmartBillHome()
    }
}
