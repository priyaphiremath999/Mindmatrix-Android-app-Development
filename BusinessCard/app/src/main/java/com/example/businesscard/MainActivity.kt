package com.example.businesscard

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardApp()
        }
    }
}

@Composable
fun BusinessCardApp() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF073042))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        BusinessCard()
    }
}

@Composable
fun BusinessCard() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        ProfileSection()

        Spacer(modifier = Modifier.height(24.dp))

        Divider(
            color = Color(0xFF3DDC84),
            thickness = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp)
        )

        ContactSection()
    }
}

@Composable
fun ProfileSection() {

    Image(
        painter = painterResource(id = R.drawable.myimage),
        contentDescription = "Profile",
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = "Priyanka Hiremath",
        fontSize = 36.sp,
        fontWeight = FontWeight.ExtraBold,
        color = Color.White
    )

    Text(
        text = "Computer Science Engineering Student",
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF3DDC84)
    )
}

@Composable
fun ContactSection() {

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth(0.8f)
    ) {

        ContactRow("📞", "+91 9876543210")
        ContactRow("✉️", "priyanka@gmail.com")
        ContactRow("🔗", "linkedin.com/in/priyanka")
    }
}

@Composable
fun ContactRow(icon: String, text: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(text = icon, fontSize = 20.sp)

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = text,
            fontSize = 16.sp,
            color = Color.White
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun BusinessCardPreview() {
    BusinessCardApp()
}