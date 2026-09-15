package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.OrderReceipt
import com.example.model.PriceCategory
import com.example.model.UserProfile
import com.example.model.UserSessionManager
import com.example.model.PromoCodeRepository
import com.example.ui.components.NotificationsDialog
import com.example.ui.components.SettingsDialog
import com.example.ui.screens.AgriBusinessProjectsScreen
import com.example.ui.screens.AgriTechDocsScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CommodityMenuScreen
import com.example.ui.screens.FoodMarketScreen
import com.example.ui.screens.GrabOrderTrackingScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OtherScreen
import com.example.ui.screens.PestDiseaseScreen
import com.example.ui.screens.PriceTableScreen
import com.example.ui.screens.TechnicalSupportScreen
import com.example.ui.screens.UserInformationScreen
import com.example.ui.screens.OfflineBlockerScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.util.rememberNetworkConnectedState

sealed class AppScreen {
  object Home : AppScreen()
  object FoodMarket : AppScreen()
  data class GrabOrderTracking(val receipt: OrderReceipt) : AppScreen()
  object CommodityMenu : AppScreen()
  data class PriceTable(
    val titleKhmer: String,
    val titleEnglish: String = "Commodity Prices",
    val category: PriceCategory = PriceCategory.ALL
  ) : AppScreen()
  object UserInformation : AppScreen()
  object TechnicalSupport : AppScreen()
  object AgriBusinessProjects : AppScreen()
  object AgriTechDocs : AppScreen()
  object PestDisease : AppScreen()
  object Other : AppScreen()
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    UserSessionManager.init(applicationContext)
    PromoCodeRepository.init(applicationContext)
    com.example.model.OrderHistoryManager.init(applicationContext)

    // Push catalog items to Firestore on first start
    com.example.data.FirebaseProductRepository.seedInitialCatalog()

    setContent {
      ArdbMainApp()
    }
  }
}

@Composable
fun ArdbMainApp() {
  var isDarkMode by remember { mutableStateOf(false) }
  var currentLanguage by remember { mutableStateOf(AppLanguage.KHMER) }
  val backstack = remember { mutableStateListOf<AppScreen>(AppScreen.Home) }
  val currentScreen = backstack.lastOrNull() ?: AppScreen.Home

  var showNotificationsDialog by remember { mutableStateOf(false) }
  var showSettingsDialog by remember { mutableStateOf(false) }

  // Live network connectivity state (online-only enforcement)
  val isOnline by rememberNetworkConnectedState()

  // User authentication session state
  var currentUser by remember { mutableStateOf<UserProfile?>(UserSessionManager.getCurrentUser()) }

  fun handleLogout() {
    UserSessionManager.logout()
    currentUser = null
    backstack.clear()
    backstack.add(AppScreen.Home)
    showSettingsDialog = false
  }

  fun toggleLanguage(target: AppLanguage? = null) {
    currentLanguage = target ?: if (currentLanguage.isKhmer) AppLanguage.ENGLISH else AppLanguage.KHMER
  }

  fun navigateTo(screen: AppScreen) {
    backstack.add(screen)
  }

  fun navigateBack() {
    if (backstack.size > 1) {
      backstack.removeAt(backstack.lastIndex)
    }
  }

  // Handle system hardware back press
  BackHandler(enabled = backstack.size > 1 && currentUser != null && isOnline) {
    navigateBack()
  }

  MyApplicationTheme(darkTheme = isDarkMode) {
    CompositionLocalProvider(LocalAppLanguage provides currentLanguage) {
      if (!isOnline) {
        // Online-only enforcement: block app when there is no internet connection
        OfflineBlockerScreen(
          onRetryConnection = {
            // Re-check trigger handled by NetworkMonitor and state recomposition
          },
          onLanguageToggle = { toggleLanguage(it) }
        )
      } else if (currentUser == null) {
        // Show the Sign In / Register Screen first before allowing access to the app
        AuthScreen(
          onAuthenticated = { user ->
            currentUser = user
          },
          onLanguageToggle = { toggleLanguage(it) }
        )
      } else {
        Crossfade(
          targetState = currentScreen,
          animationSpec = tween(250),
          label = "screen_transition"
        ) { screen ->
          when (screen) {
            is AppScreen.Home -> {
              HomeScreen(
                onNavigateToFoodMarket = { navigateTo(AppScreen.FoodMarket) },
                onNavigateToUserInformation = { navigateTo(AppScreen.UserInformation) },
                onNavigateToOther = { navigateTo(AppScreen.Other) },
                onNotificationClick = { showNotificationsDialog = true },
                onSettingsClick = { showSettingsDialog = true },
                onLanguageToggle = { toggleLanguage(it) }
              )
            }

        is AppScreen.FoodMarket -> {
          FoodMarketScreen(
            onBackClick = { navigateBack() },
            onNavigateToPriceTable = { navigateTo(AppScreen.CommodityMenu) },
            onNavigateToTracking = { receipt -> navigateTo(AppScreen.GrabOrderTracking(receipt)) },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.GrabOrderTracking -> {
          GrabOrderTrackingScreen(
            receipt = screen.receipt,
            onBackClick = { navigateBack() }
          )
        }

        is AppScreen.CommodityMenu -> {
          CommodityMenuScreen(
            onBackClick = { navigateBack() },
            onSelectDailyConsumerPrices = {
              navigateTo(
                AppScreen.PriceTable(
                  titleKhmer = "តម្លៃគ្រឿងឧបភោគបរិភោគប្រចាំថ្ងៃ",
                  titleEnglish = "Daily Consumer Goods Prices",
                  category = PriceCategory.ALL
                )
              )
            },
            onSelectWeeklyAveragePrices = {
              navigateTo(
                AppScreen.PriceTable(
                  titleKhmer = "តម្លៃទំនិញជាមធ្យមប្រចាំសប្តាហ៍",
                  titleEnglish = "Weekly Average Commodity Prices",
                  category = PriceCategory.ALL
                )
              )
            },
            onSelectExportRicePrices = {
              navigateTo(
                AppScreen.PriceTable(
                  titleKhmer = "តម្លៃអង្ករនាំចេញ (FOB)",
                  titleEnglish = "Export Rice Prices (FOB)",
                  category = PriceCategory.RICE
                )
              )
            },
            onSelectAgriProductsPrices = {
              navigateTo(
                AppScreen.PriceTable(
                  titleKhmer = "តម្លៃកសិផលមួយចំនួន",
                  titleEnglish = "Key Agricultural Commodities",
                  category = PriceCategory.ALL
                )
              )
            },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.PriceTable -> {
          PriceTableScreen(
            screenTitle = screen.titleKhmer,
            screenTitleEnglish = screen.titleEnglish,
            initialCategory = screen.category,
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.TechnicalSupport -> {
          TechnicalSupportScreen(
            onBackClick = { navigateBack() },
            onSelectBusinessProjects = { navigateTo(AppScreen.AgriBusinessProjects) },
            onSelectTechDocs = { navigateTo(AppScreen.AgriTechDocs) },
            onSelectPestAndDisease = { navigateTo(AppScreen.PestDisease) },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.AgriBusinessProjects -> {
          AgriBusinessProjectsScreen(
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.AgriTechDocs -> {
          AgriTechDocsScreen(
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.PestDisease -> {
          PestDiseaseScreen(
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.UserInformation -> {
          UserInformationScreen(
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }

        is AppScreen.Other -> {
          OtherScreen(
            onBackClick = { navigateBack() },
            onLanguageToggle = { toggleLanguage(it) }
          )
        }
      }
    }

    if (showNotificationsDialog) {
      NotificationsDialog(onDismiss = { showNotificationsDialog = false })
    }

    if (showSettingsDialog) {
      SettingsDialog(
        currentLanguage = currentLanguage,
        currentUser = currentUser,
        onLogout = { handleLogout() },
        onLanguageChange = { newLang -> currentLanguage = newLang },
        isDarkMode = isDarkMode,
        onDarkModeChange = { isDarkMode = it },
        onDismiss = { showSettingsDialog = false }
      )
    }
      }
    }
  }
}

