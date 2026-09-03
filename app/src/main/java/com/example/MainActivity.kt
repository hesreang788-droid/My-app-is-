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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.model.PriceCategory
import com.example.ui.components.NotificationsDialog
import com.example.ui.components.SettingsDialog
import com.example.ui.screens.AgriBusinessProjectsScreen
import com.example.ui.screens.AgriTechDocsScreen
import com.example.ui.screens.CommodityMenuScreen
import com.example.ui.screens.FoodMarketScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OtherScreen
import com.example.ui.screens.PestDiseaseScreen
import com.example.ui.screens.PriceTableScreen
import com.example.ui.screens.TechnicalSupportScreen
import com.example.ui.theme.MyApplicationTheme

sealed class AppScreen {
  object Home : AppScreen()
  object FoodMarket : AppScreen()
  object CommodityMenu : AppScreen()
  data class PriceTable(val title: String, val category: PriceCategory = PriceCategory.ALL) : AppScreen()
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
    setContent {
      MyApplicationTheme {
        ArdbMainApp()
      }
    }
  }
}

@Composable
fun ArdbMainApp() {
  val backstack = remember { mutableStateListOf<AppScreen>(AppScreen.Home) }
  val currentScreen = backstack.lastOrNull() ?: AppScreen.Home

  var showNotificationsDialog by remember { mutableStateOf(false) }
  var showSettingsDialog by remember { mutableStateOf(false) }

  fun navigateTo(screen: AppScreen) {
    backstack.add(screen)
  }

  fun navigateBack() {
    if (backstack.size > 1) {
      backstack.removeAt(backstack.lastIndex)
    }
  }

  // Handle system hardware back press
  BackHandler(enabled = backstack.size > 1) {
    navigateBack()
  }

  Crossfade(
    targetState = currentScreen,
    animationSpec = tween(250),
    label = "screen_transition"
  ) { screen ->
    when (screen) {
      is AppScreen.Home -> {
        HomeScreen(
          onNavigateToFoodMarket = { navigateTo(AppScreen.FoodMarket) },
          onNavigateToTechSupport = { navigateTo(AppScreen.TechnicalSupport) },
          onNavigateToOther = { navigateTo(AppScreen.Other) },
          onNotificationClick = { showNotificationsDialog = true },
          onSettingsClick = { showSettingsDialog = true }
        )
      }

      is AppScreen.FoodMarket -> {
        FoodMarketScreen(
          onBackClick = { navigateBack() },
          onNavigateToPriceTable = { navigateTo(AppScreen.CommodityMenu) }
        )
      }

      is AppScreen.CommodityMenu -> {
        CommodityMenuScreen(
          onBackClick = { navigateBack() },
          onSelectDailyConsumerPrices = {
            navigateTo(AppScreen.PriceTable("តម្លៃគ្រឿងឧបភោគបរិភោគប្រចាំថ្ងៃ", PriceCategory.ALL))
          },
          onSelectWeeklyAveragePrices = {
            navigateTo(AppScreen.PriceTable("តម្លៃទំនិញជាមធ្យមប្រចាំសប្តាហ៍", PriceCategory.ALL))
          },
          onSelectExportRicePrices = {
            navigateTo(AppScreen.PriceTable("តម្លៃអង្ករនាំចេញ (FOB)", PriceCategory.RICE))
          },
          onSelectAgriProductsPrices = {
            navigateTo(AppScreen.PriceTable("តម្លៃកសិផលមួយចំនួន", PriceCategory.ALL))
          }
        )
      }

      is AppScreen.PriceTable -> {
        PriceTableScreen(
          screenTitle = screen.title,
          initialCategory = screen.category,
          onBackClick = { navigateBack() }
        )
      }

      is AppScreen.TechnicalSupport -> {
        TechnicalSupportScreen(
          onBackClick = { navigateBack() },
          onSelectBusinessProjects = { navigateTo(AppScreen.AgriBusinessProjects) },
          onSelectTechDocs = { navigateTo(AppScreen.AgriTechDocs) },
          onSelectPestAndDisease = { navigateTo(AppScreen.PestDisease) }
        )
      }

      is AppScreen.AgriBusinessProjects -> {
        AgriBusinessProjectsScreen(
          onBackClick = { navigateBack() }
        )
      }

      is AppScreen.AgriTechDocs -> {
        AgriTechDocsScreen(
          onBackClick = { navigateBack() }
        )
      }

      is AppScreen.PestDisease -> {
        PestDiseaseScreen(
          onBackClick = { navigateBack() }
        )
      }

      is AppScreen.Other -> {
        OtherScreen(
          onBackClick = { navigateBack() }
        )
      }
    }
  }

  if (showNotificationsDialog) {
    NotificationsDialog(onDismiss = { showNotificationsDialog = false })
  }

  if (showSettingsDialog) {
    SettingsDialog(onDismiss = { showSettingsDialog = false })
  }
}

