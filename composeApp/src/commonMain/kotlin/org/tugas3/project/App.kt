package org.tugas3.project

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun App() {
    val pinkBackground = Color(0xFFFFF0F5)
    val primaryPink = Color(0xFFE91E63)
    val cardBackground = Color(0xFFF9F1F5)
    val iconCircleBackground = Color(0xFFFFD1DC)

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = pinkBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Profile Header Section
                ProfileHeader(
                    name = "Andinirhm",
                    bio = "Passionate tech enthusiast and creative soul.\nDreaming in code and living in colors. ✨",
                    primaryColor = primaryPink
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Skills Section
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SkillTag("✨ Kotlin")
                    SkillTag("✨ Jetpack Compose")
                    SkillTag("✨ UI Design")
                    SkillTag("✨ Photography")
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Info Section inside Card
                ProfileCard(backgroundColor = cardBackground) {
                    InfoItem(
                        icon = Icons.Default.Email,
                        label = "Email Address",
                        value = "andinirahmak@gmail.com",
                        iconTint = primaryPink,
                        iconBg = iconCircleBackground
                    )
                    
                    Divider(
                        modifier = Modifier.padding(start = 56.dp),
                        color = Color.LightGray.copy(alpha = 0.2f)
                    )

                    InfoItem(
                        icon = Icons.Default.Phone,
                        label = "Phone Number",
                        value = "0895620419449",
                        iconTint = primaryPink,
                        iconBg = iconCircleBackground
                    )

                    Divider(
                        modifier = Modifier.padding(start = 56.dp),
                        color = Color.LightGray.copy(alpha = 0.2f)
                    )

                    InfoItem(
                        icon = Icons.Default.LocationOn,
                        label = "Current Location",
                        value = "Lampung, Indonesia",
                        iconTint = primaryPink,
                        iconBg = iconCircleBackground
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(name: String, bio: String, primaryColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Circular Profile with Icon Person (No image as requested)
        Box(
            modifier = Modifier
                .size(150.dp)
                .border(3.dp, primaryColor, CircleShape)
                .padding(8.dp)
                .clip(CircleShape)
                .background(Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = primaryColor
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = name,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF212121)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = bio,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = Color.DarkGray,
            lineHeight = 20.sp
        )
    }
}

@Composable
fun InfoItem(
    icon: ImageVector,
    label: String,
    value: String,
    iconTint: Color,
    iconBg: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(iconBg, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column {
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Gray
            )
            Text(
                text = value,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
        }
    }
}

@Composable
fun ProfileCard(backgroundColor: Color, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun SkillTag(skill: String) {
    Surface(
        color = Color(0xFFEFE6F7),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = skill,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
