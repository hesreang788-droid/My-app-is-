package com.example.ui.screens
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.FirebaseProductRepository
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Motorcycle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.example.model.OrderHistoryManager
import com.example.ui.components.AbaKhqrCard
import com.example.ui.components.AbaPaymentDialog
import com.example.R
import com.example.data.ArdbData
import com.example.data.ProductImageSlots
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.FoodCategory
import com.example.model.FoodProduct
import com.example.model.LocalAppLanguage
import com.example.model.OrderReceipt
import com.example.model.PromoCodeRepository
import com.example.model.PromoDiscount
import com.example.model.PromoValidationResult
import com.example.model.UserSessionManager
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.SafeKhmerVegLogo
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.util.AppStrings
import java.text.NumberFormat
import java.util.Locale

/**
 * Displays either the custom pasted picture (if configured in ProductImageSlots or FoodProduct.imageRes)
 * or a clean empty picture slot with an outline and category badge so user can paste their own picture.
 */
@Composable
fun ProductPictureSlot(
  product: FoodProduct,
  modifier: Modifier = Modifier,
  size: androidx.compose.ui.unit.Dp = 56.dp
) {
  val customPicture = ProductImageSlots.getPicture(product)
  if (customPicture != null) {
    Box(
      modifier = modifier
        .size(size)
        .clip(RoundedCornerShape(14.dp))
        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp))
    ) {
      Image(
        painter = painterResource(id = customPicture),
        contentDescription = product.nameKhmer,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
      )
    }
  } else {
    // Empty Picture Slot (Clean placeholder container ready for pasted picture)
    Surface(
      shape = RoundedCornerShape(14.dp),
      color = when (product.category) {
        FoodCategory.BEEF -> Color(0xFFFEF2F2)
        FoodCategory.POULTRY_PORK -> Color(0xFFFFF1F2)
        FoodCategory.VEGETABLE -> Color(0xFFF0FDF4)
        FoodCategory.RICE -> Color(0xFFFEFCE8)
        FoodCategory.SEASONING -> Color(0xFFFFFBEB)
        else -> Color(0xFFF1F5F9)
      },
      border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
      modifier = modifier.size(size)
    ) {
      Box(contentAlignment = Alignment.Center) {
        Text(
          text = getFoodProductItemEmoji(product),
          fontSize = if (size <= 44.dp) 20.sp else 28.sp
        )
      }
    }
  }
}


/**
 * Returns specific item emoji reflecting the actual produce (e.g. 🥕 for carrots, 🥓 for pork belly)
 */
fun getFoodProductItemEmoji(product: FoodProduct): String {
  val nameKh = product.nameKhmer.lowercase()
  val nameEn = product.nameEnglish.lowercase()

  return when {
    nameKh.contains("ពង") || nameKh.contains("ស៊ុត") || nameEn.contains("egg") -> "🥚"
    nameKh.contains("ត្រី") || nameEn.contains("fish") -> "🐟"
    nameKh.contains("បង្គា") || nameEn.contains("shrimp") -> "🦐"
    nameKh.contains("មឹក") || nameEn.contains("squid") -> "🦑"
    nameKh.contains("សាច់គោ") || nameEn.contains("beef") -> "🥩"
    nameKh.contains("បីជាន់") || nameEn.contains("belly") -> "🥓"
    nameKh.contains("ជំនី") || nameEn.contains("rib") -> "🍖"
    nameKh.contains("ជ្រូក") || nameEn.contains("pork") -> "🥩"
    nameKh.contains("មាន់") || nameEn.contains("chicken") || nameEn.contains("poultry") -> "🍗"
    nameKh.contains("ទា") || nameEn.contains("duck") -> "🦆"
    nameKh.contains("ការ៉ុត") || nameEn.contains("carrot") -> "🥕"
    nameKh.contains("ដំឡូង") || nameEn.contains("potato") -> "🥔"
    nameKh.contains("ប៉េងប៉ោះ") || nameEn.contains("tomato") -> "🍅"
    nameKh.contains("ត្រសក់") || nameEn.contains("cucumber") -> "🥒"
    nameKh.contains("ពោត") || nameEn.contains("corn") -> "🌽"
    nameKh.contains("ម្ទេស") || nameEn.contains("chili") -> "🌶️"
    nameKh.contains("ម្រេច") || nameEn.contains("pepper") -> "🫑"
    nameKh.contains("ខ្ទឹមបារាំង") || nameKh.contains("ខ្ទឹមក្រហម") || nameEn.contains("onion") || nameEn.contains("shallot") -> "🧅"
    nameKh.contains("ខ្ទឹមស") || nameEn.contains("garlic") -> "🧄"
    nameKh.contains("ផ្សិត") || nameEn.contains("mushroom") -> "🍄"
    nameKh.contains("ល្ពៅ") || nameEn.contains("pumpkin") -> "🎃"
    nameKh.contains("ចេក") || nameEn.contains("banana") -> "🍌"
    nameKh.contains("ស្វាយ") || nameEn.contains("mango") -> "🥭"
    nameKh.contains("ក្រូច") || nameEn.contains("orange") || nameEn.contains("citrus") -> "🍊"
    nameKh.contains("ឪឡឹក") || nameEn.contains("watermelon") -> "🍉"
    nameKh.contains("អង្ករ") || nameKh.contains("បាយ") || nameEn.contains("rice") -> "🍚"
    nameKh.contains("ស្រូវ") || nameEn.contains("paddy") -> "🌾"
    nameKh.contains("ទឹកត្រី") || nameKh.contains("ទឹកស៊ីអ៊ីវ") || nameEn.contains("sauce") -> "🍶"
    nameKh.contains("ស្ករ") || nameEn.contains("sugar") -> "🍯"
    nameKh.contains("អំបិល") || nameEn.contains("salt") -> "🧂"
    nameKh.contains("ស្ពៃ") || nameKh.contains("ត្រកួន") || nameKh.contains("ខាត់ណា") || nameKh.contains("សាឡាដ") || nameEn.contains("cabbage") || nameEn.contains("spinach") -> "🥬"
    else -> product.category.iconEmoji
  }
}

fun getFoodCategoryDefaultImageRes(category: FoodCategory): Int {
  return when (category) {
    FoodCategory.BEEF -> R.drawable.img_category_beef_fresh_1788420449987
    FoodCategory.POULTRY_PORK -> R.drawable.img_category_poultry_1788351400714
    FoodCategory.VEGETABLE -> R.drawable.img_category_vegetables_1788351416274
    FoodCategory.RICE -> R.drawable.img_category_rice_1788351435920
    FoodCategory.SEASONING -> R.drawable.img_category_seasoning_1788351454484
    FoodCategory.SNACK -> R.drawable.img_snack_shrimp_cheeks
    FoodCategory.DRINK -> R.drawable.img_category_vegetables_1788351416274
    FoodCategory.NOODLE -> R.drawable.img_snack_shrimp_cheeks
    FoodCategory.CHOCOLATE -> R.drawable.img_snack_japanese_cookies
    FoodCategory.MEAT -> R.drawable.img_category_beef_fresh_1788420449987
    FoodCategory.JELLY -> R.drawable.img_snack_japanese_cookies
    FoodCategory.DRIED_FRUIT -> R.drawable.img_snack_mixed_nuts
    FoodCategory.ALL -> R.drawable.img_category_vegetables_1788351416274
    else -> R.drawable.img_category_vegetables_1788351416274
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodMarketScreen(
  onBackClick: () -> Unit,
  onNavigateToPriceTable: () -> Unit,
  onNavigateToTracking: (OrderReceipt) -> Unit = {},
  onLanguageToggle: (AppLanguage) -> Unit = {},
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val context = LocalContext.current

  // 1. LIVE FIRESTORE STREAM (falls back to local data initially)
  val liveProducts by FirebaseProductRepository.getProductsFlow().collectAsStateWithLifecycle(
    initialValue = ArdbData.foodProducts
  )

  var selectedCategory by remember { mutableStateOf(FoodCategory.SEASONING) }
  var selectedSubCategory by remember { mutableStateOf("ទាំងអស់") }
  var searchQuery by remember { mutableStateOf("") }
  var onlyCamGap by remember { mutableStateOf(false) }

  // Cart State
  val cartItems = remember { mutableStateListOf<CartItem>() }
  var selectedProductForDetail by remember { mutableStateOf<FoodProduct?>(null) }
  var showCartSheet by remember { mutableStateOf(false) }
  var confirmedOrderReceipt by remember { mutableStateOf<OrderReceipt?>(null) }
  var pendingAbaOrderReceipt by remember { mutableStateOf<OrderReceipt?>(null) }
  var showAbaStandDialog by remember { mutableStateOf(false) }
  var showOrderHistoryDialog by remember { mutableStateOf(false) }

  val totalCartCount by remember { derivedStateOf { cartItems.sumOf { it.quantity } } }
  val rawCartSubtotal by remember { derivedStateOf { cartItems.sumOf { it.product.priceKhr * it.quantity } } }
  val totalCartAmount by remember {
    derivedStateOf {
      val raw = cartItems.sumOf { it.product.priceKhr * it.quantity }
      val promo = PromoCodeRepository.activeAppliedPromo
      val discount = promo?.calculateDiscount(raw) ?: 0
      (raw - discount).coerceAtLeast(0)
    }
  }
  val cartQuantities by remember { derivedStateOf { cartItems.associate { it.product.id to it.quantity } } }

  fun addToCart(product: FoodProduct, qty: Int = 1) {
    val existingIndex = cartItems.indexOfFirst { it.product.id == product.id }
    if (existingIndex >= 0) {
      val existing = cartItems[existingIndex]
      cartItems[existingIndex] = existing.copy(quantity = existing.quantity + qty)
    } else {
      cartItems.add(CartItem(product = product, quantity = qty))
    }
  }

  fun updateCartQty(productId: Int, delta: Int) {
    val index = cartItems.indexOfFirst { it.product.id == productId }
    if (index >= 0) {
      val newQty = cartItems[index].quantity + delta
      if (newQty <= 0) {
        cartItems.removeAt(index)
      } else {
        cartItems[index] = cartItems[index].copy(quantity = newQty)
      }
    }
  }

  // 2. FILTERED PRODUCTS USING LIVE DATA
  val filteredProducts by remember(liveProducts, selectedCategory, selectedSubCategory, searchQuery, onlyCamGap) {
    derivedStateOf {
      val query = searchQuery.trim()
      liveProducts.filter { product ->
        val matchesCategory = when (selectedCategory) {
          FoodCategory.ALL -> true
          FoodCategory.SEASONING -> product.category == FoodCategory.SEASONING
          FoodCategory.POULTRY_PORK -> product.category == FoodCategory.POULTRY_PORK
          FoodCategory.RICE -> product.category == FoodCategory.RICE
          FoodCategory.BEEF -> product.category == FoodCategory.BEEF
          FoodCategory.VEGETABLE -> product.category == FoodCategory.VEGETABLE
          FoodCategory.MEAT -> product.category == FoodCategory.MEAT || product.category == FoodCategory.BEEF || product.category == FoodCategory.POULTRY_PORK
          else -> product.category == selectedCategory
        }
        val matchesSubCategory = if (selectedSubCategory == " " || selectedSubCategory.isBlank() || selectedSubCategory == "ទាំងអស់") {
          true
        } else {
          product.subCategory.equals(selectedSubCategory, ignoreCase = true) ||
            product.nameKhmer.contains(selectedSubCategory, ignoreCase = true) ||
            product.descriptionKhmer.contains(selectedSubCategory, ignoreCase = true)
        }
        val matchesSearch = query.isBlank() ||
          product.nameKhmer.contains(query, ignoreCase = true) ||
          product.nameEnglish.contains(query, ignoreCase = true) ||
          product.farmSourceKhmer.contains(query, ignoreCase = true)
        val matchesCamGap = !onlyCamGap || product.isCamGapOrOrganic
        matchesCategory && matchesSubCategory && matchesSearch && matchesCamGap
      }
    }
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color.White,
              shadowElevation = 1.dp,
              modifier = Modifier.size(36.dp)
            ) {
              Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(2.dp)) {
                SafeKhmerVegLogo(modifier = Modifier.size(32.dp))
              }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text(
                text = if (lang.isKhmer) "ផ្សារបន្លែខ្មែរសុវត្ថិភាព" else "Safe Khmer Vegetables Market",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = if (lang.isKhmer) "ដាំក្នុងរោងផ្ទះសំណាញ់ • ស្តង់ដារកសិកម្មល្អ" else "Greenhouse Netting • GAP Standards",
                fontSize = 10.5.sp,
                color = Color(0xFF64748B),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("food_market_back_button")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
              tint = ArdbGreenDark
            )
          }
        },
        actions = {
          // Language Switcher in Top Bar
          LanguageTogglePill(
            currentLanguage = lang,
            onLanguageChange = onLanguageToggle,
            onDarkBackground = false,
            modifier = Modifier.padding(end = 4.dp)
          )

          // Shortcut to View Official Market Reference Prices
          IconButton(
            onClick = onNavigateToPriceTable,
            modifier = Modifier.testTag("market_price_reference_button")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ReceiptLong,
              contentDescription = "Official Prices Table",
              tint = ArdbGreenPrimary
            )
          }

          // Order History Button
          IconButton(
            onClick = { showOrderHistoryDialog = true },
            modifier = Modifier.testTag("order_history_button")
          ) {
            Icon(
              imageVector = Icons.Default.History,
              contentDescription = "Order History",
              tint = ArdbGreenDark
            )
          }

          // Cart Button with Badge
          BadgedBox(
            badge = {
              if (totalCartCount > 0) {
                Badge(
                  containerColor = Color(0xFFE53935),
                  contentColor = Color.White
                ) {
                  Text(text = "$totalCartCount", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
              }
            },
            modifier = Modifier.padding(end = 8.dp)
          ) {
            IconButton(
              onClick = { showCartSheet = true },
              modifier = Modifier.testTag("open_cart_button")
            ) {
              Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Cart",
                tint = ArdbGreenDark
              )
            }
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = Color.White
        )
      )
    },
    floatingActionButton = {
      Column(horizontalAlignment = Alignment.End) {
        // Floating Grab-Style Live Delivery Tracking Banner if an active order exists
        val activeOrder = OrderHistoryManager.activeLiveOrder
        if (activeOrder != null) {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFF0F172A),
            shadowElevation = 6.dp,
            border = BorderStroke(1.5.dp, Color(0xFF00B14F)),
            modifier = Modifier
              .padding(bottom = 8.dp)
              .clickable { onNavigateToTracking(activeOrder) }
              .testTag("floating_live_grab_banner")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(8.dp)
                  .background(Color(0xFF00B14F), CircleShape)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Icon(
                imageVector = Icons.Default.Motorcycle,
                contentDescription = null,
                tint = Color(0xFF4ADE80),
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (lang.isKhmer) "🛵 កំពុងដឹកជញ្ជូន • តាមដានផ្ទាល់" else "🛵 Live Grab Delivery • Track Order",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }
        }

        if (totalCartCount > 0 && !showCartSheet) {
          FloatingActionButton(
            onClick = { showCartSheet = true },
            containerColor = ArdbGreenPrimary,
            contentColor = Color.White,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.testTag("floating_cart_fab")
          ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.ShoppingBag,
              contentDescription = "Cart Items"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text(
                text = if (lang.isKhmer) "$totalCartCount មុខទំនិញ" else "$totalCartCount items",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
              )
              val activePromo = PromoCodeRepository.activeAppliedPromo
              if (activePromo != null && activePromo.discountPercent > 0 && totalCartCount > 0) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "${formatKhr(rawCartSubtotal)} ៛",
                    fontSize = 9.5.sp,
                    color = Color.White.copy(alpha = 0.7f),
                    style = TextStyle(textDecoration = TextDecoration.LineThrough)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = if (totalCartAmount == 0) "0 ៛ (FREE)" else "${formatKhr(totalCartAmount)} ៛",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF86EFAC)
                  )
                }
              } else {
                Text(
                  text = "${formatKhr(totalCartAmount)} ៛",
                  fontSize = 11.sp
                )
              }
            }
          }
        }
      }
    }
  },
  containerColor = Color(0xFFF8FAF9),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      // Search Bar & Filter Strip
      Surface(
        color = Color.White,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
          // Clean, modern search bar with proper vertical alignment and clear contrast
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFF1F5F9),
            border = BorderStroke(1.dp, if (searchQuery.isNotEmpty()) Color(0xFF1B4D7E) else Color(0xFFE2E8F0)),
            modifier = Modifier
              .fillMaxWidth()
              .height(44.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = if (searchQuery.isNotEmpty()) Color(0xFF1B4D7E) else Color(0xFF64748B),
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(10.dp))
              Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
              ) {
                if (searchQuery.isEmpty()) {
                  Text(
                    text = if (lang.isKhmer) "ស្វែងរកមុខទំនិញ (បន្លែ ផ្លែឈើ សាច់ គ្រឿងទេស)..." else "Search products (vegetables, meat, spices)...",
                    fontSize = 13.5.sp,
                    color = Color(0xFF64748B),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                BasicTextField(
                  value = searchQuery,
                  onValueChange = { searchQuery = it },
                  singleLine = true,
                  textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = Color(0xFF1E293B),
                    fontWeight = FontWeight.Medium
                  ),
                  cursorBrush = SolidColor(Color(0xFF1B4D7E)),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("food_search_input")
                )
              }
              if (searchQuery.isNotEmpty()) {
                IconButton(
                  onClick = { searchQuery = "" },
                  modifier = Modifier.size(28.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Clear search",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(16.dp)
                  )
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Row 1: Primary Category Tabs (matching requested categories)
          val primaryCategories = listOf(
            FoodCategory.SEASONING,
            FoodCategory.POULTRY_PORK,
            FoodCategory.RICE,
            FoodCategory.BEEF,
            FoodCategory.VEGETABLE,
            FoodCategory.ALL
          )

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
          ) {
            items(primaryCategories) { cat ->
              val isSelected = cat == selectedCategory
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (isSelected) Color(0xFF1B4D7E) else Color(0xFFE5E7EB),
                border = BorderStroke(1.dp, if (isSelected) Color(0xFF1B4D7E) else Color(0xFFD1D5DB)),
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .clickable {
                    selectedCategory = cat
                    selectedSubCategory = "ទាំងអស់"
                  }
                  .testTag("category_chip_${cat.name}")
              ) {
                Text(
                  text = when (cat) {
                    FoodCategory.SEASONING -> "គ្រឿងទេស (Ingredien-shop)"
                    FoodCategory.POULTRY_PORK -> "សាច់មាន់ (Chicken)"
                    FoodCategory.RICE -> "អង្ករ (Rice)"
                    FoodCategory.BEEF -> "សាច់គោ (Beef)"
                    FoodCategory.VEGETABLE -> "បន្លែ និងផ្លែឈើ (Veg & Fruit)"
                    else -> cat.khmerLabel
                  },
                  fontSize = 13.sp,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                  color = if (isSelected) Color.White else Color(0xFF374151),
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(6.dp))

          // Row 2: Subcategory Tabs
          val currentSubCategories = when (selectedCategory) {
            FoodCategory.SEASONING -> listOf("ទាំងអស់", "ទឹកត្រី", "ទឹកស៊ីអ៊ីវ", "ប្រេង", "ស្ករ", "អំបិល", "ម្សៅស៊ុប", "មី", "មីគោក")
            FoodCategory.POULTRY_PORK -> listOf("ទាំងអស់", "មាន់ស្រែ", "សាច់ជ្រូក", "ភ្លៅ", "ស្លាប", "សាច់", "ឆ្អឹង", "គ្រឿងក្នុង")
            FoodCategory.RICE -> listOf("ទាំងអស់", "ផ្កាម្លិះ", "សែនក្រអូប")
            FoodCategory.BEEF -> listOf("ទាំងអស់", "សាច់ស្មា", "ឆ្អឹងជំនី", "ចំឡក", "សាច់ភ្លៅ", "បាងមុខ", "សាច់បូក", "សាច់បីជាន់", "ប្រហិត")
            FoodCategory.VEGETABLE -> listOf("ទាំងអស់", "ស្ពៃ", "ខាត់ណា", "ត្រសក់", "ម្ទេស", "ប៉េងប៉ោះ", "មណ្ឌុលគីរី", "ផ្លែឈើ", "ពង")
            else -> listOf("ទាំងអស់")
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
          ) {
            items(currentSubCategories) { subCat ->
              val isSelected = subCat == selectedSubCategory
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (isSelected) Color(0xFF1B4D7E) else Color(0xFFE5E7EB),
                border = BorderStroke(1.dp, if (isSelected) Color(0xFF1B4D7E) else Color(0xFFD1D5DB)),
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .clickable { selectedSubCategory = subCat }
                  .testTag("subcategory_chip_$subCat")
              ) {
                Text(
                  text = subCat,
                  fontSize = 12.sp,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                  color = if (isSelected) Color.White else Color(0xFF374151),
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
              }
            }
          }
        }
      }

      // Main Food Catalog Grid (2-Column Layout matching requested design)
      LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        // Header Results Count & Filter Chips
        item(span = { GridItemSpan(2) }) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 2.dp, vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                shape = RoundedCornerShape(4.dp),
                color = Color(0xFF1B4D7E),
                modifier = Modifier.size(width = 4.dp, height = 15.dp)
              ) {}
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "${selectedCategory.khmerLabel} > $selectedSubCategory (${filteredProducts.size})",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B)
              )
            }

            FilterChip(
              selected = onlyCamGap,
              onClick = { onlyCamGap = !onlyCamGap },
              label = {
                Text(
                  text = if (lang.isKhmer) "🌿 CamGAP" else "🌿 CamGAP",
                  fontSize = 11.sp,
                  maxLines = 1,
                  softWrap = false
                )
              },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = Color(0xFFDCFCE7),
                selectedLabelColor = ArdbGreenDark
              )
            )
          }
        }

        // Active Promo Code Banner inside Market Catalog
        val activePromo = PromoCodeRepository.activeAppliedPromo
        if (activePromo != null && activePromo.discountPercent > 0) {
          item(span = { GridItemSpan(2) }) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFFECFDF5),
              border = BorderStroke(1.dp, Color(0xFF10B981)),
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.weight(1f)
                ) {
                  Icon(
                    imageVector = Icons.Default.LocalOffer,
                    contentDescription = null,
                    tint = Color(0xFF059669),
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Column {
                    Text(
                      text = if (lang.isKhmer) "🎉 កូដ ${activePromo.code} បានបញ្ចុះ ${activePromo.discountPercent}% លើគ្រប់ទំនិញ!" else "🎉 Code ${activePromo.code} Applied: ${activePromo.discountPercent}% OFF All Items!",
                      fontSize = 12.5.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color(0xFF065F46)
                    )
                    Text(
                      text = if (lang.isKhmer) "តម្លៃខាងក្រោមត្រូវបានកែប្រែបញ្ចុះរួចរាល់ មិនចាំបាច់គិតបន្ថែម" else "Prices below reflect your active discount",
                      fontSize = 10.5.sp,
                      color = Color(0xFF047857)
                    )
                  }
                }
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = Color(0xFFDC2626).copy(alpha = 0.1f),
                  modifier = Modifier.clickable {
                    PromoCodeRepository.activeAppliedPromo = null
                  }
                ) {
                  Text(
                    text = if (lang.isKhmer) "ដកកូដចេញ" else "Remove",
                    fontSize = 10.5.sp,
                    color = Color(0xFFDC2626),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }
              }
            }
          }
        }

        // Food Items Grid (2 Columns)
        if (filteredProducts.isEmpty()) {
          item(span = { GridItemSpan(2) }) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 40.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "No items",
                tint = Color(0xFFCBD5E1),
                modifier = Modifier.size(54.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))
              Text(
                text = if (lang.isKhmer) "មិនមានមុខទំនិញដែលត្រូវនឹងការស្វែងរកទេ" else "No food products match your search query",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF64748B)
              )
            }
          }
        } else {
          items(
            items = filteredProducts,
            key = { it.id },
            contentType = { "FoodProduct" }
          ) { product ->
            val cartQty = cartQuantities[product.id] ?: 0

            FoodProductCard(
              product = product,
              cartQuantity = cartQty,
              onItemClick = { selectedProductForDetail = product },
              onAddToCart = { addToCart(product, 1) },
              onIncreaseQty = { updateCartQty(product.id, 1) },
              onDecreaseQty = { updateCartQty(product.id, -1) }
            )
          }
        }

        item(span = { GridItemSpan(2) }) {
          Spacer(modifier = Modifier.height(60.dp))
        }
      }
    }
  }

  // Product Detail Bottom Sheet
  selectedProductForDetail?.let { product ->
    ProductDetailBottomSheet(
      product = product,
      onDismiss = { selectedProductForDetail = null },
      onAddToCart = { qty ->
        addToCart(product, qty)
        selectedProductForDetail = null
      },
      onBuyNow = { qty ->
        addToCart(product, qty)
        selectedProductForDetail = null
        showCartSheet = true
      }
    )
  }

  // Shopping Cart & Checkout Bottom Sheet
  if (showCartSheet) {
    CartAndCheckoutBottomSheet(
      cartItems = cartItems,
      onDismiss = { showCartSheet = false },
      onIncreaseQty = { id -> updateCartQty(id, 1) },
      onDecreaseQty = { id -> updateCartQty(id, -1) },
      onRemoveItem = { id ->
        val item = cartItems.find { it.product.id == id }
        if (item != null) cartItems.remove(item)
      },
      onOrderPlaced = { receipt ->
        showCartSheet = false
        if (receipt.paymentMethod.contains("ABA") || receipt.paymentMethod.contains("KHQR")) {
          // Trigger ABA QR Payment dialog first
          pendingAbaOrderReceipt = receipt
        } else {
          // COD Order placed directly
          confirmedOrderReceipt = receipt
          cartItems.clear()
          // Mark promo code as permanently used for this customer
          receipt.promoCodeApplied?.let { usedPromo ->
            PromoCodeRepository.markCodeAsUsed(usedPromo, receipt.customerPhone)
          }
          PromoCodeRepository.activeAppliedPromo = null
          // Save order persistently for real customer history
          OrderHistoryManager.saveOrder(receipt)
        }
      }
    )
  }

  // ABA KHQR Payment Modal Dialog
  pendingAbaOrderReceipt?.let { receipt ->
    AbaPaymentDialog(
      amountKhr = receipt.totalAmountKhr,
      orderId = receipt.orderId,
      onDismiss = { pendingAbaOrderReceipt = null },
      onPaymentConfirmed = {
        val confirmed = pendingAbaOrderReceipt ?: receipt
        pendingAbaOrderReceipt = null
        confirmedOrderReceipt = confirmed
        cartItems.clear()
        // Mark promo code as permanently used for this customer
        confirmed.promoCodeApplied?.let { usedPromo ->
          PromoCodeRepository.markCodeAsUsed(usedPromo, confirmed.customerPhone)
        }
        PromoCodeRepository.activeAppliedPromo = null
        // Save order persistently for real customer history
        OrderHistoryManager.saveOrder(confirmed)
      }
    )
  }

  // Standalone ABA' QR Card Stand Dialog
  if (showAbaStandDialog) {
    Dialog(onDismissRequest = { showAbaStandDialog = false }) {
      Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp)
            .verticalScroll(rememberScrollState()),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "ABA' QR សម្រាប់ទូទាត់ប្រាក់",
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark
            )
            IconButton(onClick = { showAbaStandDialog = false }) {
              Icon(Icons.Default.Close, contentDescription = "Close")
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          AbaKhqrCard(
            modifier = Modifier.fillMaxWidth(),
            showDirectPayButton = true
          )
        }
      }
    }
  }

  // Order Success Confirmation Dialog
  confirmedOrderReceipt?.let { receipt ->
    OrderSuccessDialog(
      receipt = receipt,
      onDismiss = { confirmedOrderReceipt = null },
      onTrackLiveOrder = { onNavigateToTracking(it) },
      onShowAbaQrAgain = {
        showAbaStandDialog = true
      }
    )
  }

  // Order History Dialog
  if (showOrderHistoryDialog) {
    OrderHistoryDialog(
      onDismiss = { showOrderHistoryDialog = false },
      onTrackLiveOrder = { onNavigateToTracking(it) }
    )
  }
}

/**
 * Single Food Product Item Card (2-Column Grid Layout matching reference design)
 */
@Composable
fun FoodProductCard(
  product: FoodProduct,
  cartQuantity: Int,
  onItemClick: () -> Unit,
  onAddToCart: () -> Unit,
  onIncreaseQty: () -> Unit,
  onDecreaseQty: () -> Unit,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val activePromo = PromoCodeRepository.activeAppliedPromo
  val hasDiscount = activePromo != null && activePromo.discountPercent > 0
  val effectivePrice = if (hasDiscount) activePromo!!.getDiscountedPrice(product.priceKhr) else product.priceKhr

  Card(
    shape = RoundedCornerShape(8.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    border = BorderStroke(1.dp, if (hasDiscount) Color(0xFF10B981) else Color(0xFFCBD5E1)),
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(8.dp))
      .clickable(onClick = onItemClick)
      .testTag("food_item_${product.id}")
  ) {
    Column {
      // Product Image Container with Top-Right Brand Badge and Bottom Dark Blue Title Banner
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(1.0f)
          .background(Color(0xFFF1F5F9))
      ) {
        val pictureRes = ProductImageSlots.getPicture(product)
        if (pictureRes != null) {
          Image(
            painter = painterResource(id = pictureRes),
            contentDescription = product.nameKhmer,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
          )
        } else {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  listOf(Color(0xFFF8FAFC), Color(0xFFE2E8F0))
                )
              ),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = getFoodProductItemEmoji(product),
              fontSize = 42.sp
            )
          }
        }

        // Top-Left Discount Pill if promo active
        if (hasDiscount) {
          Surface(
            shape = RoundedCornerShape(bottomEnd = 8.dp),
            color = Color(0xFFDC2626),
            modifier = Modifier.align(Alignment.TopStart)
          ) {
            Text(
              text = "-${activePromo!!.discountPercent}%",
              fontSize = 9.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }

        // Translucent Dark Blue Title Banner across Bottom of Image
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .align(Alignment.BottomCenter)
            .background(Color(0xFF145686).copy(alpha = 0.94f))
            .padding(horizontal = 6.dp, vertical = 5.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = product.nameKhmer,
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 14.sp
          )
        }
      }

      // Card Bottom: Price and Cart Action
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 7.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          if (hasDiscount) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "${formatKhr(product.priceKhr)} ៛",
                fontSize = 10.sp,
                color = Color(0xFF94A3B8),
                style = TextStyle(textDecoration = TextDecoration.LineThrough),
                maxLines = 1
              )
              Spacer(modifier = Modifier.width(3.dp))
              Surface(
                shape = RoundedCornerShape(3.dp),
                color = Color(0xFFFEE2E2)
              ) {
                Text(
                  text = "-${activePromo!!.discountPercent}%",
                  fontSize = 8.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFFDC2626),
                  modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
                )
              }
            }
            Text(
              text = if (effectivePrice == 0) "ឥតគិតថ្លៃ (0 ៛)" else "${formatKhr(effectivePrice)} ៛",
              fontSize = 12.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color(0xFF15803D),
              maxLines = 1
            )
          } else {
            Text(
              text = "${formatKhr(product.priceKhr)} ៛",
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF0F3B66),
              maxLines = 1
            )
          }
          Text(
            text = "$${"%.2f".format(effectivePrice / 4000f)} • ${product.unit}",
            fontSize = 9.sp,
            color = Color(0xFF64748B),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        if (cartQuantity > 0) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = Color(0xFF1B4D7E),
            modifier = Modifier.padding(start = 2.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 2.dp, vertical = 1.dp)
            ) {
              IconButton(
                onClick = onDecreaseQty,
                modifier = Modifier.size(20.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Remove,
                  contentDescription = "Decrease",
                  tint = Color.White,
                  modifier = Modifier.size(11.dp)
                )
              }
              Text(
                text = "$cartQuantity",
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 2.dp)
              )
              IconButton(
                onClick = onIncreaseQty,
                modifier = Modifier.size(20.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Add,
                  contentDescription = "Increase",
                  tint = Color.White,
                  modifier = Modifier.size(11.dp)
                )
              }
            }
          }
        } else {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = Color(0xFFF1F5F9),
            border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .clickable { onAddToCart() }
              .testTag("add_to_cart_${product.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
            ) {
              Icon(
                imageVector = Icons.Default.AddShoppingCart,
                contentDescription = "Buy",
                tint = Color(0xFF1B4D7E),
                modifier = Modifier.size(12.dp)
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = if (lang.isKhmer) "ទិញ" else "Buy",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B4D7E)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Product Detail Bottom Sheet
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailBottomSheet(
  product: FoodProduct,
  onDismiss: () -> Unit,
  onAddToCart: (Int) -> Unit,
  onBuyNow: (Int) -> Unit
) {
  val lang = LocalAppLanguage.current
  var quantity by remember { mutableIntStateOf(1) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp)
        .padding(bottom = 32.dp)
    ) {
      // Product Picture Slot / Photo Banner
      val customPicture = ProductImageSlots.getPicture(product)
      if (customPicture != null) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(16.dp))
        ) {
          Image(
            painter = painterResource(id = customPicture),
            contentDescription = product.nameKhmer,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
          )
        }
      } else {
        // Empty Picture Slot Header Card (Placeholder with badge & slot guide)
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          color = when (product.category) {
            FoodCategory.BEEF -> Color(0xFFFEF2F2)
            FoodCategory.POULTRY_PORK -> Color(0xFFFFF1F2)
            FoodCategory.VEGETABLE -> Color(0xFFF0FDF4)
            FoodCategory.RICE -> Color(0xFFFEFCE8)
            FoodCategory.SEASONING -> Color(0xFFFFFBEB)
            else -> Color(0xFFF1F5F9)
          },
          border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0))
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              shadowElevation = 2.dp,
              modifier = Modifier.size(60.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Text(
                  text = getFoodProductItemEmoji(product),
                  fontSize = 32.sp
                )
              }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = ArdbGreenContainer
                ) {
                  Text(
                    text = product.category.khmerLabel,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = ArdbGreenDark,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(6.dp))

              Text(
                text = if (lang.isKhmer) "កន្លែងរូបភាពទំនេរ (ទាញដាក់តាមកូដ: ProductImageSlots.kt)" else "Empty Picture Slot (Paste drawable in ProductImageSlots.kt)",
                fontSize = 12.sp,
                color = Color(0xFF64748B)
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Header with Title & Price
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = product.nameKhmer,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
          Text(
            text = product.nameEnglish,
            fontSize = 13.sp,
            color = Color(0xFF64748B)
          )
          Spacer(modifier = Modifier.height(4.dp))
          val activePromo = PromoCodeRepository.activeAppliedPromo
          val hasDiscount = activePromo != null && activePromo.discountPercent > 0
          val effectivePrice = if (hasDiscount) activePromo!!.getDiscountedPrice(product.priceKhr) else product.priceKhr

          if (hasDiscount) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "${formatKhr(product.priceKhr)} ៛",
                fontSize = 14.sp,
                color = Color(0xFF94A3B8),
                style = TextStyle(textDecoration = TextDecoration.LineThrough)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Surface(
                shape = RoundedCornerShape(4.dp),
                color = Color(0xFFDC2626)
              ) {
                Text(
                  text = "-${activePromo!!.discountPercent}%",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.White,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }
            Text(
              text = if (effectivePrice == 0) "ឥតគិតថ្លៃ (0 ៛) / ${product.unit}" else "${formatKhr(effectivePrice)} ៛ / ${product.unit}",
              fontSize = 18.sp,
              fontWeight = FontWeight.Black,
              color = Color(0xFF15803D)
            )
          } else {
            Text(
              text = "${formatKhr(product.priceKhr)} ៛ / ${product.unit}",
              fontSize = 18.sp,
              fontWeight = FontWeight.Black,
              color = ArdbGreenPrimary
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
      HorizontalDivider(color = Color(0xFFF1F5F9))
      Spacer(modifier = Modifier.height(14.dp))

      // Highlights Box
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFF8FAFC),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.Verified,
              contentDescription = "Safe",
              tint = ArdbGreenPrimary,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "ប្រភពកសិដ្ឋាន៖ ${product.farmSourceKhmer}",
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              color = Color(0xFF1E293B)
            )
          }

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = "🌿 ${product.nutritionHighlights}",
            fontSize = 12.sp,
            color = Color(0xFF475569)
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = "ព័ត៌មានលម្អិតមុខទំនិញ៖",
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B)
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = product.descriptionKhmer,
        fontSize = 13.sp,
        color = Color(0xFF475569),
        lineHeight = 20.sp
      )

      Spacer(modifier = Modifier.height(20.dp))

      // Quantity Selector
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "ចំនួនកុម្ម៉ង់៖",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )

        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF1F5F9)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
          ) {
            IconButton(
              onClick = { if (quantity > 1) quantity-- },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(Icons.Default.Remove, contentDescription = "Minus", modifier = Modifier.size(18.dp))
            }

            Text(
              text = "$quantity",
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 12.dp)
            )

            IconButton(
              onClick = { quantity++ },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(Icons.Default.Add, contentDescription = "Plus", modifier = Modifier.size(18.dp))
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Action Buttons
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        OutlinedButton(
          onClick = { onAddToCart(quantity) },
          shape = RoundedCornerShape(12.dp),
          border = androidx.compose.foundation.BorderStroke(1.5.dp, ArdbGreenPrimary),
          modifier = Modifier
            .weight(1f)
            .height(48.dp)
        ) {
          Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = "Add to Cart",
            tint = ArdbGreenPrimary,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "ដាក់កន្ត្រក / Add to Cart",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenPrimary
          )
        }

        val activePromo = PromoCodeRepository.activeAppliedPromo
        val effectivePrice = if (activePromo != null && activePromo.discountPercent > 0) activePromo.getDiscountedPrice(product.priceKhr) else product.priceKhr

        Button(
          onClick = { onBuyNow(quantity) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          modifier = Modifier
            .weight(1f)
            .height(48.dp)
        ) {
          Text(
            text = "ទិញភ្លាមៗ / Buy Now (${formatKhr(effectivePrice * quantity)} ៛)",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

/**
 * Shopping Cart & Checkout Bottom Sheet
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartAndCheckoutBottomSheet(
  cartItems: List<CartItem>,
  onDismiss: () -> Unit,
  onIncreaseQty: (Int) -> Unit,
  onDecreaseQty: (Int) -> Unit,
  onRemoveItem: (Int) -> Unit,
  onOrderPlaced: (OrderReceipt) -> Unit
) {
  val lang = LocalAppLanguage.current
  val loggedInUser = remember { UserSessionManager.getCurrentUser() }
  var customerName by remember { mutableStateOf(loggedInUser?.name ?: "Panha Phirum") }
  var customerPhone by remember { mutableStateOf(loggedInUser?.phone ?: "012 345 678") }
  var deliveryAddress by remember { mutableStateOf(loggedInUser?.address ?: "រាជធានីភ្នំពេញ (ដឹកជញ្ជូនរហ័ស)") }
  var selectedPaymentMethod by remember { mutableStateOf("KHQR") } // "KHQR" or "COD"

  val appliedPromo = PromoCodeRepository.activeAppliedPromo
  var promoInputText by remember { mutableStateOf(appliedPromo?.code ?: "") }
  var promoFeedbackMsg by remember { mutableStateOf<String?>(null) }
  var promoIsError by remember { mutableStateOf(false) }

  // Auto-clear active promo if it was already used by this customer
  val effectiveCustomerPhone = customerPhone.ifBlank { loggedInUser?.phone }
  androidx.compose.runtime.LaunchedEffect(appliedPromo, effectiveCustomerPhone) {
    if (appliedPromo != null && PromoCodeRepository.isCodeUsed(appliedPromo.code, effectiveCustomerPhone)) {
      PromoCodeRepository.activeAppliedPromo = null
      promoInputText = ""
      promoFeedbackMsg = null
    } else if (appliedPromo != null && promoInputText.isEmpty()) {
      promoInputText = appliedPromo.code
    }
  }

  val subtotal = cartItems.sumOf { it.product.priceKhr * it.quantity }
  val deliveryFee = if (subtotal >= 50000 || subtotal == 0) 0 else 4000
  val discount = appliedPromo?.calculateDiscount(subtotal) ?: 0
  val total = (subtotal + deliveryFee - discount).coerceAtLeast(0)

  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp)
        .padding(bottom = 32.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = "Cart",
            tint = ArdbGreenDark
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "កន្ត្រកទំនិញម្ហូបអាហារ",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenDark
          )
        }

        IconButton(onClick = onDismiss) {
          Icon(Icons.Default.Close, contentDescription = "Close")
        }
      }

      HorizontalDivider(color = Color(0xFFF1F5F9))
      Spacer(modifier = Modifier.height(10.dp))

      if (cartItems.isEmpty()) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 30.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = "Empty",
            tint = Color(0xFFCBD5E1),
            modifier = Modifier.size(50.dp)
          )
          Spacer(modifier = Modifier.height(10.dp))
          Text(
            text = "កន្ត្រកទំនិញរបស់អ្នកទទេស្អាត",
            fontSize = 14.sp,
            color = Color(0xFF64748B)
          )
        }
      } else {
        // Items in Cart (Max 3 visible before scrolling)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          cartItems.forEach { item ->
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF8FAFC), RoundedCornerShape(12.dp))
                .padding(10.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              ProductPictureSlot(
                product = item.product,
                size = 42.dp
              )
              Spacer(modifier = Modifier.width(10.dp))

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.product.nameKhmer,
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B),
                  maxLines = 1
                )
                val itemSubtotal = item.product.priceKhr * item.quantity
                val discountedItemSubtotal = if (appliedPromo != null && appliedPromo.discountPercent > 0) {
                  appliedPromo.getDiscountedPrice(itemSubtotal)
                } else itemSubtotal

                if (appliedPromo != null && appliedPromo.discountPercent > 0) {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                      text = "${formatKhr(itemSubtotal)} ៛",
                      fontSize = 10.sp,
                      color = Color(0xFF94A3B8),
                      style = TextStyle(textDecoration = TextDecoration.LineThrough)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = if (discountedItemSubtotal == 0) "0 ៛ (ឥតគិតថ្លៃ)" else "${formatKhr(discountedItemSubtotal)} ៛",
                      fontSize = 11.5.sp,
                      color = Color(0xFF16A34A),
                      fontWeight = FontWeight.Bold
                    )
                  }
                } else {
                  Text(
                    text = "${formatKhr(item.product.priceKhr)} ៛ x ${item.quantity} = ${formatKhr(itemSubtotal)} ៛",
                    fontSize = 11.sp,
                    color = ArdbGreenDark,
                    fontWeight = FontWeight.SemiBold
                  )
                }
              }

              // Stepper
              Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                  onClick = { onDecreaseQty(item.product.id) },
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(Icons.Default.Remove, contentDescription = "Minus", modifier = Modifier.size(14.dp))
                }
                Text(
                  text = "${item.quantity}",
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp)
                )
                IconButton(
                  onClick = { onIncreaseQty(item.product.id) },
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(Icons.Default.Add, contentDescription = "Plus", modifier = Modifier.size(14.dp))
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Delivery & Contact Info Form
        Text(
          text = "ព័ត៌មានដឹកជញ្ជូន និងទូទាត់៖",
          fontSize = 13.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
          value = customerPhone,
          onValueChange = { customerPhone = it },
          label = { Text("លេខទូរស័ព្ទទទួលទំនិញ", fontSize = 11.sp) },
          leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone", modifier = Modifier.size(16.dp)) },
          singleLine = true,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("checkout_phone_input")
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
          value = deliveryAddress,
          onValueChange = { deliveryAddress = it },
          label = { Text("អាសយដ្ឋានដឹកជញ្ជូន", fontSize = 11.sp) },
          leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = "Address", modifier = Modifier.size(16.dp)) },
          singleLine = true,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("checkout_address_input")
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Payment Method Selector
        Text(
          text = "វិធីសាស្ត្រទូទាត់ប្រាក់៖",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF334155)
        )
        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          // ABA KHQR / Bakong / ARDB Pay
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (selectedPaymentMethod == "KHQR") Color(0xFFE8F5E9) else Color(0xFFF1F5F9),
            border = if (selectedPaymentMethod == "KHQR") androidx.compose.foundation.BorderStroke(1.5.dp, ArdbGreenPrimary) else null,
            modifier = Modifier
              .weight(1f)
              .clip(RoundedCornerShape(10.dp))
              .clickable { selectedPaymentMethod = "KHQR" }
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.QrCode2,
                contentDescription = "KHQR",
                tint = Color(0xFF004F71),
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Column {
                Text(
                  text = "ABA' QR / KHQR",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B)
                )
                Text(
                  text = "PANHA PHIRUM",
                  fontSize = 9.sp,
                  color = Color(0xFF00B2A9),
                  fontWeight = FontWeight.Bold
                )
              }
            }
          }

          // Cash on Delivery
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (selectedPaymentMethod == "COD") Color(0xFFE8F5E9) else Color(0xFFF1F5F9),
            border = if (selectedPaymentMethod == "COD") androidx.compose.foundation.BorderStroke(1.5.dp, ArdbGreenPrimary) else null,
            modifier = Modifier
              .weight(1f)
              .clip(RoundedCornerShape(10.dp))
              .clickable { selectedPaymentMethod = "COD" }
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.DeliveryDining,
                contentDescription = "COD",
                tint = ArdbGreenPrimary,
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Column {
                Text(
                  text = "ទូទាត់ពេលដល់ដៃ",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B)
                )
                Text(
                  text = "Cash on Delivery",
                  fontSize = 9.sp,
                  color = Color(0xFF64748B)
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Promo Code Section inside Checkout Sheet
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF0FDF4),
          border = BorderStroke(1.dp, Color(0xFFBBF7D0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Default.LocalOffer,
                  contentDescription = null,
                  tint = ArdbGreenDark,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (lang.isKhmer) "កូដបញ្ចុះតម្លៃ (Promo Code)" else "Promo Code",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = ArdbGreenDark
                )
              }
              if (appliedPromo != null) {
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = Color(0xFFDCFCE7),
                  modifier = Modifier.clickable {
                    PromoCodeRepository.activeAppliedPromo = null
                    promoInputText = ""
                    promoFeedbackMsg = if (lang.isKhmer) "បានលុបកូដបញ្ចុះតម្លៃ" else "Promo code removed"
                  }
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text(
                      text = "${appliedPromo?.code} (-${appliedPromo?.discountPercent}%)",
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color(0xFF15803D)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                      imageVector = Icons.Default.Close,
                      contentDescription = "Remove promo",
                      tint = Color(0xFF15803D),
                      modifier = Modifier.size(14.dp)
                    )
                  }
                }
              }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val applyPromoAction: () -> Unit = {
              val clean = promoInputText.trim().uppercase()
              if (clean.isEmpty()) {
                PromoCodeRepository.activeAppliedPromo = null
                promoFeedbackMsg = if (lang.isKhmer) "បានលុបកូដបញ្ចុះតម្លៃ" else "Promo code removed"
                promoIsError = false
              } else {
                val phoneToCheck = customerPhone.ifBlank { loggedInUser?.phone }
                when (val result = PromoCodeRepository.validatePromoCode(clean, phoneToCheck)) {
                  is PromoValidationResult.Success -> {
                    PromoCodeRepository.activeAppliedPromo = result.promo
                    promoFeedbackMsg = if (lang.isKhmer) "បានអនុវត្តកូដ ${result.promo.code} (${result.promo.titleKhmer})" else "Applied code ${result.promo.code} (${result.promo.titleEnglish})"
                    promoIsError = false
                  }
                  is PromoValidationResult.AlreadyUsed -> {
                    PromoCodeRepository.activeAppliedPromo = null
                    promoFeedbackMsg = if (lang.isKhmer) {
                      "កូដ '${result.code}' ត្រូវបានប្រើប្រាស់រួចហើយ (ប្រើបានតែម្តងប៉ុណ្ណោះ)"
                    } else {
                      "Promo code '${result.code}' has already been used (one-time use only)"
                    }
                    promoIsError = true
                  }
                  is PromoValidationResult.NotFound -> {
                    PromoCodeRepository.activeAppliedPromo = null
                    promoFeedbackMsg = if (lang.isKhmer) "កូដមិនត្រឹមត្រូវ ឬផុតកំណត់" else "Invalid or expired promo code"
                    promoIsError = true
                  }
                }
              }
            }

            // Robust Promo Code Input Bar (Unclipped, properly centered BasicTextField)
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                border = BorderStroke(
                  1.dp,
                  if (appliedPromo != null) Color(0xFF16A34A)
                  else if (promoInputText.isNotEmpty()) ArdbGreenPrimary
                  else Color(0xFFCBD5E1)
                ),
                modifier = Modifier
                  .weight(1f)
                  .height(48.dp)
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
                    tint = if (appliedPromo != null) Color(0xFF16A34A) else ArdbGreenPrimary,
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                  ) {
                    if (promoInputText.isEmpty()) {
                      Text(
                        text = if (lang.isKhmer) "បញ្ចូលកូដបញ្ចុះតម្លៃ" else "Enter promo code",
                        fontSize = 12.sp,
                        color = Color(0xFF94A3B8),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                      )
                    }
                    BasicTextField(
                      value = promoInputText,
                      onValueChange = {
                        promoInputText = it.uppercase()
                        promoFeedbackMsg = null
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
                        onDone = {
                          applyPromoAction()
                        }
                      ),
                      cursorBrush = SolidColor(ArdbGreenPrimary),
                      modifier = Modifier
                        .fillMaxWidth()
                        .testTag("checkout_promo_input")
                    )
                  }
                  if (promoInputText.isNotEmpty()) {
                    IconButton(
                      onClick = {
                        promoInputText = ""
                        PromoCodeRepository.activeAppliedPromo = null
                        promoFeedbackMsg = null
                      },
                      modifier = Modifier.size(24.dp)
                    ) {
                      Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear promo",
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(16.dp)
                      )
                    }
                  }
                }
              }

              Button(
                onClick = {
                  applyPromoAction()
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                  containerColor = if (appliedPromo != null && appliedPromo?.code == promoInputText.trim().uppercase()) Color(0xFF15803D) else ArdbGreenPrimary
                ),
                modifier = Modifier
                  .height(48.dp)
                  .testTag("checkout_apply_promo_btn")
              ) {
                Text(
                  text = if (appliedPromo != null && appliedPromo?.code == promoInputText.trim().uppercase()) {
                    if (lang.isKhmer) "បានប្រើ ✓" else "Applied ✓"
                  } else {
                    if (lang.isKhmer) "ប្រើកូដ" else "Apply"
                  },
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }

            // Status message
            if (promoFeedbackMsg != null) {
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = promoFeedbackMsg!!,
                fontSize = 10.5.sp,
                color = if (promoIsError) Color(0xFFDC2626) else Color(0xFF16A34A),
                fontWeight = FontWeight.Medium
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Price Summary
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF8FAFC),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "តម្លៃទំនិញសរុប", fontSize = 12.sp, color = Color(0xFF64748B))
              Text(text = "${formatKhr(subtotal)} ៛", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "ថ្លៃដឹកជញ្ជូនរហ័ស", fontSize = 12.sp, color = Color(0xFF64748B))
              Text(
                text = if (deliveryFee == 0) "ឥតគិតថ្លៃ (Free)" else "${formatKhr(deliveryFee)} ៛",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (deliveryFee == 0) Color(0xFF2E7D32) else Color(0xFF1E293B)
              )
            }
            if (discount > 0) {
              Spacer(modifier = Modifier.height(4.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(
                  text = "បញ្ចុះតម្លៃ (${appliedPromo?.code ?: "PROMO"})",
                  fontSize = 12.sp,
                  color = Color(0xFF16A34A),
                  fontWeight = FontWeight.Bold
                )
                Text(
                  text = "-${formatKhr(discount)} ៛",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF16A34A)
                )
              }
            }
            Spacer(modifier = Modifier.height(6.dp))
            HorizontalDivider(color = Color(0xFFE2E8F0))
            Spacer(modifier = Modifier.height(6.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(text = "ទឹកប្រាក់ត្រូវទូទាត់សរុប", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
              Text(
                text = "${formatKhr(total)} ៛",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = ArdbGreenPrimary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Place Order Button
        Button(
          onClick = {
            val receipt = OrderReceipt(
              orderId = "ARDB-${System.currentTimeMillis().toString().takeLast(6)}",
              items = cartItems.toList(),
              totalAmountKhr = total,
              deliveryAddress = deliveryAddress,
              customerPhone = customerPhone,
              customerName = customerName,
              paymentMethod = if (selectedPaymentMethod == "KHQR") "ABA' QR (PANHA PHIRUM - 013 520 833)" else "ទូទាត់ពេលទទួលទំនិញ (COD)",
              orderDate = "០២ កញ្ញា ២០២៦",
              discountKhr = discount,
              promoCodeApplied = appliedPromo?.code
            )
            onOrderPlaced(receipt)
          },
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .testTag("confirm_order_button")
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Confirm",
            tint = Color.White
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "បញ្ជាក់ការបញ្ជាទិញ (${formatKhr(total)} ៛)",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

/**
 * Order Success Dialog
 */
@Composable
fun OrderSuccessDialog(
  receipt: OrderReceipt,
  onDismiss: () -> Unit,
  onTrackLiveOrder: (OrderReceipt) -> Unit = {},
  onShowAbaQrAgain: () -> Unit = {}
) {
  val context = LocalContext.current
  val clipboardManager = LocalClipboardManager.current
  val lang = LocalAppLanguage.current

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Surface(
          shape = CircleShape,
          color = Color(0xFFE8F5E9),
          modifier = Modifier.size(56.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Default.CheckCircle,
              contentDescription = "Success",
              tint = ArdbGreenPrimary,
              modifier = Modifier.size(36.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = if (lang.isKhmer) "ការបញ្ជាទិញបានជោគជ័យ!" else "Order Placed Successfully!",
          fontSize = 17.sp,
          fontWeight = FontWeight.Bold,
          color = ArdbGreenDark,
          textAlign = TextAlign.Center
        )

        Text(
          text = if (lang.isKhmer) "កសិផលសុវត្ថិភាពរបស់អ្នកត្រូវបានកត់ត្រា និងត្រៀមរៀបចំដឹកជញ្ជូន" else "Your safe farm products are recorded and being prepared for delivery",
          fontSize = 11.5.sp,
          color = Color(0xFF64748B),
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Order Summary Box
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF8FAFC),
          border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = if (lang.isKhmer) "លេខកូដបញ្ជាទិញ៖" else "Order ID:", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.orderId, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = ArdbGreenPrimary)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = if (lang.isKhmer) "អតិថិជន៖" else "Customer:", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = "${receipt.customerName} (${receipt.customerPhone})", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = if (lang.isKhmer) "ទីតាំងដឹកជញ្ជូន៖" else "Address:", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.deliveryAddress, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B), maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = if (lang.isKhmer) "វិធីសាស្ត្រទូទាត់៖" else "Payment:", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.paymentMethod, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B))
            }
            if (receipt.discountKhr > 0) {
              Spacer(modifier = Modifier.height(4.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(text = "បញ្ចុះតម្លៃ (${receipt.promoCodeApplied ?: "PROMO"}):", fontSize = 11.sp, color = Color(0xFF16A34A), fontWeight = FontWeight.Bold)
                Text(text = "-${formatKhr(receipt.discountKhr)} ៛", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF16A34A))
              }
            }
            Spacer(modifier = Modifier.height(6.dp))
            HorizontalDivider(color = Color(0xFFE2E8F0))
            Spacer(modifier = Modifier.height(6.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = if (lang.isKhmer) "សរុបទឹកប្រាក់៖" else "Total Amount:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
              Text(text = "${formatKhr(receipt.totalAmountKhr)} ៛", fontSize = 15.sp, fontWeight = FontWeight.Black, color = ArdbGreenPrimary)
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Prominent Grab Live Delivery Tracker Button
        Button(
          onClick = {
            onTrackLiveOrder(receipt)
            onDismiss()
          },
          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00B14F)),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag("track_live_grab_order_btn")
        ) {
          Icon(Icons.Default.Motorcycle, contentDescription = "Grab Track", tint = Color.White, modifier = Modifier.size(20.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (lang.isKhmer) "🛵 តាមដានការដឹកជញ្ជូនផ្ទាល់ (Live Grab Tracking)" else "🛵 Live Grab Order Tracking",
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = if (lang.isKhmer) "សកម្មភាពទិញទំនិញជាក់ស្តែង (Real-time actions)៖" else "Real-time Customer Actions:",
          fontSize = 11.5.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF334155),
          modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 1. Send Order directly to merchant via Telegram
        Button(
          onClick = {
            OrderHistoryManager.sendOrderViaTelegram(context, receipt)
          },
          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0088CC)),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .testTag("send_order_telegram_btn")
        ) {
          Icon(Icons.Default.Send, contentDescription = "Telegram", tint = Color.White, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (lang.isKhmer) "ផ្ញើការបញ្ជាទិញទៅ Telegram ហាង" else "Send Order via Telegram",
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 2. Call Store Merchant for direct confirmation
        OutlinedButton(
          onClick = {
            OrderHistoryManager.callStoreMerchant(context)
          },
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(42.dp)
            .testTag("call_store_merchant_btn")
        ) {
          Icon(Icons.Default.Phone, contentDescription = "Call", tint = ArdbGreenPrimary, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (lang.isKhmer) "ទូរស័ព្ទទៅហាង (${OrderHistoryManager.STORE_PHONE_DISPLAY})" else "Call Merchant (${OrderHistoryManager.STORE_PHONE_DISPLAY})",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenDark
          )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 3. Copy / Share receipt
        OutlinedButton(
          onClick = {
            val text = OrderHistoryManager.buildOrderSummaryMessage(receipt)
            clipboardManager.setText(AnnotatedString(text))
            Toast.makeText(context, if (lang.isKhmer) "បានចម្លងវិក្កយបត្របញ្ជាទិញរួចរាល់" else "Receipt copied to clipboard", Toast.LENGTH_SHORT).show()
          },
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
        ) {
          Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = Color(0xFF64748B), modifier = Modifier.size(15.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (lang.isKhmer) "ចម្លងព័ត៌មានវិក្កយបត្រ" else "Copy Order Receipt",
            fontSize = 11.5.sp,
            color = Color(0xFF475569)
          )
        }

        // 4. Show ABA QR again button if customer used ABA QR
        if (receipt.paymentMethod.contains("ABA") || receipt.paymentMethod.contains("KHQR")) {
          Spacer(modifier = Modifier.height(8.dp))
          OutlinedButton(
            onClick = onShowAbaQrAgain,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .fillMaxWidth()
              .height(40.dp)
          ) {
            Icon(Icons.Default.QrCode2, contentDescription = null, tint = Color(0xFF004F71), modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("មើល ABA' QR បញ្ជាក់ការបង់ប្រាក់", fontSize = 11.5.sp, color = Color(0xFF004F71), fontWeight = FontWeight.Bold)
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .testTag("dismiss_order_success")
        ) {
          Text(
            text = if (lang.isKhmer) "បន្តទិញម្ហូបអាហារផ្សេងទៀត" else "Continue Shopping",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

/**
 * Order History Dialog displaying customer's previous purchases with one-tap actions
 */
@Composable
fun OrderHistoryDialog(
  onDismiss: () -> Unit,
  onTrackLiveOrder: (OrderReceipt) -> Unit = {}
) {
  val context = LocalContext.current
  val lang = LocalAppLanguage.current
  val orders = remember { OrderHistoryManager.getOrders() }

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(max = 560.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.History,
              contentDescription = null,
              tint = ArdbGreenPrimary,
              modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (lang.isKhmer) "ប្រវត្តិការបញ្ជាទិញ (${orders.size})" else "Order History (${orders.size})",
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark
            )
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF64748B))
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (orders.isEmpty()) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Icon(
                imageVector = Icons.Default.ShoppingBag,
                contentDescription = null,
                tint = Color(0xFFCBD5E1),
                modifier = Modifier.size(48.dp)
              )
              Spacer(modifier = Modifier.height(10.dp))
              Text(
                text = if (lang.isKhmer) "មិនទាន់មានប្រវត្តិការបញ្ជាទិញនៅឡើយទេ" else "No order history yet",
                fontSize = 13.sp,
                color = Color(0xFF64748B)
              )
            }
          }
        } else {
          LazyColumn(
            modifier = Modifier.weight(1f, fill = false),
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            items(orders) { receipt ->
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text(
                      text = receipt.orderId,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = ArdbGreenDark
                    )
                    Surface(
                      shape = RoundedCornerShape(6.dp),
                      color = Color(0xFFDCFCE7)
                    ) {
                      Text(
                        text = "កំពុងរៀបចំ និងដឹកជញ្ជូន",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF15803D),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                      )
                    }
                  }

                  Spacer(modifier = Modifier.height(6.dp))

                  Text(
                    text = receipt.items.joinToString(", ") { "${it.product.nameKhmer} x${it.quantity}" },
                    fontSize = 11.5.sp,
                    color = Color(0xFF334155),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                  )

                  Spacer(modifier = Modifier.height(6.dp))

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text(
                      text = "សរុប៖ ${formatKhr(receipt.totalAmountKhr)} ៛",
                      fontSize = 12.5.sp,
                      fontWeight = FontWeight.Bold,
                      color = ArdbGreenPrimary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Button(
                        onClick = {
                          onTrackLiveOrder(receipt)
                          onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00B14F)),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(30.dp),
                        shape = RoundedCornerShape(6.dp)
                      ) {
                        Icon(Icons.Default.DeliveryDining, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("តាមដាន (Track)", fontSize = 10.5.sp, color = Color.White, fontWeight = FontWeight.Bold)
                      }

                      OutlinedButton(
                        onClick = {
                          OrderHistoryManager.sendOrderViaTelegram(context, receipt)
                        },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(30.dp),
                        shape = RoundedCornerShape(6.dp)
                      ) {
                        Icon(Icons.Default.Send, contentDescription = null, tint = Color(0xFF0088CC), modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Telegram", fontSize = 10.5.sp, color = Color(0xFF0088CC), fontWeight = FontWeight.Bold)
                      }
                      OutlinedButton(
                        onClick = {
                          OrderHistoryManager.callStoreMerchant(context)
                        },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(30.dp),
                        shape = RoundedCornerShape(6.dp)
                      ) {
                        Icon(Icons.Default.Phone, contentDescription = null, tint = ArdbGreenPrimary, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ទូរស័ព្ទ", fontSize = 10.5.sp, color = ArdbGreenDark, fontWeight = FontWeight.Bold)
                      }
                    }
                  }
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.fillMaxWidth().height(42.dp)
        ) {
          Text(text = if (lang.isKhmer) "បិទ" else "Close", fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

private fun formatKhr(amount: Int): String {
  return NumberFormat.getNumberInstance(Locale.US).format(amount)
}

/**
 * Dialog displaying formatted product data in JSON and CSV formats with copy-to-clipboard support.
 */
@Composable
fun ProductDataExportDialog(
  products: List<FoodProduct>,
  onDismiss: () -> Unit
) {
  var exportFormat by remember { mutableStateOf("JSON") }
  val clipboardManager = LocalClipboardManager.current
  var isCopied by remember { mutableStateOf(false) }

  val formattedJson = remember(products) {
    buildString {
      append("[\n")
      products.forEachIndexed { index, item ->
        append("  {\n")
        append("    \"id\": ${index + 1},\n")
        append("    \"category\": \"${item.category.khmerLabel}\",\n")
        append("    \"product_name_kh\": \"${item.nameKhmer}\",\n")
        append("    \"product_name_en\": \"${item.nameEnglish}\",\n")
        append("    \"price_khr\": ${item.priceKhr},\n")
        append("    \"unit\": \"${item.unit}\"\n")
        append("  }")
        if (index < products.size - 1) append(",")
        append("\n")
      }
      append("]")
    }
  }

  val formattedCsv = remember(products) {
    buildString {
      append("id,category,product_name_kh,product_name_en,price_khr,unit\n")
      products.forEachIndexed { index, item ->
        val safeKh = item.nameKhmer.replace("\"", "\"\"")
        val safeEn = item.nameEnglish.replace("\"", "\"\"")
        append("${index + 1},\"${item.category.khmerLabel}\",\"$safeKh\",\"$safeEn\",${item.priceKhr},\"${item.unit}\"\n")
      }
    }
  }

  val activeContent = if (exportFormat == "JSON") formattedJson else formattedCsv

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
          .padding(20.dp)
      ) {
        // Header Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              shape = CircleShape,
              color = ArdbGreenContainer,
              modifier = Modifier.size(36.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.DataObject,
                  contentDescription = "Data Export",
                  tint = ArdbGreenDark,
                  modifier = Modifier.size(20.dp)
                )
              }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "ទិន្នន័យផលិតផលសម្រាំង",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark
              )
              Text(
                text = "${products.size} មុខទំនិញ (JSON & CSV Schema)",
                fontSize = 11.sp,
                color = Color(0xFF64748B)
              )
            }
          }

          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(32.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Close",
              tint = Color(0xFF94A3B8)
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Format Switcher Tabs
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFF1F5F9))
            .padding(3.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          listOf("JSON", "CSV").forEach { fmt ->
            val isSelected = exportFormat == fmt
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = if (isSelected) Color.White else Color.Transparent,
              shadowElevation = if (isSelected) 2.dp else 0.dp,
              modifier = Modifier
                .weight(1f)
                .clickable {
                  exportFormat = fmt
                  isCopied = false
                }
            ) {
              Text(
                text = fmt,
                fontSize = 13.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) ArdbGreenDark else Color(0xFF64748B),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 8.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Scrollable Preview Box
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFF0F172A),
          modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
        ) {
          LazyColumn(
            modifier = Modifier
              .fillMaxSize()
              .padding(12.dp)
          ) {
            item {
              Text(
                text = activeContent,
                fontSize = 10.sp,
                color = Color(0xFFE2E8F0),
                lineHeight = 15.sp
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Bottom Actions Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          OutlinedButton(
            onClick = onDismiss,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
          ) {
            Text("បិទ", fontSize = 13.sp, color = Color(0xFF64748B))
          }

          Button(
            onClick = {
              clipboardManager.setText(AnnotatedString(activeContent))
              isCopied = true
            },
            colors = ButtonDefaults.buttonColors(
              containerColor = if (isCopied) Color(0xFF2E7D32) else ArdbGreenPrimary
            ),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .weight(1.3f)
              .height(44.dp)
              .testTag("copy_exported_data_button")
          ) {
            Icon(
              imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
              contentDescription = "Copy",
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isCopied) "បានចម្លងជោគជ័យ!" else "ចម្លង $exportFormat",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
        }
      }
    }
  }
}
