package com.example.model

enum class ScreenRoute {
  HOME,
  FOOD_MARKET,
  COMMODITY_MENU,
  DAILY_CONSUMER_PRICES,
  WEEKLY_AVERAGE_PRICES,
  EXPORT_RICE_PRICES,
  AGRI_PRODUCTS_PRICES,
  TECHNICAL_SUPPORT_MENU,
  BUSINESS_PROJECTS,
  TECH_DOCUMENTS,
  PEST_DISEASE_GUIDE,
  OTHER_MENU,
  ITEM_DETAIL,
  BRANCHES_AND_SERVICES
}

enum class FoodCategory(val khmerLabel: String, val englishLabel: String, val iconEmoji: String) {
  SEASONING("គ្រឿងទេស (Ingredien-shop)", "Ingredien-shop", "🧂"),
  POULTRY_PORK("សាច់មាន់ (Chicken)", "Chicken", "🍗"),
  RICE("អង្ករ (Rice)", "Rice", "🍚"),
  BEEF("សាច់គោ (Beef)", "Beef", "🥩"),
  VEGETABLE("បន្លែ និងផ្លែឈើ", "Vegetable & Fruit", "🥬"),
  SNACK("នំ", "Snacks & Pastries", "🍪"),
  DRINK("ភេសជ្ជៈ", "Beverages", "🧃"),
  NOODLE("មី", "Noodles", "🍜"),
  CHOCOLATE("សូកូឡា", "Chocolate", "🍫"),
  MEAT("ប្រហិត|សាច់", "Meat & Meatballs", "🥩"),
  JELLY("ចាហួយ", "Jelly", "🍮"),
  DRIED_FRUIT("ផ្លែឈើក្រៀម", "Dried Fruit", "🥭"),
  ALL("ទាំងអស់", "All Products", "🛒")
}

data class FoodProduct(
  val id: Int,
  val nameKhmer: String,
  val nameEnglish: String,
  val category: FoodCategory,
  val priceKhr: Int,
  val unit: String,
  val farmSourceKhmer: String,
  val isCamGapOrOrganic: Boolean = true,
  val inStock: Boolean = true,
  val rating: Double = 4.9,
  val reviewCount: Int = 38,
  val descriptionKhmer: String,
  val officialMarketRefPriceKhr: Int? = null,
  val nutritionHighlights: String = "ស្រស់ធម្មជាតិ ១០០% គ្មានគីមីរក្សាទុក",
  val minQty: Int = 1,
  val imageRes: Int? = null,
  val customImageRes: Int? = imageRes,
  val subCategory: String = "",
  val packageSpec: String = "",
  val isWholesaleCase: Boolean = false,
  val caseUnits: Int = 1,
  val brandBadge: String = "C&H"
)

data class CartItem(
  val product: FoodProduct,
  val quantity: Int
)

data class OrderReceipt(
  val orderId: String,
  val items: List<CartItem>,
  val totalAmountKhr: Int,
  val deliveryAddress: String,
  val customerPhone: String,
  val customerName: String,
  val paymentMethod: String,
  val orderDate: String,
  val estimatedDelivery: String = "៣០ - ៤៥ នាទី",
  val discountKhr: Int = 0,
  val promoCodeApplied: String? = null
)

enum class PriceCategory(val khmerLabel: String, val englishLabel: String) {
  ALL("ទាំងអស់", "All"),
  BEEF("សាច់គោ", "Beef"),
  PORK("សាច់ជ្រូក", "Pork"),
  POULTRY("សាច់បក្សី / ពង", "Poultry & Eggs"),
  FISH("ត្រីសាច់", "Fish & Seafood"),
  VEGETABLE("បន្លែ / ដំណាំ", "Vegetables"),
  RICE("ស្រូវ-អង្ករ", "Rice & Grains")
}

data class CommodityItem(
  val id: Int,
  val nameKhmer: String,
  val nameEnglish: String,
  val unit: String,
  val prevWholesalePrice: Int,
  val prevRetailPrice: Int,
  val currWholesalePrice: Int,
  val currRetailPrice: Int,
  val wholesaleChangePercent: Double,
  val retailChangePercent: Double,
  val category: PriceCategory,
  val marketLocation: String = "ផ្សារដើមគ / ផ្សារធំថ្មី / អូឡាំពិក",
  val trendDescription: String = "ស្ថិរភាពតម្លៃលើទីផ្សាររាជធានីភ្នំពេញ"
)

data class AgriBusinessProject(
  val id: Int,
  val titleKhmer: String,
  val titleEnglish: String,
  val iconName: String,
  val shortDesc: String,
  val initialInvestment: String,
  val paybackPeriod: String,
  val expectedProfit: String,
  val keyRequirements: List<String>,
  val steps: List<String>
)

data class AgriTechnicalDoc(
  val id: Int,
  val titleKhmer: String,
  val titleEnglish: String,
  val categoryKhmer: String,
  val publishDate: String,
  val readTime: String,
  val summary: String,
  val contentSections: List<Pair<String, String>>
)

data class PestDiseaseItem(
  val id: Int,
  val nameKhmer: String,
  val nameEnglish: String,
  val targetCropOrAnimal: String,
  val symptomsKhmer: String,
  val preventionKhmer: String,
  val treatmentKhmer: String,
  val organicSolution: String
)

data class ArdbBranch(
  val nameKhmer: String,
  val nameEnglish: String,
  val address: String,
  val phone: String,
  val hours: String
)

