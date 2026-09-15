package com.example.model

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

data class UserProfile(
  val name: String,
  val phone: String,
  val pin: String = "1234",
  val address: String = "ភ្នំពេញ (រាជធានី)",
  val isLoggedIn: Boolean = true,
  val role: String = "អតិថិជនទូទៅ", // Customer or Farmer
  val nickname: String = "S_0fHPi",
  val accountId: String = "1944339249389608960",
  val email: String? = null,
  val gender: String? = null,
  val birthday: String? = null,
  val isAppleLinked: Boolean = false,
  val isWechatLinked: Boolean = false,
  val isTelegramLinked: Boolean = true
) {
  fun toJson(): JSONObject {
    return JSONObject().apply {
      put("name", name)
      put("phone", phone)
      put("pin", pin)
      put("address", address)
      put("role", role)
      put("nickname", nickname)
      put("accountId", accountId)
      email?.let { put("email", it) }
      gender?.let { put("gender", it) }
      birthday?.let { put("birthday", it) }
      put("isAppleLinked", isAppleLinked)
      put("isWechatLinked", isWechatLinked)
      put("isTelegramLinked", isTelegramLinked)
    }
  }

  companion object {
    fun fromJson(json: JSONObject): UserProfile {
      return UserProfile(
        name = json.optString("name", "Panha"),
        phone = json.optString("phone", "012 345 678"),
        pin = json.optString("pin", "1234"),
        address = json.optString("address", "ភ្នំពេញ (រាជធានី)"),
        role = json.optString("role", "អតិថិជនទូទៅ"),
        isLoggedIn = true,
        nickname = json.optString("nickname", "S_0fHPi"),
        accountId = json.optString("accountId", "1944339249389608960"),
        email = if (json.has("email") && !json.isNull("email")) json.getString("email") else null,
        gender = if (json.has("gender") && !json.isNull("gender")) json.getString("gender") else null,
        birthday = if (json.has("birthday") && !json.isNull("birthday")) json.getString("birthday") else null,
        isAppleLinked = json.optBoolean("isAppleLinked", false),
        isWechatLinked = json.optBoolean("isWechatLinked", false),
        isTelegramLinked = json.optBoolean("isTelegramLinked", true)
      )
    }
  }
}

object UserSessionManager {
  private const val PREFS_NAME = "ardb_user_session"
  private const val KEY_IS_LOGGED_IN = "is_logged_in"
  private const val KEY_NAME = "user_name"
  private const val KEY_PHONE = "user_phone"
  private const val KEY_PIN = "user_pin"
  private const val KEY_ADDRESS = "user_address"
  private const val KEY_ROLE = "user_role"
  private const val KEY_NICKNAME = "user_nickname"
  private const val KEY_ACCOUNT_ID = "user_account_id"
  private const val KEY_EMAIL = "user_email"
  private const val KEY_GENDER = "user_gender"
  private const val KEY_BIRTHDAY = "user_birthday"
  private const val KEY_APPLE_LINKED = "user_apple_linked"
  private const val KEY_WECHAT_LINKED = "user_wechat_linked"
  private const val KEY_TELEGRAM_LINKED = "user_telegram_linked"
  private const val KEY_SAVED_ACCOUNTS = "saved_accounts_json"

  const val DEFAULT_APP_PIN = "1234"
  const val BACKUP_APP_PIN = "8888"

  // Pre-configured default demo accounts for existing/old users
  val defaultAccounts = listOf(
    UserProfile(
      name = "Panha Phirum",
      phone = "012 345 678",
      pin = "1234",
      address = "ខណ្ឌទួលគោក រាជធានីភ្នំពេញ",
      role = "អតិថិជនទូទៅ (Customer)"
    ),
    UserProfile(
      name = "Sokha Mean",
      phone = "098 765 432",
      pin = "1234",
      address = "ស្រុកកណ្តាលស្ទឹង ខេត្តកណ្តាល",
      role = "កសិករផ្គត់ផ្គង់ (Farmer)"
    ),
    UserProfile(
      name = "Bopha Chan",
      phone = "087 654 321",
      pin = "1234",
      address = "ផ្សារដើមគ រាជធានីភ្នំពេញ",
      role = "អាជីវករលក់ដុំ (Wholesale Buyer)"
    )
  )

  private var prefs: SharedPreferences? = null

  fun init(context: Context) {
    if (prefs == null) {
      prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
  }

  /**
   * Normalizes phone number by removing spaces, dashes, and country prefixes for easy matching
   */
  fun normalizePhone(raw: String): String {
    var p = raw.replace(" ", "").replace("-", "").replace("+855", "0")
    if (!p.startsWith("0") && p.length in 8..9) {
      p = "0$p"
    }
    return p
  }

  /**
   * Returns all accounts: default demo accounts + custom accounts registered by users
   */
  fun getAllAccounts(): List<UserProfile> {
    val p = prefs ?: return defaultAccounts
    val jsonString = p.getString(KEY_SAVED_ACCOUNTS, null)
    val customList = mutableListOf<UserProfile>()
    if (!jsonString.isNullOrBlank()) {
      try {
        val array = JSONArray(jsonString)
        for (i in 0 until array.length()) {
          val obj = array.getJSONObject(i)
          customList.add(UserProfile.fromJson(obj))
        }
      } catch (_: Exception) {}
    }

    // Merge custom list and default accounts, prioritizing custom updates by normalized phone
    val customMap = customList.associateBy { normalizePhone(it.phone) }
    val merged = defaultAccounts.map { customMap[normalizePhone(it.phone)] ?: it }.toMutableList()
    for (custom in customList) {
      if (merged.none { normalizePhone(it.phone) == normalizePhone(custom.phone) }) {
        merged.add(0, custom)
      }
    }
    return merged
  }

  /**
   * Saves a newly registered or updated user into SharedPreferences
   */
  fun registerNewUser(user: UserProfile) {
    val currentList = getAllAccounts().toMutableList()
    val norm = normalizePhone(user.phone)
    val index = currentList.indexOfFirst { normalizePhone(it.phone) == norm }
    if (index >= 0) {
      currentList[index] = user
    } else {
      currentList.add(0, user)
    }

    val array = JSONArray()
    for (acc in currentList) {
      array.put(acc.toJson())
    }
    prefs?.edit()?.putString(KEY_SAVED_ACCOUNTS, array.toString())?.apply()
    saveUser(user)
  }

  /**
   * Authenticates an old or new user using Phone Number + PIN code
   */
  fun authenticateWithPin(phone: String, enteredPin: String): Result<UserProfile> {
    val normPhone = normalizePhone(phone)
    val accounts = getAllAccounts()
    val matched = accounts.find { normalizePhone(it.phone) == normPhone }

    val cleanPin = enteredPin.trim()
    val isAppPinMatch = cleanPin == DEFAULT_APP_PIN || cleanPin == BACKUP_APP_PIN

    if (matched != null) {
      if (matched.pin == cleanPin || isAppPinMatch) {
        saveUser(matched)
        return Result.success(matched)
      } else {
        return Result.failure(Exception("PIN_INCORRECT"))
      }
    } else {
      // If user is not yet in the saved accounts list, but enters the App Default PIN (1234),
      // we allow instant sign-in for seamless verification
      if (isAppPinMatch && normPhone.length >= 8) {
        val newUser = UserProfile(
          name = "User ${normPhone.takeLast(4)}",
          phone = phone,
          pin = cleanPin,
          address = "ភ្នំពេញ (រាជធានី)"
        )
        registerNewUser(newUser)
        return Result.success(newUser)
      } else {
        return Result.failure(Exception("USER_NOT_FOUND"))
      }
    }
  }

  fun getCurrentUser(): UserProfile? {
    val p = prefs ?: return null
    val loggedIn = p.getBoolean(KEY_IS_LOGGED_IN, false)
    if (!loggedIn) return null
    return UserProfile(
      name = p.getString(KEY_NAME, "Panha") ?: "Panha",
      phone = p.getString(KEY_PHONE, "012 345 678") ?: "012 345 678",
      pin = p.getString(KEY_PIN, DEFAULT_APP_PIN) ?: DEFAULT_APP_PIN,
      address = p.getString(KEY_ADDRESS, "ភ្នំពេញ (រាជធានី)") ?: "ភ្នំពេញ (រាជធានី)",
      role = p.getString(KEY_ROLE, "អតិថិជនទូទៅ") ?: "អតិថិជនទូទៅ",
      isLoggedIn = true,
      nickname = p.getString(KEY_NICKNAME, "S_0fHPi") ?: "S_0fHPi",
      accountId = p.getString(KEY_ACCOUNT_ID, "1944339249389608960") ?: "1944339249389608960",
      email = p.getString(KEY_EMAIL, null),
      gender = p.getString(KEY_GENDER, null),
      birthday = p.getString(KEY_BIRTHDAY, null),
      isAppleLinked = p.getBoolean(KEY_APPLE_LINKED, false),
      isWechatLinked = p.getBoolean(KEY_WECHAT_LINKED, false),
      isTelegramLinked = p.getBoolean(KEY_TELEGRAM_LINKED, true)
    )
  }

  fun saveUser(user: UserProfile) {
    prefs?.edit()?.apply {
      putBoolean(KEY_IS_LOGGED_IN, true)
      putString(KEY_NAME, user.name)
      putString(KEY_PHONE, user.phone)
      putString(KEY_PIN, user.pin)
      putString(KEY_ADDRESS, user.address)
      putString(KEY_ROLE, user.role)
      putString(KEY_NICKNAME, user.nickname)
      putString(KEY_ACCOUNT_ID, user.accountId)
      putString(KEY_EMAIL, user.email)
      putString(KEY_GENDER, user.gender)
      putString(KEY_BIRTHDAY, user.birthday)
      putBoolean(KEY_APPLE_LINKED, user.isAppleLinked)
      putBoolean(KEY_WECHAT_LINKED, user.isWechatLinked)
      putBoolean(KEY_TELEGRAM_LINKED, user.isTelegramLinked)
      apply()
    }
  }

  fun logout() {
    prefs?.edit()?.apply {
      putBoolean(KEY_IS_LOGGED_IN, false)
      apply()
    }
  }
}
