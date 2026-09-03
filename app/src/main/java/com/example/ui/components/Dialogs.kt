package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary

@Composable
fun NotificationsDialog(
  onDismiss: () -> Unit
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = ArdbGreenPrimary)
        Spacer(modifier = Modifier.width(8.dp))
        Text("ការជូនដំណឹងថ្មីៗ (Notifications)", fontSize = 16.sp, fontWeight = FontWeight.Bold)
      }
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(
          colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)),
          shape = RoundedCornerShape(10.dp)
        ) {
          Column(modifier = Modifier.padding(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(imageVector = Icons.Default.TrendingUp, contentDescription = null, tint = ArdbGreenPrimary, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text("បច្ចុប្បន្នភាពតម្លៃទំនិញថ្ងៃនេះ", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ArdbGreenDark)
            }
            Text(
              "តារាងតម្លៃទំនិញប្រចាំថ្ងៃ ០១-០៩-២០២៦ ត្រូវបានធ្វើបច្ចុប្បន្នភាពរួចរាល់សម្រាប់រាជធានីភ្នំពេញ។",
              fontSize = 11.sp,
              color = Color(0xFF334155),
              modifier = Modifier.padding(top = 4.dp)
            )
          }
        }

        Card(
          colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
          shape = RoundedCornerShape(10.dp)
        ) {
          Column(modifier = Modifier.padding(10.dp)) {
            Text("ឯកសារបច្ចេកទេសកសិកម្មថ្មី", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D4ED8))
            Text(
              "ARDB បានចេញផ្សាយការណែនាំថ្មីស្តីពីការដាំដុះស្រូវធន់នឹងការប្រែប្រួលអាកាសធាតុ (SRI)។",
              fontSize = 11.sp,
              color = Color(0xFF334155),
              modifier = Modifier.padding(top = 4.dp)
            )
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary)
      ) {
        Text("យល់ព្រម")
      }
    }
  )
}

@Composable
fun SettingsDialog(
  onDismiss: () -> Unit
) {
  var notificationEnabled by remember { mutableStateOf(true) }
  var isKhmerSelected by remember { mutableStateOf(true) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text("ការកំណត់ (Settings)", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = ArdbGreenPrimary)
    },
    text = {
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Language, contentDescription = null, tint = ArdbGreenPrimary)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text("ភាសា (Language)", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
              Text(if (isKhmerSelected) "ភាសាខ្មែរ (Khmer)" else "English", fontSize = 11.sp, color = Color(0xFF64748B))
            }
          }
          TextButton(onClick = { isKhmerSelected = !isKhmerSelected }) {
            Text(if (isKhmerSelected) "ប្តូរជា EN" else "Switch to KH", fontSize = 12.sp, color = ArdbGreenPrimary)
          }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))

        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = ArdbGreenPrimary)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text("ការជូនដំណឹងតម្លៃ", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
              Text("ទទួលដំណឹងនៅពេលតម្លៃប្រែប្រួល", fontSize = 11.sp, color = Color(0xFF64748B))
            }
          }
          Switch(
            checked = notificationEnabled,
            onCheckedChange = { notificationEnabled = it },
            colors = SwitchDefaults.colors(
              checkedThumbColor = Color.White,
              checkedTrackColor = ArdbGreenPrimary
            )
          )
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))

        Text(
          text = "កំណែកម្មវិធី: ARDB Agri v1.0.3 (Build 1)",
          fontSize = 11.sp,
          color = Color(0xFF94A3B8),
          modifier = Modifier.padding(top = 8.dp)
        )
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary)
      ) {
        Text("បិទ")
      }
    }
  )
}
