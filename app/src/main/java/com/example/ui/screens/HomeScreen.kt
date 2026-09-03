package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.ArdbHomeTopBar
import com.example.ui.components.FeatureNavCard
import com.example.ui.components.FourShapesBadge
import com.example.ui.components.RielCurrencyBadge
import com.example.ui.components.ShoppingBasketFoodBadge
import com.example.ui.components.SproutInHandBadge
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardAmberBg
import com.example.ui.theme.CardAmberBorder
import com.example.ui.theme.CardAmberIcon
import com.example.ui.theme.CardBlueBg
import com.example.ui.theme.CardBlueBorder
import com.example.ui.theme.CardBlueIcon
import com.example.ui.theme.CardGreenBg
import com.example.ui.theme.CardGreenBorder
import com.example.ui.theme.CardGreenIcon
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
  onNavigateToFoodMarket: () -> Unit,
  onNavigateToTechSupport: () -> Unit,
  onNavigateToOther: () -> Unit,
  onNotificationClick: () -> Unit,
  onSettingsClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val scrollState = rememberScrollState()
  var currentBannerIndex by remember { mutableIntStateOf(0) }

  // Auto-advance banner indicator
  LaunchedEffect(Unit) {
    while (true) {
      delay(4000)
      currentBannerIndex = (currentBannerIndex + 1) % 4
    }
  }

  Scaffold(
    topBar = {
      ArdbHomeTopBar(
        onNotificationClick = onNotificationClick,
        onSettingsClick = onSettingsClick,
        unreadNotifications = 2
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
      // Top Hero Banner Section with Curved Agricultural Framing
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(180.dp)
      ) {
        // Green top curve background behind the photo
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(
              color = ArdbGreenPrimary,
              shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
        )

        // Oval / Arched Hero Image Framing matching Screenshot 3
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(155.dp)
            .clip(RoundedCornerShape(24.dp))
            .border(2.5.dp, Color.White, RoundedCornerShape(24.dp)),
          shadowElevation = 4.dp
        ) {
          Box {
            Image(
              painter = painterResource(id = R.drawable.img_hero_agriculture_1788347625372),
              contentDescription = "ARDB Agriculture Harvest & Support",
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize()
            )

            // Gradient overlay with informative caption
            Box(
              modifier = Modifier
                .fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors = listOf(
                      Color.Transparent,
                      Color.Black.copy(alpha = 0.65f)
                    ),
                    startY = 100f
                  )
                ),
              contentAlignment = Alignment.BottomStart
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Column {
                  Text(
                    text = "កសិកម្ម និងការអភិវឌ្ឍជនបទ",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                  )
                  Text(
                    text = "ព័ត៌មានតម្លៃទីផ្សារ និងបច្ចេកទេសកសិកម្មទាន់ហេតុការណ៍",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 10.sp
                  )
                }

                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = ArdbGreenPrimary.copy(alpha = 0.85f)
                ) {
                  Text(
                    text = "បច្ចុប្បន្នភាព",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }
              }
            }
          }
        }
      }

      // Carousel Dots Indicator
      Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 8.dp, bottom = 18.dp)
      ) {
        repeat(4) { index ->
          val isSelected = index == currentBannerIndex
          Box(
            modifier = Modifier
              .padding(horizontal = 3.dp)
              .height(5.dp)
              .width(if (isSelected) 18.dp else 6.dp)
              .clip(RoundedCornerShape(3.dp))
              .background(
                if (isSelected) ArdbGreenPrimary else Color(0xFFCBD5E1)
              )
          )
        }
      }

      // Market Flash Ticker
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 2.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFE8F5E9)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.TrendingUp,
            contentDescription = "Price Update",
            tint = ArdbGreenDark,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "តម្លៃទីផ្សារថ្ងៃនេះ៖ សាច់គោ (សាច់ចំឡក) ៤៣,០០០៛/គ.ក (+2.38%) | សាច់ជ្រូកបីជាន់ ៣២,០០០៛/គ.ក",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = ArdbGreenDark,
            maxLines = 1
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Main Feature Cards (matching Screenshot 3 exactly)
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Card 1: Buy Foodstuffs & Agri Produce (Light Blue / Fresh Agri Background)
        FeatureNavCard(
          titleKhmer = "ទិញម្ហូបអាហារ\nនិងកសិផល",
          titleEnglish = "BUY FOOD & PRODUCE",
          backgroundColor = CardBlueBg,
          borderColor = CardBlueBorder,
          iconContent = {
            ShoppingBasketFoodBadge(
              tintColor = CardBlueIcon,
              badgeSize = 48
            )
          },
          onClick = onNavigateToFoodMarket,
          testTag = "card_buy_food"
        )

        // Card 2: Agricultural Technical Support (Light Green Background)
        FeatureNavCard(
          titleKhmer = "ជំនួយបច្ចេកទេស\nកសិកម្ម",
          titleEnglish = "AGRICULTURAL\nTECHNICAL SUPPORT",
          backgroundColor = CardGreenBg,
          borderColor = CardGreenBorder,
          iconContent = {
            SproutInHandBadge(
              tintColor = CardGreenIcon,
              badgeSize = 48
            )
          },
          onClick = onNavigateToTechSupport,
          testTag = "card_tech_support"
        )

        // Card 3: Other (Warm Ivory Background)
        FeatureNavCard(
          titleKhmer = "ផ្សេងៗ",
          titleEnglish = "OTHER",
          backgroundColor = CardAmberBg,
          borderColor = CardAmberBorder,
          iconContent = {
            FourShapesBadge(
              tintColor = CardAmberIcon,
              badgeSize = 48
            )
          },
          onClick = onNavigateToOther,
          testTag = "card_other"
        )
      }

      Spacer(modifier = Modifier.height(28.dp))

      // App Version Footer matching Screenshot 3
      Text(
        text = "v1.0.3 (1)",
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF64748B),
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(bottom = 24.dp)
      )
    }
  }
}
