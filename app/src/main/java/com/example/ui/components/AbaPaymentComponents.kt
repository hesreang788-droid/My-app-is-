package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Launch
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.text.NumberFormat
import java.util.Locale

const val ABA_PAY_LINK = "https://pay.ababank.com/oRF8/qn0k2cqi"
const val ABA_MERCHANT_NAME = "PANHA PHIRUM"
const val ABA_KHR_ACCOUNT = "013 520 833"
const val ABA_USD_ACCOUNT = "010 735 809"

/**
 * Generate QR code bitmap with ZXing
 */
fun generateQrBitmap(content: String, size: Int = 512): Bitmap? {
  return try {
    val hints = mapOf(
      EncodeHintType.MARGIN to 1,
      EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H
    )
    val bitMatrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, size, size, hints)
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    for (x in 0 until size) {
      for (y in 0 until size) {
        bitmap.setPixel(x, y, if (bitMatrix.get(x, y)) AndroidColor.BLACK else AndroidColor.WHITE)
      }
    }
    bitmap
  } catch (e: Exception) {
    null
  }
}

/**
 * ABA Bank KHQR Stand Display Component
 * Faithful to the official ABA' QR merchant stand for PANHA PHIRUM
 */
@Composable
fun AbaKhqrCard(
  modifier: Modifier = Modifier,
  amountKhr: Int? = null,
  showDirectPayButton: Boolean = true
) {
  val context = LocalContext.current
  val clipboardManager = LocalClipboardManager.current
  val qrBitmap = remember(ABA_PAY_LINK) { generateQrBitmap(ABA_PAY_LINK, 512) }

  Card(
    modifier = modifier,
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color(0xFFF8FAFC)),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Top Navy & White Header
      Surface(
        color = Color(0xFF0F2B3E),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "ABA",
              fontSize = 24.sp,
              fontWeight = FontWeight.Black,
              color = Color.White,
              letterSpacing = 1.sp
            )
            Text(
              text = "' QR",
              fontSize = 24.sp,
              fontWeight = FontWeight.Black,
              color = Color(0xFF00B2A9),
              letterSpacing = 1.sp
            )
          }
          Text(
            text = "NATIONAL BANK OF CANADA GROUP",
            fontSize = 8.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF94A3B8),
            letterSpacing = 0.5.sp
          )
        }
      }

      // Red KHQR Badge Card Header
      Box(
        modifier = Modifier
          .padding(top = 16.dp, start = 20.dp, end = 20.dp)
          .fillMaxWidth()
          .background(Color.White, RoundedCornerShape(14.dp))
          .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp))
          .padding(bottom = 12.dp),
        contentAlignment = Alignment.TopCenter
      ) {
        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          // KHQR Red Bar
          Surface(
            color = Color(0xFFD32F2F),
            shape = RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
              horizontalArrangement = Arrangement.Center,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(16.dp)
                  .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Box(
                  modifier = Modifier
                    .size(8.dp)
                    .background(Color(0xFFD32F2F), CircleShape)
                )
              }
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "KHQR",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 2.sp
              )
            }
          }

          // Merchant Name
          Spacer(modifier = Modifier.height(10.dp))
          Text(
            text = ABA_MERCHANT_NAME,
            fontSize = 16.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF0F172A),
            letterSpacing = 0.5.sp
          )

          // Dotted Divider Canvas
          Canvas(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp, vertical = 8.dp)
              .height(1.dp)
          ) {
            val strokeWidth = 2.dp.toPx()
            val dashWidth = 8.dp.toPx()
            val gap = 6.dp.toPx()
            var currentX = 0f
            while (currentX < size.width) {
              drawLine(
                color = Color(0xFFCBD5E1),
                start = Offset(currentX, 0f),
                end = Offset(currentX + dashWidth, 0f),
                strokeWidth = strokeWidth
              )
              currentX += dashWidth + gap
            }
          }

          // High-Res QR Code Box with Center Emblem
          Box(
            modifier = Modifier
              .size(220.dp)
              .padding(6.dp)
              .background(Color.White, RoundedCornerShape(10.dp))
              .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
          ) {
            if (qrBitmap != null) {
              Image(
                bitmap = qrBitmap.asImageBitmap(),
                contentDescription = "ABA KHQR Panha Phirum",
                modifier = Modifier.size(200.dp)
              )
              // Bakong Red Emblem Centerpiece
              Surface(
                shape = CircleShape,
                color = Color(0xFFD32F2F),
                border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                shadowElevation = 3.dp,
                modifier = Modifier.size(34.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Default.QrCode2,
                    contentDescription = "Bakong",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                  )
                }
              }
            } else {
              Text(
                text = "កំពុងផ្ទុក QR Code...",
                fontSize = 12.sp,
                color = Color(0xFF64748B)
              )
            }
          }
        }
      }

      // Optional Order Amount Banner
      if (amountKhr != null && amountKhr > 0) {
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFE8F5E9),
          border = androidx.compose.foundation.BorderStroke(1.dp, ArdbGreenPrimary),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "ទឹកប្រាក់ត្រូវទូទាត់:",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = Color(0xFF1E293B)
            )
            val usd = String.format(Locale.US, "%.2f", amountKhr / 4000.0)
            Column(horizontalAlignment = Alignment.End) {
              Text(
                text = "${NumberFormat.getNumberInstance(Locale.US).format(amountKhr)} ៛",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = ArdbGreenPrimary
              )
              Text(
                text = "≈ $$usd USD",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF64748B)
              )
            }
          }
        }
      }

      // Account Numbers Details
      Spacer(modifier = Modifier.height(12.dp))
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        // KHR Account Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(10.dp))
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(24.dp)
                .background(Color(0xFF0F2B3E), CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Text(text = "៛", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "KHR account:",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = Color(0xFF64748B)
            )
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = ABA_KHR_ACCOUNT,
              fontSize = 14.sp,
              fontWeight = FontWeight.Black,
              color = Color(0xFF0F172A)
            )
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(
              onClick = {
                clipboardManager.setText(AnnotatedString(ABA_KHR_ACCOUNT.replace(" ", "")))
                Toast.makeText(context, "បានចម្លងលេខគណនី KHR រួចរាល់", Toast.LENGTH_SHORT).show()
              },
              modifier = Modifier.size(26.dp)
            ) {
              Icon(
                Icons.Default.ContentCopy,
                contentDescription = "Copy KHR Account",
                tint = Color(0xFF00B2A9),
                modifier = Modifier.size(16.dp)
              )
            }
          }
        }

        // USD Account Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(10.dp))
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(24.dp)
                .background(Color(0xFF0F2B3E), CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Text(text = "$", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "USD account:",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = Color(0xFF64748B)
            )
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = ABA_USD_ACCOUNT,
              fontSize = 14.sp,
              fontWeight = FontWeight.Black,
              color = Color(0xFF0F172A)
            )
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(
              onClick = {
                clipboardManager.setText(AnnotatedString(ABA_USD_ACCOUNT.replace(" ", "")))
                Toast.makeText(context, "បានចម្លងលេខគណនី USD រួចរាល់", Toast.LENGTH_SHORT).show()
              },
              modifier = Modifier.size(26.dp)
            ) {
              Icon(
                Icons.Default.ContentCopy,
                contentDescription = "Copy USD Account",
                tint = Color(0xFF00B2A9),
                modifier = Modifier.size(16.dp)
              )
            }
          }
        }
      }

      // One-Click Direct Pay Button via ABA Mobile Universal Deep-Link
      if (showDirectPayButton) {
        Spacer(modifier = Modifier.height(14.dp))
        Button(
          onClick = {
            val payIntent = Intent(Intent.ACTION_VIEW, Uri.parse(ABA_PAY_LINK)).apply {
              flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            try {
              context.startActivity(payIntent)
            } catch (e: Exception) {
              Toast.makeText(context, "មិនអាចបើក ABA Mobile បានទេ", Toast.LENGTH_SHORT).show()
            }
          },
          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF004F71)),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .height(48.dp)
            .testTag("open_aba_mobile_button")
        ) {
          Icon(
            imageVector = Icons.Default.Launch,
            contentDescription = "Open ABA Mobile",
            tint = Color.White,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "បើកកម្មវិធី ABA Mobile ដើម្បីទូទាត់",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }

      // Bottom Brand Bar
      Spacer(modifier = Modifier.height(16.dp))
      Surface(
        color = Color(0xFF0F2B3E),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "ABA BANK",
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            color = Color.White,
            letterSpacing = 1.sp
          )
          Spacer(modifier = Modifier.width(8.dp))
          Box(
            modifier = Modifier
              .width(1.dp)
              .height(12.dp)
              .background(Color(0xFF64748B))
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "NATIONAL BANK OF CANADA GROUP",
            fontSize = 9.sp,
            color = Color(0xFF94A3B8)
          )
        }
      }
    }
  }
}

/**
 * ABA Payment Modal Dialog presented during Checkout
 */
@Composable
fun AbaPaymentDialog(
  amountKhr: Int,
  orderId: String,
  onDismiss: () -> Unit,
  onPaymentConfirmed: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 16.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Dialog Top Bar
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.QrCode2,
              contentDescription = "Payment",
              tint = ArdbGreenPrimary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "ទូទាត់ប្រាក់តាម ABA KHQR",
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark
            )
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Default.Close, contentDescription = "Close")
          }
        }

        HorizontalDivider(color = Color(0xFFF1F5F9))

        // Stand QR View
        Box(modifier = Modifier.padding(14.dp)) {
          AbaKhqrCard(
            amountKhr = amountKhr,
            showDirectPayButton = true
          )
        }

        // Instructions note
        Text(
          text = "ស្កេន ឬចុចប៊ូតុងខាងលើដើម្បីទូទាត់តាម ABA Mobile។ បន្ទាប់ពីទូទាត់រួច សូមចុចប៊ូតុងខាងក្រោមដើម្បីបញ្ជាក់។",
          fontSize = 11.5.sp,
          color = Color(0xFF64748B),
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Confirm Payment Button
        Button(
          onClick = onPaymentConfirmed,
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(50.dp)
            .testTag("confirm_aba_paid_button")
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Paid",
            tint = Color.White
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "ខ្ញុំបានទូទាត់ប្រាក់រួចរាល់ (I Have Paid)",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}


