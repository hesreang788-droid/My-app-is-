package com.example.util

import com.example.model.AppLanguage

object AppStrings {
  // App Bar
  fun appTitle(lang: AppLanguage) = if (lang.isKhmer) "ផ្សារបន្លែខ្មែរសុវត្ថិភាព" else "Safe Khmer Vegetables Market"
  fun bankSubtitle(lang: AppLanguage) = if (lang.isKhmer) "មានលក់បោះដុំ បន្លែសុវត្ថិភាព ដាំក្នងរោងផ្ទះសំណាញ ដែលអនុវត្តតាមបទដ្ឋានកសិកម្មល្អនិងគិតគូពីសុវត្ថិភាពដល់អ្នកប្រើប្រាស់" else "Wholesale safe vegetables grown in greenhouse netting, following Good Agricultural Practices (GAP) for consumer safety"

  // Home Screen Cards
  fun foodMarket(lang: AppLanguage) = if (lang.isKhmer) "ផ្សារកសិផល" else "Agri & Food Market"
  fun foodMarketDesc(lang: AppLanguage) = if (lang.isKhmer) "បញ្ជាទិញកសិផល និងសាច់ស្រស់ៗពីកសិករខ្មែរ" else "Order fresh produce & meats directly from Khmer farmers"

  fun techSupport(lang: AppLanguage) = if (lang.isKhmer) "ជំនួយបច្ចេកទេស" else "Technical Support"
  fun techSupportDesc(lang: AppLanguage) = if (lang.isKhmer) "ឯកសារកសិកម្ម គម្រោងអាជីវកម្ម និងជំងឺដំណាំ" else "Agri docs, business ventures & disease control"

  fun otherServices(lang: AppLanguage) = if (lang.isKhmer) "ផ្សេងៗ" else "Other Services"
  fun otherServicesDesc(lang: AppLanguage) = if (lang.isKhmer) "ទីតាំងសាខា ARDB អត្រាប្តូរប្រាក់ និងទាក់ទង" else "ARDB branch locations, rates & contact info"

  fun commodityBannerTitle(lang: AppLanguage) = if (lang.isKhmer) "តារាងតម្លៃកសិផល" else "Agri Commodity Prices"
  fun commodityBannerSub(lang: AppLanguage) = if (lang.isKhmer) "បច្ចុប្បន្នភាពតម្លៃប្រចាំថ្ងៃ និងសប្តាហ៍" else "Daily & weekly agricultural market price updates"
  fun viewPrices(lang: AppLanguage) = if (lang.isKhmer) "មើលតម្លៃ" else "View Prices"

  // Food Market Screen
  fun foodMarketScreenTitle(lang: AppLanguage) = if (lang.isKhmer) "ទិញម្ហូបអាហារ និងកសិផល" else "Food & Produce Market"
  fun foodMarketScreenSub(lang: AppLanguage) = if (lang.isKhmer) "ផ្សារកសិផលសុវត្ថិភាពផ្ទាល់ពីកសិករ" else "Safe agricultural market direct from farmers"
  fun searchFoodPlaceholder(lang: AppLanguage) = if (lang.isKhmer) "ស្វែងរកម្ហូបអាហារ បន្លែ សាច់ ត្រី អង្ករ..." else "Search meat, vegetables, poultry, rice..."
  fun camGapFilter(lang: AppLanguage) = if (lang.isKhmer) "🌿 ស្តង់ដារ CamGAP" else "🌿 CamGAP / Organic"
  fun foodCatalogCount(lang: AppLanguage, count: Int) = if (lang.isKhmer) "មុខទំនិញម្ហូបអាហារ ($count)" else "Food Products Catalog ($count)"
  fun safeShopTitle(lang: AppLanguage) = if (lang.isKhmer) "ហាង បន្លែខ្មែរសុវត្ថិភាព" else "Safe Khmer Produce Store"
  fun safeShopDesc(lang: AppLanguage) = if (lang.isKhmer) "ផ្គត់ផ្គង់បន្លែ និងផ្លែឈើសរីរាង្គគុណភាពខ្ពស់ ទទួលស្គាល់ដោយក្រសួងកសិកម្ម។" else "Premium organic vegetables & fruits certified by Ministry of Agriculture."
  fun visitShop(lang: AppLanguage) = if (lang.isKhmer) "ចូលមើលហាង" else "Visit Shop"
  fun buy(lang: AppLanguage) = if (lang.isKhmer) "ទិញ" else "Buy"
  fun inStock(lang: AppLanguage) = if (lang.isKhmer) "មានក្នុងស្តុក" else "In Stock"
  fun outOfStock(lang: AppLanguage) = if (lang.isKhmer) "អស់ពីស្តុក" else "Out of Stock"
  fun marketRefPrice(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃទីផ្សារ" else "Market Ref"
  fun addToCart(lang: AppLanguage) = if (lang.isKhmer) "ដាក់កន្ត្រក" else "Add to Cart"
  fun buyNow(lang: AppLanguage) = if (lang.isKhmer) "ទិញភ្លាមៗ" else "Buy Now"
  fun cartTitle(lang: AppLanguage) = if (lang.isKhmer) "កន្ត្រកទំនិញរបស់អ្នក" else "Your Shopping Cart"
  fun cartEmpty(lang: AppLanguage) = if (lang.isKhmer) "មិនទាន់មានទំនិញក្នុងកន្ត្រកនៅឡើយទេ" else "Your cart is currently empty"
  fun total(lang: AppLanguage) = if (lang.isKhmer) "សរុប" else "Total"
  fun proceedCheckout(lang: AppLanguage) = if (lang.isKhmer) "បន្តការទូទាត់" else "Proceed to Checkout"
  fun items(lang: AppLanguage, count: Int) = if (lang.isKhmer) "$count មុខទំនិញ" else "$count items"
  fun officialPriceBoardShortcut(lang: AppLanguage) = if (lang.isKhmer) "តារាងតម្លៃទីផ្សារផ្លូវការ" else "Official Price Board"

  // Settings & Notifications
  fun settingsTitle(lang: AppLanguage) = if (lang.isKhmer) "ការកំណត់" else "Settings"
  fun languageOption(lang: AppLanguage) = if (lang.isKhmer) "ភាសា (Language)" else "Language"
  fun notificationsOption(lang: AppLanguage) = if (lang.isKhmer) "ការជូនដំណឹង" else "Notifications"
  fun notificationsDesc(lang: AppLanguage) = if (lang.isKhmer) "ទទួលដំណឹងពីតម្លៃទំនិញ និងព័ត៌មានកសិកម្ម" else "Receive notifications for prices and agri updates"
  fun darkModeOption(lang: AppLanguage) = if (lang.isKhmer) "រូបរាងងងឹត (Dark Mode)" else "Dark Mode"
  fun appVersion(lang: AppLanguage) = if (lang.isKhmer) "កំណែកម្មវិធី" else "App Version"
  fun close(lang: AppLanguage) = if (lang.isKhmer) "បិទ" else "Close"
  fun confirm(lang: AppLanguage) = if (lang.isKhmer) "យល់ព្រម" else "Confirm"
  fun toggleTo(lang: AppLanguage) = if (lang.isKhmer) "ប្តូរជា English" else "ប្តូរជា ភាសាខ្មែរ"

  // Commodity Menu
  fun commodityTitle(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃទំនិញ" else "Commodity Prices"
  fun commoditySub(lang: AppLanguage) = if (lang.isKhmer) "តាមដានតម្លៃកសិផល និងម្ហូបអាហារប្រចាំថ្ងៃ" else "Track daily agricultural & food commodity prices"
  fun dailyConsumerPrices(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃគ្រឿងឧបភោគបរិភោគប្រចាំថ្ងៃ" else "Daily Consumer Commodity Prices"
  fun weeklyAveragePrices(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃទំនិញជាមធ្យមប្រចាំសប្តាហ៍" else "Weekly Average Commodity Prices"
  fun exportRicePrices(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃអង្ករនាំចេញ (FOB)" else "Export Rice Prices (FOB)"
  fun agriProductsPrices(lang: AppLanguage) = if (lang.isKhmer) "តម្លៃកសិផលមួយចំនួន" else "Selected Agricultural Products Prices"
}
