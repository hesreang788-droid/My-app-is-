package com.example.model

import androidx.compose.runtime.compositionLocalOf

enum class AppLanguage(
  val code: String,
  val khmerName: String,
  val englishName: String,
  val flagEmoji: String
) {
  KHMER("km", "ភាសាខ្មែរ", "Khmer", "🇰🇭"),
  ENGLISH("en", "English", "English", "🇬🇧");

  val isKhmer: Boolean get() = this == KHMER
  val isEnglish: Boolean get() = this == ENGLISH

  fun t(kh: String, en: String): String = if (isKhmer) kh else en
}

val LocalAppLanguage = compositionLocalOf { AppLanguage.KHMER }
