package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ArdbData
import com.example.model.AppLanguage
import com.example.model.CommodityItem
import com.example.model.LocalAppLanguage
import com.example.model.PriceCategory
import com.example.ui.components.ArdbBankEmblem
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.PriceDownGreen
import com.example.ui.theme.PriceNeutralGray
import com.example.ui.theme.PriceUpRed
import com.example.ui.theme.TableHeaderAmber
import com.example.ui.theme.TableHeaderGreen
import com.example.ui.theme.TableRowAlt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceTableScreen(
  screenTitle: String = "តម្លៃគ្រឿងឧបភោគបរិភោគប្រចាំថ្ងៃ",
  screenTitleEnglish: String? = null,
  initialCategory: PriceCategory = PriceCategory.ALL,
  onBackClick: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val context = LocalContext.current
  var selectedYear by remember { mutableStateOf("ទាំងអស់") }
  var selectedMonth by remember { mutableStateOf("ទាំងអស់") }
  var selectedCategory by remember { mutableStateOf(initialCategory) }
  var searchQuery by remember { mutableStateOf("") }
  var isSearchVisible by remember { mutableStateOf(false) }

  var yearMenuExpanded by remember { mutableStateOf(false) }
  var monthMenuExpanded by remember { mutableStateOf(false) }

  var selectedItemForDetail by remember { mutableStateOf<CommodityItem?>(null) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  val horizontalTableScroll = rememberScrollState()

  // Filter items
  val filteredItems = remember(selectedCategory, searchQuery) {
    ArdbData.dailyCommodityPrices.filter { item ->
      val categoryMatch = selectedCategory == PriceCategory.ALL || item.category == selectedCategory
      val searchMatch = searchQuery.isBlank() ||
        item.nameKhmer.contains(searchQuery, ignoreCase = true) ||
        item.nameEnglish.contains(searchQuery, ignoreCase = true)
      categoryMatch && searchMatch
    }
  }

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = screenTitle,
        titleEnglish = screenTitleEnglish ?: "Daily Commodity Prices",
        onBackClick = onBackClick,
        onLanguageToggle = onLanguageToggle,
        actions = {
          IconButton(
            onClick = { isSearchVisible = !isSearchVisible },
            modifier = Modifier.testTag("toggle_search")
          ) {
            Icon(
              imageVector = if (isSearchVisible) Icons.Default.Close else Icons.Default.Search,
              contentDescription = "Search",
              tint = ArdbGreenPrimary
            )
          }
          IconButton(
            onClick = {
              Toast.makeText(context, "ទាញយករបាយការណ៍ PDF ជោគជ័យ", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.testTag("download_pdf_button")
          ) {
            Icon(
              imageVector = Icons.Default.Download,
              contentDescription = "Download Report",
              tint = ArdbGreenPrimary
            )
          }
        }
      )
    },
    containerColor = Color(0xFFFBFDFB),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      // Search Bar Dropdown
      AnimatedVisibility(visible = isSearchVisible) {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { searchQuery = it },
          placeholder = { Text("ស្វែងរកមុខទំនិញ (ឧ. សាច់គោ, មាន់, ពង...)") },
          leadingIcon = {
            Icon(
              imageVector = Icons.Default.Search,
              contentDescription = null,
              tint = ArdbGreenPrimary
            )
          },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { searchQuery = "" }) {
                Icon(imageVector = Icons.Default.Close, contentDescription = "Clear")
              }
            }
          },
          singleLine = true,
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("commodity_search_field"),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ArdbGreenPrimary,
            unfocusedBorderColor = Color(0xFFCBD5E1)
          ),
          shape = RoundedCornerShape(12.dp)
        )
      }

      // Year & Month Dropdown Selectors matching Screenshot 2
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        // Year Dropdown
        Box(modifier = Modifier.weight(1f)) {
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
              .clickable { yearMenuExpanded = true }
              .testTag("year_dropdown"),
            color = Color.White
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "ឆ្នាំ $selectedYear",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B)
              )
              Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color(0xFF64748B)
              )
            }
          }

          DropdownMenu(
            expanded = yearMenuExpanded,
            onDismissRequest = { yearMenuExpanded = false }
          ) {
            listOf("ទាំងអស់", "២០២៦", "២០២៥", "២០២៤").forEach { yr ->
              DropdownMenuItem(
                text = { Text("ឆ្នាំ $yr") },
                onClick = {
                  selectedYear = yr
                  yearMenuExpanded = false
                }
              )
            }
          }
        }

        // Month Dropdown
        Box(modifier = Modifier.weight(1f)) {
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
              .clickable { monthMenuExpanded = true }
              .testTag("month_dropdown"),
            color = Color.White
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "ខែ $selectedMonth",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B)
              )
              Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color(0xFF64748B)
              )
            }
          }

          DropdownMenu(
            expanded = monthMenuExpanded,
            onDismissRequest = { monthMenuExpanded = false }
          ) {
            listOf("ទាំងអស់", "កញ្ញា", "សីហា", "កក្កដា", "មិថុនា").forEach { mo ->
              DropdownMenuItem(
                text = { Text("ខែ $mo") },
                onClick = {
                  selectedMonth = mo
                  monthMenuExpanded = false
                }
              )
            }
          }
        }
      }

      // Quick Category Filter Chips
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState())
          .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        PriceCategory.values().forEach { cat ->
          FilterChip(
            selected = selectedCategory == cat,
            onClick = { selectedCategory = cat },
            label = { Text("${cat.khmerLabel} • ${cat.englishLabel}", fontSize = 12.sp) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = ArdbGreenPrimary,
              selectedLabelColor = Color.White
            )
          )
        }
      }

      // ARDB Official Report Header Banner matching Screenshot 2
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFF0FDF4),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0))
      ) {
        Row(
          modifier = Modifier.padding(10.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            shape = CircleShape,
            color = Color.White,
            modifier = Modifier.size(34.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              ArdbBankEmblem(modifier = Modifier.size(24.dp))
            }
          }

          Spacer(modifier = Modifier.width(10.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "ធនាគារ ARDB",
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenPrimary
            )
            Text(
              text = "ដើម្បីកសិករនិងអភិវឌ្ឍន៍សេដ្ឋកិច្ចសង្គម",
              fontSize = 10.sp,
              color = Color(0xFF047857)
            )
            Text(
              text = "តារាងតម្លៃទំនិញតាមទីផ្សារមួយចំនួននៅរាជធានីភ្នំពេញ ប្រចាំថ្ងៃទី០១ ខែកញ្ញា ឆ្នាំ២០២៦",
              fontSize = 10.sp,
              fontWeight = FontWeight.SemiBold,
              color = Color(0xFF1E293B),
              modifier = Modifier.padding(top = 2.dp)
            )
          }
        }
      }

      // Interactive Price Table (Horizontal + Vertical scrollable)
      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth()
          .padding(horizontal = 8.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .horizontalScroll(horizontalTableScroll)
        ) {
          // Table Multi-Tier Header matching Screenshot 2
          TableFullHeader()

          // Table Content Rows
          LazyColumn(
            modifier = Modifier
              .fillMaxHeight()
              .width(580.dp)
          ) {
            itemsIndexed(
              items = filteredItems,
              key = { _, item -> item.id },
              contentType = { _, _ -> "TableRow" }
            ) { index, item ->
              TableRowItem(
                index = index + 1,
                item = item,
                onClick = { selectedItemForDetail = item }
              )
            }
          }
        }
      }
    }

    // Modal Bottom Sheet for Item Price Details & Historical Info
    selectedItemForDetail?.let { item ->
      ModalBottomSheet(
        onDismissRequest = { selectedItemForDetail = null },
        sheetState = sheetState
      ) {
        ItemDetailSheetContent(
          item = item,
          onDismiss = { selectedItemForDetail = null }
        )
      }
    }
  }
}

@Composable
fun TableFullHeader() {
  val lang = LocalAppLanguage.current
  Column(
    modifier = Modifier
      .width(580.dp)
      .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
  ) {
    // Top Level Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(34.dp)
    ) {
      // Column 1, 2, 3 spanning vertically
      Box(
        modifier = Modifier
          .width(36.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text(if (lang.isKhmer) "ល.រ" else "No.", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }

      Box(
        modifier = Modifier
          .width(170.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text(if (lang.isKhmer) "មុខទំនិញ" else "Commodity Item", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }

      Box(
        modifier = Modifier
          .width(54.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text(if (lang.isKhmer) "ឯកតា" else "Unit", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }

      // Date 1 Header (31-08-26)
      Box(
        modifier = Modifier
          .width(110.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("31-08-26", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }

      // Date 2 Header (01-09-26)
      Box(
        modifier = Modifier
          .width(110.dp)
          .fillMaxHeight()
          .background(Color(0xFF109B52))
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("01-09-26", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }

      // Change Header
      Box(
        modifier = Modifier
          .width(100.dp)
          .fillMaxHeight()
          .background(TableHeaderAmber)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("ប្រែប្រួល", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }
    }

    // Sub-Header Row matching Screenshot 2
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(28.dp)
    ) {
      Box(
        modifier = Modifier
          .width(260.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.CenterStart
      ) {
        Text(
          "  ក/- តម្លៃកើន/ថយ",
          color = Color.White,
          fontSize = 10.sp,
          fontWeight = FontWeight.Bold
        )
      }

      // 31-08-26 subheaders
      Box(
        modifier = Modifier
          .width(55.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("បោះដុំ", color = Color.White, fontSize = 9.sp)
      }
      Box(
        modifier = Modifier
          .width(55.dp)
          .fillMaxHeight()
          .background(TableHeaderGreen)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("លក់រាយ", color = Color.White, fontSize = 9.sp)
      }

      // 01-09-26 subheaders
      Box(
        modifier = Modifier
          .width(55.dp)
          .fillMaxHeight()
          .background(Color(0xFF109B52))
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("បោះដុំ", color = Color.White, fontSize = 9.sp)
      }
      Box(
        modifier = Modifier
          .width(55.dp)
          .fillMaxHeight()
          .background(Color(0xFF109B52))
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("លក់រាយ", color = Color.White, fontSize = 9.sp)
      }

      // Change % subheaders
      Box(
        modifier = Modifier
          .width(50.dp)
          .fillMaxHeight()
          .background(TableHeaderAmber)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("បោះដុំ%", color = Color.White, fontSize = 9.sp)
      }
      Box(
        modifier = Modifier
          .width(50.dp)
          .fillMaxHeight()
          .background(TableHeaderAmber)
          .border(0.5.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
      ) {
        Text("លក់រាយ%", color = Color.White, fontSize = 9.sp)
      }
    }
  }
}

@Composable
fun TableRowItem(
  index: Int,
  item: CommodityItem,
  onClick: () -> Unit
) {
  val isAlt = index % 2 == 0
  val rowBg = if (isAlt) TableRowAlt else Color.White

  Row(
    modifier = Modifier
      .width(580.dp)
      .height(36.dp)
      .background(rowBg)
      .clickable(onClick = onClick)
      .border(0.5.dp, Color(0xFFE2E8F0)),
    verticalAlignment = Alignment.CenterVertically
  ) {
    // No.
    Text(
      text = "$index",
      fontSize = 11.sp,
      fontWeight = FontWeight.Medium,
      textAlign = TextAlign.Center,
      modifier = Modifier.width(36.dp)
    )

    // Commodity Name
    val lang = LocalAppLanguage.current
    Text(
      text = if (lang.isKhmer) item.nameKhmer else item.nameEnglish,
      fontSize = 11.sp,
      fontWeight = FontWeight.SemiBold,
      color = Color(0xFF1E293B),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .width(170.dp)
        .padding(horizontal = 6.dp)
    )

    // Unit
    Text(
      text = item.unit,
      fontSize = 10.sp,
      color = Color(0xFF64748B),
      textAlign = TextAlign.Center,
      modifier = Modifier.width(54.dp)
    )

    // Prev Wholesale
    Text(
      text = if (item.prevWholesalePrice > 0) formatPrice(item.prevWholesalePrice) else "-",
      fontSize = 10.sp,
      textAlign = TextAlign.Center,
      color = Color(0xFF334155),
      modifier = Modifier.width(55.dp)
    )

    // Prev Retail
    Text(
      text = if (item.prevRetailPrice > 0) formatPrice(item.prevRetailPrice) else "-",
      fontSize = 10.sp,
      textAlign = TextAlign.Center,
      color = Color(0xFF334155),
      modifier = Modifier.width(55.dp)
    )

    // Curr Wholesale
    Text(
      text = if (item.currWholesalePrice > 0) formatPrice(item.currWholesalePrice) else "-",
      fontSize = 10.sp,
      fontWeight = FontWeight.SemiBold,
      textAlign = TextAlign.Center,
      color = ArdbGreenPrimary,
      modifier = Modifier.width(55.dp)
    )

    // Curr Retail
    Text(
      text = if (item.currRetailPrice > 0) formatPrice(item.currRetailPrice) else "-",
      fontSize = 10.sp,
      fontWeight = FontWeight.SemiBold,
      textAlign = TextAlign.Center,
      color = ArdbGreenPrimary,
      modifier = Modifier.width(55.dp)
    )

    // Change Wholesale %
    Text(
      text = formatChange(item.wholesaleChangePercent),
      fontSize = 9.sp,
      fontWeight = FontWeight.Bold,
      textAlign = TextAlign.Center,
      color = getChangeColor(item.wholesaleChangePercent),
      modifier = Modifier.width(50.dp)
    )

    // Change Retail %
    Text(
      text = formatChange(item.retailChangePercent),
      fontSize = 9.sp,
      fontWeight = FontWeight.Bold,
      textAlign = TextAlign.Center,
      color = getChangeColor(item.retailChangePercent),
      modifier = Modifier.width(50.dp)
    )
  }
}

fun getCategoryDrawable(category: PriceCategory): Int {
  return when (category) {
    PriceCategory.BEEF -> R.drawable.img_category_beef_fresh_1788420449987
    PriceCategory.PORK,
    PriceCategory.POULTRY,
    PriceCategory.FISH -> R.drawable.img_category_poultry_1788351400714
    PriceCategory.VEGETABLE -> R.drawable.img_category_vegetables_1788351416274
    PriceCategory.RICE -> R.drawable.img_category_rice_1788351435920
    PriceCategory.ALL -> R.drawable.img_category_vegetables_1788351416274
  }
}

@Composable
fun ItemDetailSheetContent(
  item: CommodityItem,
  onDismiss: () -> Unit
) {
  val context = LocalContext.current

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp, vertical = 12.dp)
  ) {
    // Category Photo Banner
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(140.dp)
        .clip(RoundedCornerShape(14.dp))
    ) {
      Image(
        painter = painterResource(id = getCategoryDrawable(item.category)),
        contentDescription = item.nameKhmer,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
      )

      Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White.copy(alpha = 0.92f),
        modifier = Modifier
          .align(Alignment.BottomEnd)
          .padding(10.dp)
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = item.category.khmerLabel,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenDark
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = item.nameKhmer,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )
        Text(
          text = item.nameEnglish,
          fontSize = 13.sp,
          color = Color(0xFF64748B)
        )
      }

      Surface(
        shape = RoundedCornerShape(8.dp),
        color = ArdbGreenContainer
      ) {
        Text(
          text = item.unit,
          color = ArdbGreenDark,
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Price Cards
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Card(
        modifier = Modifier.weight(1f),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
        shape = RoundedCornerShape(12.dp)
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text("តម្លៃបោះដុំ (Wholesale)", fontSize = 11.sp, color = Color(0xFF64748B))
          Text(
            text = if (item.currWholesalePrice > 0) "${formatPrice(item.currWholesalePrice)} ${item.unit}" else "គ្មានទិន្នន័យ",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
          Text(
            text = "បម្រែបម្រួល: ${formatChange(item.wholesaleChangePercent)}",
            fontSize = 11.sp,
            color = getChangeColor(item.wholesaleChangePercent),
            fontWeight = FontWeight.SemiBold
          )
        }
      }

      Card(
        modifier = Modifier.weight(1f),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)),
        shape = RoundedCornerShape(12.dp)
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text("តម្លៃលក់រាយ (Retail)", fontSize = 11.sp, color = Color(0xFF047857))
          Text(
            text = if (item.currRetailPrice > 0) "${formatPrice(item.currRetailPrice)} ${item.unit}" else "គ្មានទិន្នន័យ",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenPrimary
          )
          Text(
            text = "បម្រែបម្រួល: ${formatChange(item.retailChangePercent)}",
            fontSize = 11.sp,
            color = getChangeColor(item.retailChangePercent),
            fontWeight = FontWeight.SemiBold
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Location & Trend Info
    Card(
      modifier = Modifier.fillMaxWidth(),
      colors = CardDefaults.cardColors(containerColor = Color.White),
      border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
      shape = RoundedCornerShape(12.dp)
    ) {
      Column(modifier = Modifier.padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.FilterList,
            contentDescription = null,
            tint = ArdbGreenPrimary,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "ប្រភពទីផ្សារអង្កេត",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
        }
        Text(
          text = item.marketLocation,
          fontSize = 12.sp,
          color = Color(0xFF475569),
          modifier = Modifier.padding(top = 4.dp)
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.TrendingUp,
            contentDescription = null,
            tint = ArdbGreenPrimary,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "ការវិភាគនិន្នាការ",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
        }
        Text(
          text = item.trendDescription,
          fontSize = 12.sp,
          color = Color(0xFF475569),
          modifier = Modifier.padding(top = 4.dp)
        )
      }
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Action buttons
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Button(
        onClick = {
          Toast.makeText(context, "បានកំណត់ការជូនដំណឹងតម្លៃជោគជ័យ!", Toast.LENGTH_SHORT).show()
        },
        modifier = Modifier.weight(1f),
        colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(imageVector = Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text("តាមដានតម្លៃ", fontSize = 13.sp)
      }

      Button(
        onClick = {
          Toast.makeText(context, "បានចែករំលែកតារាងតម្លៃជោគជ័យ", Toast.LENGTH_SHORT).show()
        },
        modifier = Modifier.weight(1f),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155)),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(imageVector = Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text("ចែករំលែក", fontSize = 13.sp)
      }
    }

    Spacer(modifier = Modifier.height(24.dp))
  }
}

private fun formatPrice(price: Int): String {
  return String.format("%,d", price)
}

private fun formatChange(percent: Double): String {
  return if (percent > 0) "+${String.format("%.2f", percent)}%" else if (percent < 0) "${String.format("%.2f", percent)}%" else "0.00%"
}

private fun getChangeColor(percent: Double): Color {
  return when {
    percent > 0.0 -> PriceUpRed
    percent < 0.0 -> PriceDownGreen
    else -> PriceNeutralGray
  }
}
