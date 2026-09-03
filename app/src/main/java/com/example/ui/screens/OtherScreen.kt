package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ArdbData
import com.example.ui.components.ArdbBankEmblem
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.components.FourShapesBadge
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardAmberBg
import com.example.ui.theme.CardAmberBorder
import com.example.ui.theme.CardAmberIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtherScreen(
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val scrollState = rememberScrollState()

  var showLoanCalculator by remember { mutableStateOf(false) }
  var showExchangeRates by remember { mutableStateOf(false) }
  var showBranches by remember { mutableStateOf(false) }
  var showAboutUs by remember { mutableStateOf(false) }

  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "ផ្សេងៗ",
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

      // Header Emblem
      Box(
        modifier = Modifier
          .size(80.dp)
          .clip(CircleShape)
          .background(CardAmberBg)
          .border(1.5.dp, CardAmberBorder, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        FourShapesBadge(tintColor = CardAmberIcon, badgeSize = 44)
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = "ផ្សេងៗ",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B)
      )

      Text(
        text = "OTHER SERVICES & INFORMATION",
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF64748B),
        letterSpacing = 1.sp,
        modifier = Modifier.padding(top = 2.dp)
      )

      Spacer(modifier = Modifier.height(24.dp))

      // Menu Cards
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        OtherMenuItemCard(
          titleKhmer = "សាខា និងទីតាំងផ្តល់សេវា",
          titleEnglish = "ARDB Branches & Contact Network",
          icon = Icons.Default.LocationOn,
          iconColor = Color(0xFFE11D48),
          onClick = { showBranches = true },
          testTag = "menu_branches"
        )

        OtherMenuItemCard(
          titleKhmer = "គណនាប្រាក់កម្ចីកសិកម្ម",
          titleEnglish = "Agri-Loan Repayment Calculator",
          icon = Icons.Default.Calculate,
          iconColor = ArdbGreenPrimary,
          onClick = { showLoanCalculator = true },
          testTag = "menu_loan_calc"
        )

        OtherMenuItemCard(
          titleKhmer = "អត្រាប្តូរប្រាក់ប្រចាំថ្ងៃ",
          titleEnglish = "Daily Foreign Exchange Rates",
          icon = Icons.Default.CurrencyExchange,
          iconColor = Color(0xFF0284C7),
          onClick = { showExchangeRates = true },
          testTag = "menu_exchange_rates"
        )

        OtherMenuItemCard(
          titleKhmer = "អំពីធនាគារ ARDB",
          titleEnglish = "About ARDB Bank & Vision",
          icon = Icons.Default.Info,
          iconColor = CardAmberIcon,
          onClick = { showAboutUs = true },
          testTag = "menu_about_us"
        )
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Direct Hotline Banner
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = ArdbGreenContainer),
        shape = RoundedCornerShape(16.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            shape = CircleShape,
            color = ArdbGreenPrimary,
            modifier = Modifier.size(44.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = Color.White)
            }
          }

          Spacer(modifier = Modifier.width(14.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "លេខទូរស័ព្ទទាន់ហេតុការណ៍",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenDark
            )
            Text(
              text = "(+855) 23 210 828 / 012 858 288",
              fontSize = 14.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            )
          }

          Button(
            onClick = {
              Toast.makeText(context, "កំពុងភ្ជាប់ទៅកាន់លេខទូរស័ព្ទ ARDB...", Toast.LENGTH_SHORT).show()
            },
            colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text("ហៅចេញ", fontSize = 12.sp)
          }
        }
      }

      Spacer(modifier = Modifier.height(30.dp))
    }

    // Modal Sheet 1: Loan Calculator
    if (showLoanCalculator) {
      ModalBottomSheet(
        onDismissRequest = { showLoanCalculator = false },
        sheetState = sheetState
      ) {
        LoanCalculatorBottomSheet()
      }
    }

    // Modal Sheet 2: Exchange Rates
    if (showExchangeRates) {
      ModalBottomSheet(
        onDismissRequest = { showExchangeRates = false },
        sheetState = sheetState
      ) {
        ExchangeRatesBottomSheet()
      }
    }

    // Modal Sheet 3: Branches
    if (showBranches) {
      ModalBottomSheet(
        onDismissRequest = { showBranches = false },
        sheetState = sheetState
      ) {
        BranchesBottomSheet()
      }
    }

    // Modal Sheet 4: About Us
    if (showAboutUs) {
      ModalBottomSheet(
        onDismissRequest = { showAboutUs = false },
        sheetState = sheetState
      ) {
        AboutUsBottomSheet()
      }
    }
  }
}

@Composable
fun OtherMenuItemCard(
  titleKhmer: String,
  titleEnglish: String,
  icon: ImageVector,
  iconColor: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = ""
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
      .testTag(testTag),
    color = Color.White
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = iconColor.copy(alpha = 0.12f),
        modifier = Modifier.size(42.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(22.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(14.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = titleKhmer,
          fontSize = 15.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )
        Text(
          text = titleEnglish,
          fontSize = 11.sp,
          color = Color(0xFF64748B)
        )
      }

      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
        contentDescription = null,
        tint = Color(0xFF94A3B8),
        modifier = Modifier.size(14.dp)
      )
    }
  }
}

@Composable
fun LoanCalculatorBottomSheet() {
  var loanAmountText by remember { mutableStateOf("5000") }
  var loanDurationMonthsText by remember { mutableStateOf("12") }
  var annualInterestRateText by remember { mutableStateOf("6.5") }

  val loanAmount = loanAmountText.toDoubleOrNull() ?: 5000.0
  val months = loanDurationMonthsText.toIntOrNull() ?: 12
  val rate = annualInterestRateText.toDoubleOrNull() ?: 6.5

  val monthlyRate = (rate / 100.0) / 12.0
  val monthlyPayment = if (monthlyRate > 0 && months > 0) {
    val factor = Math.pow(1 + monthlyRate, months.toDouble())
    (loanAmount * monthlyRate * factor) / (factor - 1)
  } else 0.0

  val totalPayment = monthlyPayment * months
  val totalInterest = totalPayment - loanAmount

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp, vertical = 10.dp)
  ) {
    Text(
      text = "គណនាប្រាក់កម្ចីកសិកម្ម ARDB",
      fontSize = 18.sp,
      fontWeight = FontWeight.Bold,
      color = ArdbGreenPrimary
    )
    Text(
      text = "គម្រោងឥណទានពិសេសអត្រាការប្រាក់ទាបសម្រាប់វិស័យកសិកម្ម",
      fontSize = 12.sp,
      color = Color(0xFF64748B)
    )

    Spacer(modifier = Modifier.height(14.dp))

    OutlinedTextField(
      value = loanAmountText,
      onValueChange = { loanAmountText = it },
      label = { Text("ទំហំកម្ចី (USD)") },
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      singleLine = true,
      modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = loanDurationMonthsText,
        onValueChange = { loanDurationMonthsText = it },
        label = { Text("រយៈពេល (ខែ)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.weight(1f)
      )
      OutlinedTextField(
        value = annualInterestRateText,
        onValueChange = { annualInterestRateText = it },
        label = { Text("ការប្រាក់ប្រចាំឆ្នាំ (%)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.weight(1f)
      )
    }

    Spacer(modifier = Modifier.height(16.dp))

    Surface(
      shape = RoundedCornerShape(12.dp),
      color = Color(0xFFF0FDF4),
      border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0)),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(14.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text("ការបង់សងប្រចាំខែប៉ាន់ស្មាន:", fontSize = 13.sp, color = Color(0xFF166534))
          Text("$${String.format("%.2f", monthlyPayment)}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ArdbGreenPrimary)
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text("ការប្រាក់សរុប:", fontSize = 12.sp, color = Color(0xFF475569))
          Text("$${String.format("%.2f", totalInterest)}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text("ទឹកប្រាក់សរុបត្រូវសង:", fontSize = 12.sp, color = Color(0xFF475569))
          Text("$${String.format("%.2f", totalPayment)}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
      }
    }

    Spacer(modifier = Modifier.height(24.dp))
  }
}

@Composable
fun ExchangeRatesBottomSheet() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp, vertical = 10.dp)
  ) {
    Text(
      text = "អត្រាប្តូរប្រាក់ប្រចាំថ្ងៃ",
      fontSize = 18.sp,
      fontWeight = FontWeight.Bold,
      color = Color(0xFF1E293B)
    )
    Text(
      text = "ធនាគារជាតិនៃកម្ពុជា & ARDB (01-09-2026)",
      fontSize = 12.sp,
      color = Color(0xFF64748B)
    )

    Spacer(modifier = Modifier.height(14.dp))

    val rates = listOf(
      Triple("USD / KHR", "4,085 ៛", "4,095 ៛"),
      Triple("THB / KHR", "118.50 ៛", "120.20 ៛"),
      Triple("EUR / KHR", "4,450 ៛", "4,490 ៛"),
      Triple("VND / KHR", "0.16 ៛", "0.17 ៛")
    )

    rates.forEach { (curr, buy, sell) ->
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = curr, fontWeight = FontWeight.Bold, fontSize = 14.sp)
          Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(horizontalAlignment = Alignment.End) {
              Text("ទិញចូល", fontSize = 10.sp, color = Color(0xFF64748B))
              Text(buy, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = ArdbGreenPrimary)
            }
            Column(horizontalAlignment = Alignment.End) {
              Text("លក់ចេញ", fontSize = 10.sp, color = Color(0xFF64748B))
              Text(sell, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFE11D48))
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(24.dp))
  }
}

@Composable
fun BranchesBottomSheet() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp, vertical = 10.dp)
  ) {
    Text(
      text = "បណ្តាញសាខាធនាគារ ARDB",
      fontSize = 18.sp,
      fontWeight = FontWeight.Bold,
      color = ArdbGreenPrimary
    )
    Text(
      text = "បម្រើសេវាទូទាំងប្រទេសកម្ពុជា",
      fontSize = 12.sp,
      color = Color(0xFF64748B)
    )

    Spacer(modifier = Modifier.height(14.dp))

    ArdbData.ardbBranches.forEach { branch ->
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0))
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text(branch.nameKhmer, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1E293B))
          Text(branch.address, fontSize = 11.sp, color = Color(0xFF475569), modifier = Modifier.padding(top = 2.dp))
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(top = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text("ទូរស័ព្ទ: ${branch.phone}", fontSize = 11.sp, color = ArdbGreenPrimary, fontWeight = FontWeight.SemiBold)
            Text(branch.hours, fontSize = 10.sp, color = Color(0xFF64748B))
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(24.dp))
  }
}

@Composable
fun AboutUsBottomSheet() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp, vertical = 10.dp)
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Surface(
        shape = CircleShape,
        color = Color(0xFFE8F5E9),
        modifier = Modifier.size(42.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          ArdbBankEmblem(modifier = Modifier.size(30.dp))
        }
      }
      Spacer(modifier = Modifier.width(12.dp))
      Column {
        Text("ធនាគារ ARDB", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ArdbGreenPrimary)
        Text("Agricultural and Rural Development Bank", fontSize = 11.sp, color = Color(0xFF64748B))
      }
    }

    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

    Text(
      text = "បេសកកម្ម",
      fontSize = 13.sp,
      fontWeight = FontWeight.Bold,
      color = Color(0xFF1E293B)
    )
    Text(
      text = "ធនាគារអភិវឌ្ឍន៍ជនបទ និងកសិកម្ម (ARDB) ជាធនាគាររដ្ឋ ដើរតួនាទីយ៉ាងសំខាន់ក្នុងការអនុវត្តគោលនយោបាយហិរញ្ញប្បទានគាំទ្រដល់កសិករ សហគមន៍កសិកម្ម និងសហគ្រាសធុនតូច និងមធ្យម ក្នុងខ្សែច្រវាក់តម្លៃកសិកម្មទូទាំងប្រទេសកម្ពុជា។",
      fontSize = 12.sp,
      color = Color(0xFF475569),
      lineHeight = 18.sp,
      modifier = Modifier.padding(top = 4.dp, bottom = 10.dp)
    )

    Text(
      text = "មុខងារចម្បងក្នុងកម្មវិធី",
      fontSize = 13.sp,
      fontWeight = FontWeight.Bold,
      color = Color(0xFF1E293B)
    )
    Text(
      text = "• តាមដានតម្លៃទំនិញកសិផល និងម្ហូបអាហារប្រចាំថ្ងៃតាមទីផ្សាររាជធានី-ខេត្ត\n• ឯកសារបច្ចេកទេសកសិកម្ម និងគម្រោងគំរូវិនិយោគ\n• ការណែនាំស្តីពីជំងឺ-កត្តាចង្រៃ និងវិធីសាស្ត្រព្យាបាល\n• សេវាគណនាប្រាក់កម្ចី និងព័ត៌មានសាខា",
      fontSize = 12.sp,
      color = Color(0xFF475569),
      lineHeight = 18.sp,
      modifier = Modifier.padding(top = 4.dp)
    )

    Spacer(modifier = Modifier.height(24.dp))
  }
}
