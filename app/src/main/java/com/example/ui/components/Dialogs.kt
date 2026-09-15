package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.UserProfile
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.util.AppStrings

@Composable
fun NotificationsDialog(
  onDismiss: () -> Unit
) {
  val lang = LocalAppLanguage.current

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = ArdbGreenPrimary)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          if (lang.isKhmer) "ការជូនដំណឹងថ្មីៗ" else "Recent Notifications",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold
        )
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
              Text(
                if (lang.isKhmer) "បច្ចុប្បន្នភាពតម្លៃទំនិញថ្ងៃនេះ" else "Today's Price Update",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark
              )
            }
            Text(
              if (lang.isKhmer)
                "តារាងតម្លៃទំនិញប្រចាំថ្ងៃ ០១-០៩-២០២៦ ត្រូវបានធ្វើបច្ចុប្បន្នភាពរួចរាល់សម្រាប់រាជធានីភ្នំពេញ។"
              else
                "Daily commodity price table for 01-09-2026 has been updated for Phnom Penh markets.",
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
            Text(
              if (lang.isKhmer) "ឯកសារបច្ចេកទេសកសិកម្មថ្មី" else "New Agri Technical Guidelines",
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1D4ED8)
            )
            Text(
              if (lang.isKhmer)
                "ARDB បានចេញផ្សាយការណែនាំថ្មីស្តីពីការដាំដុះស្រូវធន់នឹងការប្រែប្រួលអាកាសធាតុ (SRI)។"
              else
                "ARDB has published new guidance on climate-resilient rice farming systems (SRI).",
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
        Text(if (lang.isKhmer) "យល់ព្រម" else "OK")
      }
    }
  )
}

@Composable
fun SettingsDialog(
  currentLanguage: AppLanguage,
  currentUser: UserProfile? = null,
  onLogout: (() -> Unit)? = null,
  onLanguageChange: (AppLanguage) -> Unit,
  isDarkMode: Boolean = false,
  onDarkModeChange: (Boolean) -> Unit = {},
  onDismiss: () -> Unit
) {
  var notificationEnabled by remember { mutableStateOf(true) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text(
        text = if (currentLanguage.isKhmer) "ការកំណត់" else "Settings",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = ArdbGreenPrimary
      )
    },
    text = {
      Column(modifier = Modifier.fillMaxWidth()) {
        // Language Section Title
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.Language, contentDescription = null, tint = ArdbGreenPrimary)
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (currentLanguage.isKhmer) "ភាសាកម្មវិធី (App Language)" else "App Language",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Option 1: Khmer Language
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
              width = if (currentLanguage.isKhmer) 1.5.dp else 1.dp,
              color = if (currentLanguage.isKhmer) ArdbGreenPrimary else Color(0xFFE2E8F0),
              shape = RoundedCornerShape(12.dp)
            )
            .clickable { onLanguageChange(AppLanguage.KHMER) },
          color = if (currentLanguage.isKhmer) Color(0xFFF0FDF4) else Color(0xFFF8FAFC)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("🇰🇭", fontSize = 20.sp)
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = "ភាសាខ្មែរ",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (currentLanguage.isKhmer) ArdbGreenDark else Color(0xFF1E293B)
                )
                Text(
                  text = "Khmer Language",
                  fontSize = 11.sp,
                  color = Color(0xFF64748B)
                )
              }
            }

            RadioButton(
              selected = currentLanguage.isKhmer,
              onClick = { onLanguageChange(AppLanguage.KHMER) },
              colors = RadioButtonDefaults.colors(selectedColor = ArdbGreenPrimary)
            )
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Option 2: English Language
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
              width = if (currentLanguage.isEnglish) 1.5.dp else 1.dp,
              color = if (currentLanguage.isEnglish) ArdbGreenPrimary else Color(0xFFE2E8F0),
              shape = RoundedCornerShape(12.dp)
            )
            .clickable { onLanguageChange(AppLanguage.ENGLISH) },
          color = if (currentLanguage.isEnglish) Color(0xFFF0FDF4) else Color(0xFFF8FAFC)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("🇬🇧", fontSize = 20.sp)
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = "English",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (currentLanguage.isEnglish) ArdbGreenDark else Color(0xFF1E293B)
                )
                Text(
                  text = "ភាសាអង់គ្លេស",
                  fontSize = 11.sp,
                  color = Color(0xFF64748B)
                )
              }
            }

            RadioButton(
              selected = currentLanguage.isEnglish,
              onClick = { onLanguageChange(AppLanguage.ENGLISH) },
              colors = RadioButtonDefaults.colors(selectedColor = ArdbGreenPrimary)
            )
          }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Dark Theme Toggle Row (helps users with AMOLED screen issues)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
          ) {
            Icon(imageVector = Icons.Default.DarkMode, contentDescription = null, tint = ArdbGreenPrimary)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (currentLanguage.isKhmer) "មុខងារងងឹត (Dark Mode)" else "Dark Mode",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
              )
              Text(
                text = if (currentLanguage.isKhmer) "ជួយការពារភ្នែក និងកាត់បន្ថយពន្លឺអេក្រង់" else "Reduces screen glare & protects OLED display",
                fontSize = 11.sp,
                color = Color(0xFF64748B)
              )
            }
          }
          Switch(
            checked = isDarkMode,
            onCheckedChange = onDarkModeChange,
            colors = SwitchDefaults.colors(
              checkedThumbColor = Color.White,
              checkedTrackColor = ArdbGreenPrimary
            )
          )
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        // Notifications Toggle Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
          ) {
            Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = ArdbGreenPrimary)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (currentLanguage.isKhmer) "ការជូនដំណឹងតម្លៃ" else "Price Notifications",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
              )
              Text(
                text = if (currentLanguage.isKhmer) "ទទួលដំណឹងនៅពេលតម្លៃប្រែប្រួល" else "Get alerts on market price updates",
                fontSize = 11.sp,
                color = Color(0xFF64748B)
              )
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

        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

        // Account Profile & Switch / Logout button if logged in
        if (currentUser != null && onLogout != null) {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color(0xFFF8FAFC),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    tint = ArdbGreenPrimary,
                    modifier = Modifier.size(32.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Column {
                    Text(
                      text = currentUser.name,
                      fontSize = 13.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color(0xFF1E293B)
                    )
                    Text(
                      text = currentUser.phone,
                      fontSize = 11.5.sp,
                      color = Color(0xFF475569)
                    )
                  }
                }

                Button(
                  onClick = onLogout,
                  shape = RoundedCornerShape(8.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
                  contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                  modifier = Modifier.height(32.dp)
                ) {
                  Text(
                    text = if (currentLanguage.isKhmer) "ប្តូរគណនី / ចាកចេញ" else "Switch / Logout",
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                }
              }

              Spacer(modifier = Modifier.height(8.dp))

              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .background(Color(0xFFF1F5F9), RoundedCornerShape(8.dp))
                  .padding(horizontal = 8.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Lock,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (currentLanguage.isKhmer)
                    "លេខ PIN កម្មវិធី៖ •••• (PIN លំនាំដើម: 1234)"
                  else
                    "App Security PIN: •••• (Default PIN: 1234)",
                  fontSize = 11.sp,
                  color = Color(0xFF475569),
                  fontWeight = FontWeight.Medium
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))
        }

        Text(
          text = if (currentLanguage.isKhmer) "កំណែកម្មវិធី: ARDB Agri v1.0.3 (Build 1)" else "App Version: ARDB Agri v1.0.3 (Build 1)",
          fontSize = 11.sp,
          color = Color(0xFF94A3B8),
          modifier = Modifier.padding(top = 2.dp)
        )
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary)
      ) {
        Text(if (currentLanguage.isKhmer) "បិទ" else "Close")
      }
    }
  )
}
