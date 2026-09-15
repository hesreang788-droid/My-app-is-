package com.example.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.util.NetworkMonitor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OfflineBlockerScreen(
  onRetryConnection: () -> Unit,
  onLanguageToggle: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val lang = LocalAppLanguage.current
  val scope = rememberCoroutineScope()

  var isChecking by remember { mutableStateOf(false) }
  var checkFeedbackMsg by remember { mutableStateOf<String?>(null) }

  // Pulsing halo animation around the Wifi-off icon
  val infiniteTransition = rememberInfiniteTransition(label = "pulse_halo")
  val pulseScale by infiniteTransition.animateFloat(
    initialValue = 1.0f,
    targetValue = 1.15f,
    animationSpec = infiniteRepeatable(
      animation = tween(1200, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "pulseScale"
  )

  fun handleManualRetry() {
    if (isChecking) return
    isChecking = true
    checkFeedbackMsg = null

    scope.launch {
      delay(650) // smooth check feedback
      val onlineNow = NetworkMonitor.isOnline(context)
      isChecking = false
      if (onlineNow) {
        onRetryConnection()
      } else {
        checkFeedbackMsg = if (lang.isKhmer) {
          "នៅតែមិនទាន់មានអ៊ីនធឺណិតនៅឡើយទេ។ សូមពិនិត្យមើល Wi-Fi ឬ Mobile Data របស់អ្នកម្តងទៀត!"
        } else {
          "Still offline. Please verify that your Wi-Fi or Mobile Data is turned on!"
        }
      }
    }
  }

  fun openDeviceNetworkSettings() {
    val intent = Intent(Settings.ACTION_WIRELESS_SETTINGS).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    try {
      context.startActivity(intent)
    } catch (_: Exception) {
      try {
        context.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS).apply {
          flags = Intent.FLAG_ACTIVITY_NEW_TASK
        })
      } catch (_: Exception) {
        try {
          context.startActivity(Intent(Settings.ACTION_SETTINGS).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
          })
        } catch (_: Exception) {}
      }
    }
  }

  Scaffold(
    modifier = modifier
      .fillMaxSize()
      .testTag("offline_blocker_screen"),
    containerColor = Color(0xFFF8FAFC)
  ) { paddingValues ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
    ) {
      // Subtle background ambient gradient
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(260.dp)
          .background(
            brush = Brush.verticalGradient(
              colors = listOf(
                Color(0xFFE2E8F0).copy(alpha = 0.6f),
                Color(0xFFF8FAFC)
              )
            )
          )
      )

      Column(
        modifier = Modifier
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
      ) {
        // Top Header Bar with App Identity & Language Switcher
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = ArdbGreenPrimary,
              modifier = Modifier.size(28.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Text("ARDB", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
              }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (lang.isKhmer) "ផ្សារកសិផលសុវត្ថិភាព" else "Safe Khmer Produce",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            )
          }

          // Language Selector Button
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
            onClick = {
              val nextLang = if (lang.isKhmer) AppLanguage.ENGLISH else AppLanguage.KHMER
              onLanguageToggle(nextLang)
            }
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Language,
                contentDescription = "Language",
                tint = ArdbGreenDark,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = if (lang.isKhmer) "EN" else "ខ្មែរ",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Center Content: Animated Off-line Icon & Status
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.fillMaxWidth()
        ) {
          // Animated Pulse Beacon Icon
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(130.dp)
          ) {
            // Outer pulsing ring
            Box(
              modifier = Modifier
                .size(120.dp)
                .scale(pulseScale)
                .clip(CircleShape)
                .background(Color(0xFFEF4444).copy(alpha = 0.12f))
            )

            // Mid circle
            Box(
              modifier = Modifier
                .size(92.dp)
                .clip(CircleShape)
                .background(Color(0xFFEF4444).copy(alpha = 0.20f))
            )

            // Inner solid badge
            Surface(
              shape = CircleShape,
              color = Color(0xFFDC2626),
              shadowElevation = 6.dp,
              modifier = Modifier.size(68.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.WifiOff,
                  contentDescription = "Offline",
                  tint = Color.White,
                  modifier = Modifier.size(34.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(18.dp))

          // Offline Status Pill
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFFEE2E2),
            border = BorderStroke(1.dp, Color(0xFFFCA5A5))
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(8.dp)
                  .clip(CircleShape)
                  .background(Color(0xFFDC2626))
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (lang.isKhmer) "គ្មានការតភ្ជាប់អ៊ីនធឺណិត (Offline)" else "No Internet Connection (Offline)",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF991B1B)
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Headline
          Text(
            text = if (lang.isKhmer) "តម្រូវឱ្យមានការតភ្ជាប់អ៊ីនធឺណិត" else "Internet Connection Required",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A),
            textAlign = TextAlign.Center
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Subtitle / Reason
          Text(
            text = if (lang.isKhmer) {
              "ដើម្បីធានាថាតម្លៃទីផ្សារបន្លែ និងកសិផលមានភាពត្រឹមត្រូវ ព្រមទាំងអាចធ្វើការកុម្ម៉ង់ និងតាមដានការដឹកជញ្ជូនផ្ទាល់ សូមភ្ជាប់ទូរស័ព្ទរបស់អ្នកទៅកាន់ Wi-Fi ឬ Mobile Data (Cellular)។"
            } else {
              "To ensure real-time vegetable market prices, live orders, and live delivery tracking, please connect your device to Wi-Fi or cellular mobile data."
            },
            fontSize = 13.sp,
            lineHeight = 20.sp,
            color = Color(0xFF64748B),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
          )

          Spacer(modifier = Modifier.height(24.dp))

          // Online-Only Feature Cards
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = if (lang.isKhmer) "សេវាកម្មដែលដំណើរការតាមអ៊ីនធឺណិត៖" else "Services that require online access:",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF334155)
              )

              OfflineFeatureRow(
                icon = Icons.Default.TrendingUp,
                title = if (lang.isKhmer) "តម្លៃទីផ្សារកសិផលផ្ទាល់" else "Live Commodity Market Prices",
                subtitle = if (lang.isKhmer) "តម្លៃបន្លែ អង្ករ និងកសិផលថ្មីៗប្រចាំថ្ងៃ" else "Daily updated market rates from ARDB"
              )

              OfflineFeatureRow(
                icon = Icons.Default.ShoppingBag,
                title = if (lang.isKhmer) "ការកុម្ម៉ង់បន្លែ និងទូទាត់ KHQR" else "Online Ordering & ABA KHQR",
                subtitle = if (lang.isKhmer) "បញ្ជាក់ការទិញ និងចេញវិក្កយបត្រភ្លាមៗ" else "Instant receipt and payment generation"
              )

              OfflineFeatureRow(
                icon = Icons.Default.DeliveryDining,
                title = if (lang.isKhmer) "ការតាមដានការដឹកជញ្ជូន (Grab)" else "Live Grab-Style Delivery Tracking",
                subtitle = if (lang.isKhmer) "ផែនទីផ្លូវ និងការទំនាក់ទំនងជាមួយអ្នកដឹកជញ្ជូន" else "Real-time courier route & status updates"
              )
            }
          }

          // Feedback message when retry fails
          AnimatedVisibility(
            visible = checkFeedbackMsg != null,
            enter = fadeIn(),
            exit = fadeOut()
          ) {
            checkFeedbackMsg?.let { msg ->
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFFFEF2F2),
                border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(top = 16.dp)
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.CloudOff,
                    contentDescription = null,
                    tint = Color(0xFFDC2626),
                    modifier = Modifier.size(16.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = msg,
                    fontSize = 12.sp,
                    color = Color(0xFFB91C1C),
                    lineHeight = 16.sp
                  )
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Bottom Action Buttons
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          // Primary: Retry Button
          Button(
            onClick = { handleManualRetry() },
            enabled = !isChecking,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = ArdbGreenPrimary
            ),
            modifier = Modifier
              .fillMaxWidth()
              .height(52.dp)
              .testTag("retry_connection_button")
          ) {
            if (isChecking) {
              CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.5.dp,
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = if (lang.isKhmer) "កំពុងពិនិត្យបណ្តាញ..." else "Checking connection...",
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            } else {
              Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = if (lang.isKhmer) "ព្យាយាមម្តងទៀត (Retry)" else "Retry Connection",
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold
              )
            }
          }

          // Secondary: Open Device Settings Button
          OutlinedButton(
            onClick = { openDeviceNetworkSettings() },
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
            colors = ButtonDefaults.outlinedButtonColors(
              contentColor = Color(0xFF334155)
            ),
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("open_network_settings_button")
          ) {
            Icon(
              imageVector = Icons.Default.Settings,
              contentDescription = null,
              tint = Color(0xFF475569),
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (lang.isKhmer) "បើកការកំណត់បណ្តាញ (Wi-Fi / Data)" else "Open Network Settings",
              fontSize = 13.5.sp,
              fontWeight = FontWeight.SemiBold
            )
          }
        }
      }
    }
  }
}

@Composable
private fun OfflineFeatureRow(
  icon: ImageVector,
  title: String,
  subtitle: String
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Surface(
      shape = RoundedCornerShape(8.dp),
      color = Color(0xFFF1F5F9),
      modifier = Modifier.size(34.dp)
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = ArdbGreenDark,
          modifier = Modifier.size(18.dp)
        )
      }
    }
    Spacer(modifier = Modifier.width(10.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        fontSize = 12.5.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B)
      )
      Text(
        text = subtitle,
        fontSize = 10.5.sp,
        color = Color(0xFF64748B),
        lineHeight = 14.sp
      )
    }
  }
}
