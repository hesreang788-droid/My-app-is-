package com.example.model

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * State and logic for promotional vouchers and discount codes.
 */
data class PromoDiscount(
  val code: String,
  val discountPercent: Int = 0,
  val discountAmountKhr: Int = 0,
  val minSpendKhr: Int = 0,
  val titleKhmer: String,
  val titleEnglish: String,
  val descriptionKhmer: String,
  val descriptionEnglish: String
) {
  fun calculateDiscount(subtotalKhr: Int): Int {
    if (subtotalKhr < minSpendKhr) return 0
    return if (discountPercent > 0) {
      (subtotalKhr * discountPercent) / 100
    } else {
      discountAmountKhr.coerceAtMost(subtotalKhr)
    }
  }

  fun getDiscountedPrice(basePriceKhr: Int): Int {
    val discount = calculateDiscount(basePriceKhr)
    return (basePriceKhr - discount).coerceAtLeast(0)
  }
}

sealed class PromoValidationResult {
  data class Success(val promo: PromoDiscount) : PromoValidationResult()
  data class AlreadyUsed(val code: String) : PromoValidationResult()
  object NotFound : PromoValidationResult()
}

object PromoCodeRepository {
  private const val PREFS_NAME = "ardb_promo_codes_prefs"
  private const val KEY_USED_CODES = "used_promo_codes"
  private const val KEY_USED_USER_PREFIX = "used_user_"

  private var prefs: SharedPreferences? = null

  fun init(context: Context) {
    if (prefs == null) {
      prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
  }

  val availableCodes = listOf(
    PromoDiscount(
      code = "SAFEISGOOD",
      discountPercent = 20,
      minSpendKhr = 0,
      titleKhmer = "បញ្ចុះតម្លៃ ២០%",
      titleEnglish = "20% Off Orders",
      descriptionKhmer = "បញ្ចុះតម្លៃ ២០% លើការទិញកសិផលសុវត្ថិភាពខ្មែរ (ប្រើបានតែម្តង)",
      descriptionEnglish = "Get 20% discount on fresh produce orders (One-time use)"
    ),
    PromoDiscount(
      code = "SAVE25",
      discountPercent = 25,
      minSpendKhr = 0,
      titleKhmer = "បញ្ចុះតម្លៃ ២៥%",
      titleEnglish = "25% Off Orders",
      descriptionKhmer = "បញ្ចុះតម្លៃ ២៥% សម្រាប់ការបញ្ជាទិញទាំងអស់ (ប្រើបានតែម្តង)",
      descriptionEnglish = "Get 25% discount across all orders (One-time use)"
    ),
    PromoDiscount(
      code = "SEYLO",
      discountPercent = 100,
      minSpendKhr = 0,
      titleKhmer = "បញ្ចុះតម្លៃពិសេស ១០០% (ឥតគិតថ្លៃ)",
      titleEnglish = "100% Off (Free Order)",
      descriptionKhmer = "បញ្ចុះតម្លៃពិសេស ១០០% លើការបញ្ជាទិញទាំងស្រុង (ប្រើបានតែម្តង)",
      descriptionEnglish = "Special 100% total order discount (One-time use)"
    )
  )

  // In-memory set of used codes for rapid reactivity
  private val inMemoryUsedCodes = mutableSetOf<String>()
  private val inMemoryUserUsedCodes = mutableSetOf<String>()

  fun isCodeUsed(inputCode: String, customerPhone: String? = null): Boolean {
    val clean = inputCode.trim().uppercase()
    if (clean.isBlank()) return false

    // Check in-memory first
    if (inMemoryUsedCodes.contains(clean)) return true

    val cleanPhone = customerPhone?.let { UserSessionManager.normalizePhone(it) }
    if (cleanPhone != null && inMemoryUserUsedCodes.contains("${cleanPhone}_$clean")) {
      return true
    }

    // Check SharedPreferences
    val p = prefs
    if (p != null) {
      val globalSet = p.getStringSet(KEY_USED_CODES, emptySet()) ?: emptySet()
      if (globalSet.contains(clean)) {
        inMemoryUsedCodes.add(clean)
        return true
      }
      if (cleanPhone != null) {
        val userSet = p.getStringSet("$KEY_USED_USER_PREFIX$cleanPhone", emptySet()) ?: emptySet()
        if (userSet.contains(clean)) {
          inMemoryUserUsedCodes.add("${cleanPhone}_$clean")
          return true
        }
      }
    }
    return false
  }

  fun markCodeAsUsed(inputCode: String, customerPhone: String? = null) {
    val clean = inputCode.trim().uppercase()
    if (clean.isBlank()) return

    inMemoryUsedCodes.add(clean)
    val cleanPhone = customerPhone?.let { UserSessionManager.normalizePhone(it) }
    if (cleanPhone != null) {
      inMemoryUserUsedCodes.add("${cleanPhone}_$clean")
    }

    // Persist to SharedPreferences
    prefs?.let { p ->
      val currentGlobal = p.getStringSet(KEY_USED_CODES, emptySet())?.toMutableSet() ?: mutableSetOf()
      currentGlobal.add(clean)
      val editor = p.edit()
      editor.putStringSet(KEY_USED_CODES, currentGlobal)

      if (cleanPhone != null) {
        val userKey = "$KEY_USED_USER_PREFIX$cleanPhone"
        val currentUserSet = p.getStringSet(userKey, emptySet())?.toMutableSet() ?: mutableSetOf()
        currentUserSet.add(clean)
        editor.putStringSet(userKey, currentUserSet)
      }
      editor.apply()
    }

    // Clear active applied promo if it's the used one
    if (activeAppliedPromo?.code.equals(clean, ignoreCase = true)) {
      activeAppliedPromo = null
    }
  }

  fun validatePromoCode(inputCode: String, customerPhone: String? = null): PromoValidationResult {
    val clean = inputCode.trim().uppercase()
    if (clean.isBlank()) return PromoValidationResult.NotFound

    val found = availableCodes.find { it.code.equals(clean, ignoreCase = true) }
      ?: return PromoValidationResult.NotFound

    if (isCodeUsed(clean, customerPhone)) {
      return PromoValidationResult.AlreadyUsed(clean)
    }

    return PromoValidationResult.Success(found)
  }

  fun validateCode(inputCode: String, customerPhone: String? = null): PromoDiscount? {
    val clean = inputCode.trim().uppercase()
    if (isCodeUsed(clean, customerPhone)) return null
    return availableCodes.find { it.code.equals(clean, ignoreCase = true) }
  }

  // Active Promo Code applied reactively across the app
  var activeAppliedPromo by mutableStateOf<PromoDiscount?>(null)

  fun getEffectivePrice(basePriceKhr: Int): Int {
    val promo = activeAppliedPromo ?: return basePriceKhr
    if (isCodeUsed(promo.code)) {
      activeAppliedPromo = null
      return basePriceKhr
    }
    return promo.getDiscountedPrice(basePriceKhr)
  }
}
