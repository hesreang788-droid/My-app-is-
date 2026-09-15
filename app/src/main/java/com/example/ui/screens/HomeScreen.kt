package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.UserSessionManager
import com.example.ui.components.ArdbHomeTopBar
import com.example.ui.components.FeatureNavCard
import com.example.ui.components.FourShapesBadge
import com.example.ui.components.PromoCodeBannerCard
import com.example.ui.components.ShoppingBasketFoodBadge
import com.example.ui.components.SproutInHandBadge
import com.example.ui.components.UserInformationBadge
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

@Composable
fun HomeScreen(
  onNavigateToFoodMarket: () -> Unit,
  onNavigateToUserInformation: () -> Unit,
  onNavigateToOther: () -> Unit,
  onNotificationClick: () -> Unit,
  onSettingsClick: () -> Unit,
  onLanguageToggle: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier,
  onNavigateToTechSupport: () -> Unit = onNavigateToUserInformation
) {
  val lang = LocalAppLanguage.current
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      ArdbHomeTopBar(
        onNotificationClick = onNotificationClick,
        onSettingsClick = onSettingsClick,
        onLanguageToggle = onLanguageToggle,
        unreadNotifications = 2
      )
    },
    containerColor = MaterialTheme.colorScheme.background,
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .verticalScroll(scrollState),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Top Promo & Coupon Card Section with Arched Header Background
      Box(
        modifier = Modifier
          .fillMaxWidth()
      ) {
        // Green top curve background
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(
              color = ArdbGreenPrimary,
              shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
        )

        // Interactive Promo Code & Discount Card
        PromoCodeBannerCard(
          onNavigateToFoodMarket = onNavigateToFoodMarket,
          modifier = Modifier.padding(top = 10.dp)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // User Account Greeting & PIN security indicator
      val currentUser = UserSessionManager.getCurrentUser()
      if (currentUser != null) {
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp)
            .clickable { onSettingsClick() }
            .testTag("home_user_greeting_bar"),
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFF1F5F9),
          border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0))
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f)
            ) {
              Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                tint = ArdbGreenPrimary,
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Column {
                Text(
                  text = if (lang.isKhmer)
                    "ជម្រាបសួរ, ${currentUser.name}"
                  else
                    "Welcome, ${currentUser.name}",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B),
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = "${currentUser.phone} • ${currentUser.role}",
                  fontSize = 10.5.sp,
                  color = Color(0xFF64748B),
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }

            Surface(
              shape = RoundedCornerShape(6.dp),
              color = Color(0xFFE2E8F0),
              modifier = Modifier.padding(start = 6.dp)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Lock,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (lang.isKhmer) "PIN: 1234" else "PIN: 1234",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = Color(0xFF334155)
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(6.dp))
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
            text = if (lang.isKhmer)
              "តម្លៃទីផ្សារថ្ងៃនេះ៖ សាច់គោ (សាច់ចំឡក) ៤៣,០០០៛/គ.ក (+2.38%) | សាច់ជ្រូកបីជាន់ ៣២,០០០៛/គ.ក"
            else
              "Today's Market Prices: Beef Tenderloin 43,000 KHR/kg (+2.38%) | Pork Belly 32,000 KHR/kg",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = ArdbGreenDark,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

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

        // Card 2: User Information / ព័ត៌មានអ្នកប្រើប្រាស់ (Light Green / Emerald Card)
        FeatureNavCard(
          titleKhmer = "ព័ត៌មាន\nអ្នកប្រើប្រាស់",
          titleEnglish = "MY INFORMATION\nUSER PROFILE",
          backgroundColor = CardGreenBg,
          borderColor = CardGreenBorder,
          iconContent = {
            UserInformationBadge(
              tintColor = CardGreenIcon,
              badgeSize = 48
            )
          },
          onClick = onNavigateToUserInformation,
          testTag = "card_user_information"
        )

        // Card 3: Contact Us & Social Links - បន្លែខ្មែរសុវត្ថិភាព (Safe Khmer Vegetable)
        FeatureNavCard(
          titleKhmer = "ទំនាក់ទំនង\nនិងបណ្តាញសង្គម",
          titleEnglish = "CONTACT US &\nSOCIAL LINKS",
          backgroundColor = CardAmberBg,
          borderColor = CardAmberBorder,
          iconContent = {
            FourShapesBadge(
              tintColor = CardAmberIcon,
              badgeSize = 48
            )
          },
          onClick = onNavigateToOther,
          testTag = "card_contact_social"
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
