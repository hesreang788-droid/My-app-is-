package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary

/**
 * Compact pill-style language switcher [ 🇰🇭 KH | 🇬🇧 EN ]
 * Suitable for TopBars on both light and dark backgrounds.
 */
@Composable
fun LanguageTogglePill(
  currentLanguage: AppLanguage,
  onLanguageChange: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier,
  onDarkBackground: Boolean = false
) {
  val containerBg = if (onDarkBackground) Color.Black.copy(alpha = 0.22f) else Color(0xFFF1F5F9)
  val borderColor = if (onDarkBackground) Color.White.copy(alpha = 0.35f) else Color(0xFFE2E8F0)

  Surface(
    modifier = modifier
      .clip(RoundedCornerShape(20.dp))
      .border(1.dp, borderColor, RoundedCornerShape(20.dp))
      .testTag("language_toggle_pill"),
    color = containerBg,
    shape = RoundedCornerShape(20.dp)
  ) {
    Row(
      modifier = Modifier.padding(2.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      // Khmer Option
      LanguageItem(
        label = "🇰🇭 KH",
        isSelected = currentLanguage.isKhmer,
        onDarkBackground = onDarkBackground,
        onClick = { onLanguageChange(AppLanguage.KHMER) },
        testTag = "lang_btn_kh"
      )

      Spacer(modifier = Modifier.width(2.dp))

      // English Option
      LanguageItem(
        label = "🇬🇧 EN",
        isSelected = currentLanguage.isEnglish,
        onDarkBackground = onDarkBackground,
        onClick = { onLanguageChange(AppLanguage.ENGLISH) },
        testTag = "lang_btn_en"
      )
    }
  }
}

@Composable
private fun LanguageItem(
  label: String,
  isSelected: Boolean,
  onDarkBackground: Boolean,
  onClick: () -> Unit,
  testTag: String
) {
  val targetBg = when {
    isSelected && onDarkBackground -> Color.White
    isSelected && !onDarkBackground -> ArdbGreenPrimary
    else -> Color.Transparent
  }

  val targetTextColor = when {
    isSelected && onDarkBackground -> ArdbGreenDark
    isSelected && !onDarkBackground -> Color.White
    onDarkBackground -> Color.White.copy(alpha = 0.85f)
    else -> Color(0xFF64748B)
  }

  val bgAnimated by animateColorAsState(targetValue = targetBg, animationSpec = tween(180), label = "bg")
  val textAnimated by animateColorAsState(targetValue = targetTextColor, animationSpec = tween(180), label = "text")

  Box(
    modifier = Modifier
      .clip(RoundedCornerShape(16.dp))
      .background(bgAnimated)
      .clickable(onClick = onClick)
      .padding(horizontal = 6.dp, vertical = 3.dp)
      .testTag(testTag),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = label,
      fontSize = 9.5.sp,
      fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
      color = textAnimated,
      lineHeight = 13.sp
    )
  }
}
