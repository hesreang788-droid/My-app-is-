package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PriceCategory
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.components.RielCurrencyBadge
import com.example.ui.components.SecondaryMenuCard
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardBlueIcon

@Composable
fun CommodityMenuScreen(
  onBackClick: () -> Unit,
  onSelectDailyConsumerPrices: () -> Unit,
  onSelectWeeklyAveragePrices: () -> Unit,
  onSelectExportRicePrices: () -> Unit,
  onSelectAgriProductsPrices: () -> Unit,
  modifier: Modifier = Modifier
) {
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "តម្លៃទំនិញ",
        onBackClick = onBackClick
      )
    },
    containerColor = Color(0xFFFBFDFB),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .verticalScroll(scrollState),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Spacer(modifier = Modifier.height(16.dp))

      // Header Circle Emblem matching Screenshot 1
      Box(
        modifier = Modifier
          .size(90.dp)
          .clip(CircleShape)
          .background(Color(0xFFE8F5E9)),
        contentAlignment = Alignment.Center
      ) {
        Box(
          modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(ArdbGreenPrimary),
          contentAlignment = Alignment.Center
        ) {
          RielCurrencyBadge(
            tintColor = Color.White,
            badgeSize = 42
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Title & Subtitle
      Text(
        text = "តម្លៃទំនិញ",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B)
      )

      Text(
        text = "COMMODITY PRICES",
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF64748B),
        letterSpacing = 1.sp,
        modifier = Modifier.padding(top = 2.dp)
      )

      Spacer(modifier = Modifier.height(28.dp))

      // 4 Category Cards matching Screenshot 1
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        // Card 1: Daily Consumer Goods Price
        SecondaryMenuCard(
          titleKhmer = "តម្លៃគ្រឿងឧបភោគបរិភោគ\nប្រចាំថ្ងៃ",
          subtitleKhmer = "តម្លៃប្រចាំថ្ងៃ",
          iconContent = {
            RielCurrencyBadge(
              tintColor = Color.Black,
              badgeSize = 42
            )
          },
          onClick = onSelectDailyConsumerPrices,
          testTag = "menu_daily_consumer_prices"
        )

        // Card 2: Weekly Average Commodity Price
        SecondaryMenuCard(
          titleKhmer = "តម្លៃទំនិញជាមធ្យមប្រចាំ\nសប្តាហ៍",
          subtitleKhmer = "តម្លៃមធ្យមប្រចាំសប្តាហ៍",
          iconContent = {
            RielCurrencyBadge(
              tintColor = Color.Black,
              badgeSize = 42
            )
          },
          onClick = onSelectWeeklyAveragePrices,
          testTag = "menu_weekly_average_prices"
        )

        // Card 3: Export Rice FOB Price
        SecondaryMenuCard(
          titleKhmer = "តម្លៃអង្ករនាំចេញ",
          subtitleKhmer = "តម្លៃ FOB",
          iconContent = {
            RielCurrencyBadge(
              tintColor = Color.Black,
              badgeSize = 42
            )
          },
          onClick = onSelectExportRicePrices,
          testTag = "menu_export_rice_prices"
        )

        // Card 4: Certain Agricultural Products Price
        SecondaryMenuCard(
          titleKhmer = "តម្លៃកសិផលមួយចំនួន",
          subtitleKhmer = "តម្លៃប្រចាំថ្ងៃ",
          iconContent = {
            RielCurrencyBadge(
              tintColor = Color.Black,
              badgeSize = 42
            )
          },
          onClick = onSelectAgriProductsPrices,
          testTag = "menu_agri_products_prices"
        )
      }

      Spacer(modifier = Modifier.height(36.dp))
    }
  }
}
