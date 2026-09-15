package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LocalAppLanguage
import com.example.model.PromoCodeRepository
import com.example.model.PromoDiscount
import com.example.model.PromoValidationResult
import com.example.model.UserSessionManager
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary

@Composable
fun PromoCodeBannerCard(
  onNavigateToFoodMarket: () -> Unit,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val keyboardController = LocalSoftwareKeyboardController.current
  val clipboardManager = LocalClipboardManager.current

  var promoInput by remember { mutableStateOf("") }
  val appliedPromo = PromoCodeRepository.activeAppliedPromo
  var errorMessage by remember { mutableStateOf<String?>(null) }
  var customSuccessMessage by remember { mutableStateOf<String?>(null) }

  // Auto-clear active promo if it was already used by the logged in user
  val currentUserPhone = UserSessionManager.getCurrentUser()?.phone
  androidx.compose.runtime.LaunchedEffect(appliedPromo, currentUserPhone) {
    if (appliedPromo != null && PromoCodeRepository.isCodeUsed(appliedPromo.code, currentUserPhone)) {
      PromoCodeRepository.activeAppliedPromo = null
    }
  }

  val activeStatusMessage = customSuccessMessage ?: if (appliedPromo != null) {
    if (lang.isKhmer) "បានប្រើកូដ ${appliedPromo.code} ជោគជ័យ! បញ្ចុះតម្លៃ ${appliedPromo.discountPercent}% លើគ្រប់ទំនិញក្នុងផ្សារ"
    else "Code ${appliedPromo.code} active! ${appliedPromo.discountPercent}% OFF all items in food market"
  } else null

  fun applyCode(codeStr: String) {
    val clean = codeStr.trim().uppercase()
    if (clean.isBlank()) {
      errorMessage = if (lang.isKhmer) "សូមបញ្ចូលលេខកូដបញ្ចុះតម្លៃ" else "Please enter a promo code"
      customSuccessMessage = null
      return
    }
    keyboardController?.hide()
    val userPhone = UserSessionManager.getCurrentUser()?.phone
    when (val result = PromoCodeRepository.validatePromoCode(clean, userPhone)) {
      is PromoValidationResult.Success -> {
        PromoCodeRepository.activeAppliedPromo = result.promo
        errorMessage = null
        customSuccessMessage = if (lang.isKhmer) {
          "បានប្រើកូដ ${result.promo.code} ជោគជ័យ! ${result.promo.titleKhmer}"
        } else {
          "Applied code ${result.promo.code} successfully! ${result.promo.titleEnglish}"
        }
      }
      is PromoValidationResult.AlreadyUsed -> {
        errorMessage = if (lang.isKhmer) {
          "កូដបញ្ចុះតម្លៃ '${result.code}' ត្រូវបានប្រើប្រាស់រួចហើយ (ប្រើបានតែម្តងប៉ុណ្ណោះ)"
        } else {
          "Promo code '${result.code}' has already been used (one-time use only)"
        }
        customSuccessMessage = null
      }
      is PromoValidationResult.NotFound -> {
        errorMessage = if (lang.isKhmer) {
          "កូដបញ្ចុះតម្លៃ '$clean' មិនត្រឹមត្រូវ ឬផុតកំណត់"
        } else {
          "Invalid or expired promo code '$clean'"
        }
        customSuccessMessage = null
      }
    }
  }

  Surface(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp)
      .testTag("promo_code_banner_card"),
    shape = RoundedCornerShape(24.dp),
    color = Color.White,
    border = BorderStroke(2.dp, Color.White),
    shadowElevation = 4.dp
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          brush = Brush.verticalGradient(
            colors = listOf(
              Color(0xFF0F382A),
              Color(0xFF064E3B),
              Color(0xFF042F2C)
            )
          )
        )
    ) {
      // Decorative background accents
      Box(
        modifier = Modifier
          .size(120.dp)
          .align(Alignment.TopEnd)
          .background(
            brush = Brush.radialGradient(
              colors = listOf(
                Color(0xFF10B981).copy(alpha = 0.25f),
                Color.Transparent
              )
            )
          )
      )

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp)
      ) {
        // Header badge and title
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f).padding(end = 8.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFF10B981).copy(alpha = 0.22f),
              modifier = Modifier.size(36.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.ConfirmationNumber,
                  contentDescription = "Promo Ticket",
                  tint = Color(0xFF6EE7B7),
                  modifier = Modifier.size(19.dp)
                )
              }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (lang.isKhmer) "បញ្ចូលកូដបញ្ចុះតម្លៃ" else "PROMO CODE & DISCOUNTS",
                color = Color.White,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = if (lang.isKhmer) "បញ្ចុះតម្លៃពិសេសលើការទិញកសិផល" else "Enter code to unlock savings",
                color = Color(0xFFA7F3D0),
                fontSize = 10.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }

          // Discount Tag Pill (Clean single line)
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFFF59E0B)
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Percent,
                contentDescription = null,
                tint = Color(0xFF451A03),
                modifier = Modifier.size(11.dp)
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = if (lang.isKhmer) "បញ្ចុះដល់ 100%" else "UP TO 100%",
                color = Color(0xFF451A03),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Input field and Apply Button (Vertically centered, high contrast, clean)
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.dp, if (promoInput.isNotEmpty()) Color(0xFF10B981) else Color(0xFFE2E8F0)),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.LocalOffer,
                contentDescription = null,
                tint = Color(0xFF10B981),
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
              ) {
                if (promoInput.isEmpty()) {
                  Text(
                    text = if (lang.isKhmer) "បញ្ចូលកូដបញ្ចុះតម្លៃ" else "Enter promo code",
                    fontSize = 12.sp,
                    color = Color(0xFF64748B),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                BasicTextField(
                  value = promoInput,
                  onValueChange = {
                    promoInput = it.uppercase()
                    errorMessage = null
                  },
                  singleLine = true,
                  textStyle = TextStyle(
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    letterSpacing = 0.5.sp
                  ),
                  keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Characters,
                    imeAction = ImeAction.Done
                  ),
                  keyboardActions = KeyboardActions(
                    onDone = { applyCode(promoInput) }
                  ),
                  cursorBrush = SolidColor(Color(0xFF10B981)),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("promo_code_input")
                )
              }
              if (promoInput.isNotEmpty()) {
                IconButton(
                  onClick = { promoInput = "" },
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Clear",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(14.dp)
                  )
                }
              }
            }
          }

          Button(
            onClick = { applyCode(promoInput) },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
            contentPadding = PaddingValues(horizontal = 16.dp),
            modifier = Modifier
              .height(44.dp)
              .testTag("apply_promo_button")
          ) {
            Text(
              text = if (lang.isKhmer) "ប្រើកូដ" else "Apply",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
        }

        // Feedback / Error / Success Message
        AnimatedVisibility(visible = errorMessage != null) {
          errorMessage?.let { error ->
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.ErrorOutline,
                contentDescription = null,
                tint = Color(0xFFFCA5A5),
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = error,
                color = Color(0xFFFCA5A5),
                fontSize = 11.sp,
                lineHeight = 14.sp
              )
            }
          }
        }

        AnimatedVisibility(visible = activeStatusMessage != null && errorMessage == null) {
          activeStatusMessage?.let { success ->
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
              ) {
                Icon(
                  imageVector = Icons.Default.CheckCircle,
                  contentDescription = null,
                  tint = Color(0xFF6EE7B7),
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = success,
                  color = Color(0xFF6EE7B7),
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold,
                  lineHeight = 14.sp
                )
              }
              if (appliedPromo != null) {
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = Color.White.copy(alpha = 0.15f),
                  modifier = Modifier.clickable {
                    PromoCodeRepository.activeAppliedPromo = null
                    customSuccessMessage = null
                  }
                ) {
                  Text(
                    text = if (lang.isKhmer) "ដកចេញ" else "Remove",
                    fontSize = 10.sp,
                    color = Color(0xFFFCA5A5),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                  )
                }
              }
            }
          }
        }

      }
    }
  }
}
