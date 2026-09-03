package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.ArdbData
import com.example.model.CartItem
import com.example.model.FoodCategory
import com.example.model.FoodProduct
import com.example.model.OrderReceipt
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import java.text.NumberFormat
import java.util.Locale

/**
 * Returns the high quality photo drawable resource for a food category.
 */
fun getFoodProductImageRes(category: FoodCategory): Int {
  return when (category) {
    FoodCategory.BEEF -> R.drawable.img_category_beef_1788351381697
    FoodCategory.POULTRY_PORK -> R.drawable.img_category_poultry_1788351400714
    FoodCategory.VEGETABLE -> R.drawable.img_category_vegetables_1788351416274
    FoodCategory.RICE -> R.drawable.img_category_rice_1788351435920
    FoodCategory.SEASONING -> R.drawable.img_category_seasoning_1788351454484
    FoodCategory.ALL -> R.drawable.img_category_vegetables_1788351416274
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodMarketScreen(
  onBackClick: () -> Unit,
  onNavigateToPriceTable: () -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedCategory by remember { mutableStateOf(FoodCategory.ALL) }
  var searchQuery by remember { mutableStateOf("") }
  var onlyCamGap by remember { mutableStateOf(false) }

  // Cart State
  val cartItems = remember { mutableStateListOf<CartItem>() }
  var selectedProductForDetail by remember { mutableStateOf<FoodProduct?>(null) }
  var showCartSheet by remember { mutableStateOf(false) }
  var confirmedOrderReceipt by remember { mutableStateOf<OrderReceipt?>(null) }

  val totalCartCount by remember { derivedStateOf { cartItems.sumOf { it.quantity } } }
  val totalCartAmount by remember { derivedStateOf { cartItems.sumOf { it.product.priceKhr * it.quantity } } }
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

  val filteredProducts by remember(selectedCategory, searchQuery, onlyCamGap) {
    derivedStateOf {
      val query = searchQuery.trim()
      ArdbData.foodProducts.filter { product ->
        val matchesCategory = selectedCategory == FoodCategory.ALL || product.category == selectedCategory
        val matchesSearch = query.isBlank() ||
          product.nameKhmer.contains(query, ignoreCase = true) ||
          product.nameEnglish.contains(query, ignoreCase = true) ||
          product.farmSourceKhmer.contains(query, ignoreCase = true)
        val matchesCamGap = !onlyCamGap || product.isCamGapOrOrganic
        matchesCategory && matchesSearch && matchesCamGap
      }
    }
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = "ទិញម្ហូបអាហារ និងកសិផល",
              fontSize = 17.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark,
              maxLines = 1
            )
            Text(
              text = "ផ្សារកសិផលសុវត្ថិភាពផ្ទាល់ពីកសិករ",
              fontSize = 11.sp,
              color = Color(0xFF64748B)
            )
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
                text = "$totalCartCount មុខទំនិញ",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
              )
              Text(
                text = "${formatKhr(totalCartAmount)} ៛",
                fontSize = 11.sp
              )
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
          OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
              Text(
                text = "ស្វែងរកម្ហូបអាហារ បន្លែ សាច់ ត្រី អង្ករ...",
                fontSize = 13.sp,
                color = Color(0xFF94A3B8)
              )
            },
            leadingIcon = {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = ArdbGreenPrimary
              )
            },
            trailingIcon = {
              if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { searchQuery = "" }) {
                  Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Clear search",
                    tint = Color.Gray
                  )
                }
              }
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = ArdbGreenPrimary,
              unfocusedBorderColor = Color(0xFFE2E8F0),
              focusedContainerColor = Color(0xFFF8FAFC),
              unfocusedContainerColor = Color(0xFFF8FAFC)
            ),
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .testTag("food_search_input")
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Categories Horizontal Row
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
          ) {
            items(FoodCategory.values()) { cat ->
              val isSelected = cat == selectedCategory
              Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) ArdbGreenPrimary else Color(0xFFF1F5F9),
                modifier = Modifier
                  .clip(RoundedCornerShape(20.dp))
                  .clickable { selectedCategory = cat }
                  .testTag("category_chip_${cat.name}")
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(text = cat.iconEmoji, fontSize = 13.sp)
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = cat.khmerLabel,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else Color(0xFF334155)
                  )
                }
              }
            }
          }
        }
      }

      // Main Food Catalog List
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        // Safe Farm Promotion Banner
        item {
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(16.dp)),
            color = Color(0xFFEDF7ED),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFC8E6C9))
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Surface(
                  shape = CircleShape,
                  color = ArdbGreenPrimary,
                  modifier = Modifier.size(44.dp)
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.Default.Storefront,
                      contentDescription = "Safe Khmer Vegetables",
                      tint = Color.White,
                      modifier = Modifier.size(24.dp)
                    )
                  }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                      text = "ហាង បន្លែខ្មែរសុវត្ថិភាព",
                      fontSize = 14.sp,
                      fontWeight = FontWeight.Bold,
                      color = ArdbGreenDark
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                      shape = RoundedCornerShape(4.dp),
                      color = ArdbGreenPrimary
                    ) {
                      Text(
                        text = "CamGAP",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                      )
                    }
                  }
                  Text(
                    text = "បន្លែ ត្រី សាច់ និងគ្រឿងទេសធម្មជាតិ មានគុណភាព និងសុវត្ថិភាពខ្ពស់",
                    fontSize = 11.sp,
                    color = Color(0xFF2E7D32)
                  )
                }

                OutlinedButton(
                  onClick = onNavigateToPriceTable,
                  shape = RoundedCornerShape(8.dp),
                  border = androidx.compose.foundation.BorderStroke(1.dp, ArdbGreenPrimary),
                  contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                  modifier = Modifier.height(32.dp)
                ) {
                  Text(
                    text = "តារាងតម្លៃ",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = ArdbGreenPrimary
                  )
                }
              }

              Spacer(modifier = Modifier.height(8.dp))
              Divider(color = Color(0xFFD7ECD9))
              Spacer(modifier = Modifier.height(8.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Phone",
                    tint = ArdbGreenDark,
                    modifier = Modifier.size(13.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = "098 732 232 / 092 300 005",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ArdbGreenDark
                  )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Color(0xFF558B2F),
                    modifier = Modifier.size(13.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(
                    text = "ផ្លូវ 168 សង្កាត់បឹងព្រលិត",
                    fontSize = 11.sp,
                    color = Color(0xFF33691E)
                  )
                }
              }
            }
          }
        }

        // Header Results Count & Filter Chips
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "មុខទំនិញម្ហូបអាហារ (${filteredProducts.size})",
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
              FilterChip(
                selected = onlyCamGap,
                onClick = { onlyCamGap = !onlyCamGap },
                label = { Text("🌿 ស្តង់ដារ CamGAP", fontSize = 11.sp) },
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = Color(0xFFDCFCE7),
                  selectedLabelColor = ArdbGreenDark
                )
              )
            }
          }
        }

        // List of Food Items
        if (filteredProducts.isEmpty()) {
          item {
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
                text = "មិនមានមុខម្ហូបអាហារដែលត្រូវនឹងការស្វែងរកទេ",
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

        item {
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
        confirmedOrderReceipt = receipt
        cartItems.clear()
        showCartSheet = false
      }
    )
  }

  // Order Success Confirmation Dialog
  confirmedOrderReceipt?.let { receipt ->
    OrderSuccessDialog(
      receipt = receipt,
      onDismiss = { confirmedOrderReceipt = null }
    )
  }
}

/**
 * Single Food Product Item Card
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
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = modifier
      .fillMaxWidth()
      .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(16.dp))
      .clickable(onClick = onItemClick)
      .testTag("food_item_${product.id}")
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
      ) {
        // Food Category Visual Photo with Emoji Badge
        Box(modifier = Modifier.size(76.dp)) {
          Image(
            painter = painterResource(id = getFoodProductImageRes(product.category)),
            contentDescription = product.nameKhmer,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .fillMaxSize()
              .clip(RoundedCornerShape(14.dp))
              .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp))
          )

          Surface(
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.92f),
            shadowElevation = 2.dp,
            modifier = Modifier
              .size(26.dp)
              .align(Alignment.BottomEnd)
              .padding(1.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = product.category.iconEmoji,
                fontSize = 13.sp
              )
            }
          }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Product Details
        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            // CamGAP tag
            if (product.isCamGapOrOrganic) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFE8F5E9)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.Verified,
                    contentDescription = "Certified",
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.size(12.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(
                    text = "CamGAP / សរីរាង្គ",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                  )
                }
              }
            }

            // Rating
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Rating",
                tint = Color(0xFFFFB300),
                modifier = Modifier.size(13.dp)
              )
              Spacer(modifier = Modifier.width(2.dp))
              Text(
                text = "${product.rating}",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF475569)
              )
            }
          }

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = product.nameKhmer,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )

          Text(
            text = product.nameEnglish,
            fontSize = 11.sp,
            color = Color(0xFF64748B),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )

          Spacer(modifier = Modifier.height(4.dp))

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.LocationOn,
              contentDescription = "Farm Origin",
              tint = Color(0xFF94A3B8),
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
              text = product.farmSourceKhmer,
              fontSize = 11.sp,
              color = Color(0xFF64748B),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      Divider(color = Color(0xFFF1F5F9))
      Spacer(modifier = Modifier.height(10.dp))

      // Price & Action Button Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "${formatKhr(product.priceKhr)} ៛",
              fontSize = 18.sp,
              fontWeight = FontWeight.Black,
              color = ArdbGreenPrimary
            )
            Text(
              text = " / ${product.unit}",
              fontSize = 11.sp,
              color = Color(0xFF64748B),
              modifier = Modifier.padding(start = 3.dp, bottom = 2.dp)
            )
          }

          // Market Reference Comparison
          product.officialMarketRefPriceKhr?.let { refPrice ->
            if (refPrice > product.priceKhr) {
              Text(
                text = "តម្លៃទីផ្សារ: ${formatKhr(refPrice)} ៛ (ចំណេញ ${formatKhr(refPrice - product.priceKhr)} ៛)",
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2E7D32)
              )
            }
          }
        }

        // Cart Actions
        if (cartQuantity > 0) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFE8F5E9),
            border = androidx.compose.foundation.BorderStroke(1.dp, ArdbGreenPrimary)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            ) {
              IconButton(
                onClick = onDecreaseQty,
                modifier = Modifier.size(28.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Remove,
                  contentDescription = "Decrease",
                  tint = ArdbGreenDark,
                  modifier = Modifier.size(16.dp)
                )
              }

              Text(
                text = "$cartQuantity",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark,
                modifier = Modifier.padding(horizontal = 8.dp)
              )

              IconButton(
                onClick = onIncreaseQty,
                modifier = Modifier.size(28.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Add,
                  contentDescription = "Increase",
                  tint = ArdbGreenDark,
                  modifier = Modifier.size(16.dp)
                )
              }
            }
          }
        } else {
          Button(
            onClick = onAddToCart,
            colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
            modifier = Modifier
              .height(36.dp)
              .testTag("add_to_cart_${product.id}")
          ) {
            Icon(
              imageVector = Icons.Default.Add,
              contentDescription = "Add",
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "ទិញ",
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
      // Product Photo Banner
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(170.dp)
          .clip(RoundedCornerShape(16.dp))
      ) {
        Image(
          painter = painterResource(id = getFoodProductImageRes(product.category)),
          contentDescription = product.nameKhmer,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize()
        )

        // Gradient overlay
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f)),
                startY = 100f
              )
            )
        )

        // CamGAP / Organic Tag Badge on photo
        if (product.isCamGapOrOrganic) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = ArdbGreenPrimary,
            modifier = Modifier
              .align(Alignment.TopStart)
              .padding(12.dp)
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "CamGAP ស្តង់ដារសុវត្ថិភាព",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }
        }

        // Category Emoji & Label pill
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = Color.White.copy(alpha = 0.95f),
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(12.dp)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(text = product.category.iconEmoji, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = product.category.khmerLabel,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark
            )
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
          Text(
            text = "${formatKhr(product.priceKhr)} ៛ / ${product.unit}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Black,
            color = ArdbGreenPrimary
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
      Divider(color = Color(0xFFF1F5F9))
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
            text = "ដាក់កន្ត្រក",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenPrimary
          )
        }

        Button(
          onClick = { onBuyNow(quantity) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          modifier = Modifier
            .weight(1f)
            .height(48.dp)
        ) {
          Text(
            text = "ទិញភ្លាមៗ (${formatKhr(product.priceKhr * quantity)} ៛)",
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
  var customerName by remember { mutableStateOf("អតិថិជន ARDB") }
  var customerPhone by remember { mutableStateOf("012 345 678") }
  var deliveryAddress by remember { mutableStateOf("រាជធានីភ្នំពេញ (ដឹកជញ្ជូនរហ័ស)") }
  var selectedPaymentMethod by remember { mutableStateOf("KHQR") } // "KHQR" or "COD"

  val subtotal = cartItems.sumOf { it.product.priceKhr * it.quantity }
  val deliveryFee = if (subtotal >= 50000 || subtotal == 0) 0 else 4000
  val total = subtotal + deliveryFee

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

      Divider(color = Color(0xFFF1F5F9))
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
              Image(
                painter = painterResource(id = getFoodProductImageRes(item.product.category)),
                contentDescription = item.product.nameKhmer,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                  .size(46.dp)
                  .clip(RoundedCornerShape(8.dp))
                  .border(0.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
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
                Text(
                  text = "${formatKhr(item.product.priceKhr)} ៛ x ${item.quantity} = ${formatKhr(item.product.priceKhr * item.quantity)} ៛",
                  fontSize = 11.sp,
                  color = ArdbGreenDark,
                  fontWeight = FontWeight.SemiBold
                )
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
            .height(52.dp)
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
            .height(52.dp)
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
          // KHQR / Bakong / ARDB Pay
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
                tint = ArdbGreenPrimary,
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Column {
                Text(
                  text = "KHQR / Bakong",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B)
                )
                Text(
                  text = "ARDB Mobile Pay",
                  fontSize = 9.sp,
                  color = Color(0xFF64748B)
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
            Spacer(modifier = Modifier.height(6.dp))
            Divider(color = Color(0xFFE2E8F0))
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
              paymentMethod = if (selectedPaymentMethod == "KHQR") "KHQR (Bakong / ARDB Pay)" else "ទូទាត់ពេលទទួលទំនិញ (COD)",
              orderDate = "០២ កញ្ញា ២០២៦"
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
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Surface(
          shape = CircleShape,
          color = Color(0xFFE8F5E9),
          modifier = Modifier.size(64.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Default.CheckCircle,
              contentDescription = "Success",
              tint = ArdbGreenPrimary,
              modifier = Modifier.size(40.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = "ការបញ្ជាទិញបានជោគជ័យ!",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = ArdbGreenDark,
          textAlign = TextAlign.Center
        )

        Text(
          text = "កសិផលសុវត្ថិភាពរបស់អ្នកកំពុងត្រូវបានវេចខ្ចប់ និងរៀបចំដឹកជញ្ជូន",
          fontSize = 12.sp,
          color = Color(0xFF64748B),
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Order Summary Box
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF8FAFC),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "លេខកូដបញ្ជាទិញ៖", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.orderId, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ArdbGreenPrimary)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "រយៈពេលដឹកជញ្ជូន៖", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.estimatedDelivery, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "វិធីសាស្ត្រទូទាត់៖", fontSize = 11.sp, color = Color(0xFF64748B))
              Text(text = receipt.paymentMethod, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B))
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "សរុបទឹកប្រាក់៖", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
              Text(text = "${formatKhr(receipt.totalAmountKhr)} ៛", fontSize = 14.sp, fontWeight = FontWeight.Black, color = ArdbGreenPrimary)
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .testTag("dismiss_order_success")
        ) {
          Text(
            text = "បន្តទិញម្ហូបអាហារផ្សេងទៀត",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

private fun formatKhr(amount: Int): String {
  return NumberFormat.getNumberInstance(Locale.US).format(amount)
}
