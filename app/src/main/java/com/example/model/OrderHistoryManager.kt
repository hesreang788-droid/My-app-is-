package com.example.model

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder
import java.text.NumberFormat
import java.util.Locale

/**
 * Manages persistent order history and customer-merchant dispatch integration
 */
object OrderHistoryManager {
  private const val PREFS_NAME = "ardb_orders_prefs"
  private const val KEY_ORDERS = "saved_orders_list"

  const val STORE_MERCHANT_NAME = "PANHA PHIRUM (Safe Khmer Vegetables)"
  const val STORE_PHONE = "013520833"
  const val STORE_PHONE_DISPLAY = "013 520 833"
  // Telegram username / phone link for Panha Phirum
  const val STORE_TELEGRAM_LINK = "https://t.me/+85513520833"

  // Live Grab-style delivery courier details
  const val DRIVER_NAME = "Chea Piseth (ជា ពិសិដ្ឋ)"
  const val DRIVER_PHONE = "012345678"
  const val DRIVER_PHONE_DISPLAY = "012 345 678"
  const val DRIVER_VEHICLE = "Honda Dream 125 • ភ្នំពេញ 1JH-9284"
  const val DRIVER_RATING = "4.9"
  const val DRIVER_TRIPS = "1,450+"

  var activeLiveOrder: OrderReceipt? = null

  private var prefs: SharedPreferences? = null

  fun init(context: Context) {
    if (prefs == null) {
      prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
      // Set active live order to the most recent one if available
      val existing = getOrders()
      if (existing.isNotEmpty()) {
        activeLiveOrder = existing.first()
      }
    }
  }

  fun saveOrder(receipt: OrderReceipt) {
    activeLiveOrder = receipt
    val current = getOrders().toMutableList()
    current.add(0, receipt)
    val array = JSONArray()
    current.forEach { r ->
      val obj = JSONObject().apply {
        put("orderId", r.orderId)
        put("totalAmountKhr", r.totalAmountKhr)
        put("deliveryAddress", r.deliveryAddress)
        put("customerPhone", r.customerPhone)
        put("customerName", r.customerName)
        put("paymentMethod", r.paymentMethod)
        put("orderDate", r.orderDate)
        put("estimatedDelivery", r.estimatedDelivery)
        put("discountKhr", r.discountKhr)
        put("promoCodeApplied", r.promoCodeApplied ?: "")

        val itemsArr = JSONArray()
        r.items.forEach { cartItem ->
          val itemObj = JSONObject().apply {
            put("nameKhmer", cartItem.product.nameKhmer)
            put("nameEnglish", cartItem.product.nameEnglish)
            put("priceKhr", cartItem.product.priceKhr)
            put("unit", cartItem.product.unit)
            put("qty", cartItem.quantity)
          }
          itemsArr.put(itemObj)
        }
        put("items", itemsArr)
      }
      array.put(obj)
    }
    prefs?.edit()?.putString(KEY_ORDERS, array.toString())?.apply()
  }

  fun getOrders(): List<OrderReceipt> {
    val raw = prefs?.getString(KEY_ORDERS, null) ?: return emptyList()
    val list = mutableListOf<OrderReceipt>()
    try {
      val array = JSONArray(raw)
      for (i in 0 until array.length()) {
        val obj = array.getJSONObject(i)
        val itemsList = mutableListOf<CartItem>()
        val itemsArr = obj.optJSONArray("items")
        if (itemsArr != null) {
          for (j in 0 until itemsArr.length()) {
            val itemObj = itemsArr.getJSONObject(j)
            val product = FoodProduct(
              id = j + 1,
              category = FoodCategory.VEGETABLE,
              nameKhmer = itemObj.optString("nameKhmer", ""),
              nameEnglish = itemObj.optString("nameEnglish", ""),
              priceKhr = itemObj.optInt("priceKhr", 0),
              unit = itemObj.optString("unit", "1 គីឡូ"),
              farmSourceKhmer = "ខ្មែរ",
              descriptionKhmer = "កសិផលសុវត្ថិភាព"
            )
            itemsList.add(CartItem(product = product, quantity = itemObj.optInt("qty", 1)))
          }
        }
        list.add(
          OrderReceipt(
            orderId = obj.optString("orderId", ""),
            items = itemsList,
            totalAmountKhr = obj.optInt("totalAmountKhr", 0),
            deliveryAddress = obj.optString("deliveryAddress", ""),
            customerPhone = obj.optString("customerPhone", ""),
            customerName = obj.optString("customerName", "អតិថិជន"),
            paymentMethod = obj.optString("paymentMethod", ""),
            orderDate = obj.optString("orderDate", ""),
            estimatedDelivery = obj.optString("estimatedDelivery", "៣០ - ៤៥ នាទី"),
            discountKhr = obj.optInt("discountKhr", 0),
            promoCodeApplied = obj.optString("promoCodeApplied").ifBlank { null }
          )
        )
      }
    } catch (e: Exception) {
      e.printStackTrace()
    }
    return list
  }

  /**
   * Generates a clean, professional order message formatted for Telegram / WhatsApp / SMS
   */
  fun buildOrderSummaryMessage(receipt: OrderReceipt): String {
    val formattedTotal = NumberFormat.getNumberInstance(Locale.US).format(receipt.totalAmountKhr)
    val formattedDiscount = NumberFormat.getNumberInstance(Locale.US).format(receipt.discountKhr)

    return buildString {
      appendLine("📦 ការបញ្ជាទិញថ្មីពី Safe Khmer Vegetables")
      appendLine("━━━━━━━━━━━━━━━━━━━")
      appendLine("🔖 លេខកូដបញ្ជាទិញ: ${receipt.orderId}")
      appendLine("👤 អតិថិជន: ${receipt.customerName}")
      appendLine("📞 លេខទូរស័ព្ទ: ${receipt.customerPhone}")
      appendLine("📍 ទីតាំងដឹកជញ្ជូន: ${receipt.deliveryAddress}")
      appendLine("💳 វិធីសាស្ត្រទូទាត់: ${receipt.paymentMethod}")
      appendLine("━━━━━━━━━━━━━━━━━━━")
      appendLine("🛒 បញ្ជីទំនិញ:")
      receipt.items.forEachIndexed { idx, item ->
        val itemTotal = NumberFormat.getNumberInstance(Locale.US).format(item.product.priceKhr * item.quantity)
        appendLine("${idx + 1}. ${item.product.nameKhmer} (${item.product.unit}) x ${item.quantity} = $itemTotal ៛")
      }
      appendLine("━━━━━━━━━━━━━━━━━━━")
      if (receipt.discountKhr > 0) {
        appendLine("🏷️ បញ្ចុះតម្លៃ (${receipt.promoCodeApplied ?: "PROMO"}): -$formattedDiscount ៛")
      }
      appendLine("💰 ទឹកប្រាក់ត្រូវទូទាត់សរុប: $formattedTotal ៛")
      appendLine("━━━━━━━━━━━━━━━━━━━")
      appendLine("សូមជួយពិនិត្យ និងរៀបចំដឹកជញ្ជូនជូនអតិថិជនដោយក្តីអនុគ្រោះ!")
    }
  }

  /**
   * Open Telegram to dispatch the real-time order to the merchant
   */
  fun sendOrderViaTelegram(context: Context, receipt: OrderReceipt) {
    val message = buildOrderSummaryMessage(receipt)
    val encoded = try {
      URLEncoder.encode(message, "UTF-8")
    } catch (e: Exception) {
      message
    }
    // Attempt Telegram direct chat url, or standard ACTION_SEND chooser
    val telegramUrl = "https://t.me/share/url?url=$encoded"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(telegramUrl)).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    try {
      context.startActivity(intent)
    } catch (e: Exception) {
      // Fallback to generic share intent
      val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
      }
      context.startActivity(Intent.createChooser(shareIntent, "ផ្ញើការបញ្ជាទិញទៅកាន់ហាង"))
    }
  }

  /**
   * Dial store phone number directly
   */
  fun callStoreMerchant(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$STORE_PHONE")).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(intent)
  }

  /**
   * Dial driver phone number directly
   */
  fun callDriver(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$DRIVER_PHONE")).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(intent)
  }
}
