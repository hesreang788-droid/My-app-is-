package com.example.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.Motorcycle
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.LocalAppLanguage
import com.example.model.OrderHistoryManager
import com.example.model.OrderReceipt
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.atan2

/**
 * Real-time Grab-style delivery order stages
 */
enum class GrabDeliveryStage(
  val stepIndex: Int,
  val titleKhmer: String,
  val titleEnglish: String,
  val descKhmer: String,
  val descEnglish: String,
  val estimatedMins: Int
) {
  CONFIRMED(
    stepIndex = 0,
    titleKhmer = "បានទទួលការកុម្ម៉ង់",
    titleEnglish = "Order Confirmed",
    descKhmer = "ហាងបន្លែសុវត្ថិភាពបានទទួល និងត្រួតពិនិត្យការបញ្ជាទិញរួចរាល់",
    descEnglish = "Safe Khmer Veg depot has accepted your order",
    estimatedMins = 25
  ),
  PACKING(
    stepIndex = 1,
    titleKhmer = "កំពុងរៀបចំ និងវេចខ្ចប់បន្លែ",
    titleEnglish = "Packing Safe Farm Produce",
    descKhmer = "ក្រុមការងារកំពុងជ្រើសរើសបន្លែសុវត្ថិភាពស្រស់ៗ និងវេចខ្ចប់យ៉ាងស្អាត",
    descEnglish = "Selecting fresh GAP-certified produce and packaging securely",
    estimatedMins = 20
  ),
  DRIVER_ASSIGNED(
    stepIndex = 2,
    titleKhmer = "អ្នកដឹកជញ្ជូនទទួលទំនិញ",
    titleEnglish = "Driver Picked Up Package",
    descKhmer = "អ្នកដឹកជញ្ជូន Chea Piseth បានទទួលកញ្ចប់បន្លែសុវត្ថិភាពពីដេប៉ូ",
    descEnglish = "Driver Chea Piseth collected your package at depot",
    estimatedMins = 15
  ),
  ON_THE_WAY(
    stepIndex = 3,
    titleKhmer = "កំពុងធ្វើដំណើរមកកាន់អ្នក",
    titleEnglish = "Driver On The Way",
    descKhmer = "អ្នកដឹកជញ្ជូនកំពុងបើកបរតាមផ្លូវឆ្ពោះទៅកាន់ទីតាំងរបស់អ្នក",
    descEnglish = "Driver is on the way to your delivery address",
    estimatedMins = 8
  ),
  ARRIVED(
    stepIndex = 4,
    titleKhmer = "អ្នកដឹកជញ្ជូនបានមកដល់!",
    titleEnglish = "Driver Has Arrived!",
    descKhmer = "អ្នកដឹកជញ្ជូនបានមកដល់មុខទីតាំងរបស់អ្នកហើយ សូមចេញមកទទួល",
    descEnglish = "Driver has arrived outside your location. Please meet the courier",
    estimatedMins = 1
  ),
  DELIVERED(
    stepIndex = 5,
    titleKhmer = "ការដឹកជញ្ជូនបានជោគជ័យ!",
    titleEnglish = "Delivered Successfully!",
    descKhmer = "សូមរីករាយជាមួយកសិផលខ្មែរធម្មជាតិសុវត្ថិភាព និងមានសុខភាពល្អ!",
    descEnglish = "Safely delivered! Enjoy your fresh, chemical-free Khmer produce",
    estimatedMins = 0
  )
}

data class ChatMessage(
  val sender: String,
  val isFromDriver: Boolean,
  val text: String,
  val time: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrabOrderTrackingScreen(
  receipt: OrderReceipt,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val lang = LocalAppLanguage.current
  val clipboardManager = LocalClipboardManager.current

  // Real-time delivery stage state
  var currentStage by remember { mutableStateOf(GrabDeliveryStage.ON_THE_WAY) }
  var isAutoSimulating by remember { mutableStateOf(true) }
  var minutesRemaining by remember { mutableIntStateOf(currentStage.estimatedMins) }
  var secondsRemaining by remember { mutableIntStateOf(45) }

  // Map progress (0.0f = store depot, 1.0f = customer address)
  var driverProgress by remember { mutableFloatStateOf(0.55f) }
  val animatedProgress by animateFloatAsState(
    targetValue = driverProgress,
    animationSpec = tween(durationMillis = 1200, easing = LinearEasing),
    label = "driver_progress"
  )

  // Driver chat modal state
  var showChatDialog by remember { mutableStateOf(false) }
  var showOrderItemsDetails by remember { mutableStateOf(false) }

  // Chat message history
  val chatMessages = remember {
    mutableStateListOf(
      ChatMessage(
        sender = OrderHistoryManager.DRIVER_NAME,
        isFromDriver = true,
        text = "សួស្តីបង! ខ្ញុំបានទទួលកញ្ចប់បន្លែសុវត្ថិភាពរួចហើយ កំពុងចេញដំណើរមកបង។",
        time = "10:32"
      )
    )
  }

  // Real-time simulation ticker
  LaunchedEffect(isAutoSimulating, currentStage) {
    if (!isAutoSimulating) return@LaunchedEffect

    while (true) {
      delay(1000)
      if (secondsRemaining > 0) {
        secondsRemaining--
      } else {
        if (minutesRemaining > 0) {
          minutesRemaining--
          secondsRemaining = 59
        }
      }

      // Progress driver forward slowly when ON_THE_WAY
      if (currentStage == GrabDeliveryStage.ON_THE_WAY) {
        driverProgress = (driverProgress + 0.015f).coerceAtMost(0.95f)
        if (driverProgress >= 0.92f && currentStage != GrabDeliveryStage.ARRIVED) {
          currentStage = GrabDeliveryStage.ARRIVED
          minutesRemaining = 1
          secondsRemaining = 0
        }
      } else if (currentStage == GrabDeliveryStage.DRIVER_ASSIGNED) {
        driverProgress = 0.15f
      } else if (currentStage == GrabDeliveryStage.ARRIVED) {
        driverProgress = 1.0f
      } else if (currentStage == GrabDeliveryStage.DELIVERED) {
        driverProgress = 1.0f
      }
    }
  }

  // Sync remaining minutes when stage changes
  LaunchedEffect(currentStage) {
    minutesRemaining = currentStage.estimatedMins
    when (currentStage) {
      GrabDeliveryStage.CONFIRMED -> driverProgress = 0.05f
      GrabDeliveryStage.PACKING -> driverProgress = 0.08f
      GrabDeliveryStage.DRIVER_ASSIGNED -> driverProgress = 0.18f
      GrabDeliveryStage.ON_THE_WAY -> {
        if (driverProgress < 0.25f) driverProgress = 0.45f
      }
      GrabDeliveryStage.ARRIVED -> driverProgress = 0.98f
      GrabDeliveryStage.DELIVERED -> driverProgress = 1.0f
    }
  }

  val formatKhr: (Int) -> String = { amount ->
    NumberFormat.getNumberInstance(Locale.US).format(amount)
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = if (lang.isKhmer) "តាមដានការដឹកជញ្ជូន" else "Live Grab Delivery",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
              )
              Spacer(modifier = Modifier.width(6.dp))
              // Pulsing Live Dot
              PulsingLiveDot()
            }
            Text(
              text = "Order: ${receipt.orderId}",
              fontSize = 11.sp,
              color = Color(0xFF64748B)
            )
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("grab_tracker_back_btn")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
              tint = Color(0xFF1E293B)
            )
          }
        },
        actions = {
          IconButton(
            onClick = {
              val msg = OrderHistoryManager.buildOrderSummaryMessage(receipt)
              clipboardManager.setText(AnnotatedString(msg))
              Toast.makeText(context, if (lang.isKhmer) "បានចម្លងព័ត៌មានតាមដាន" else "Tracking summary copied", Toast.LENGTH_SHORT).show()
            }
          ) {
            Icon(
              imageVector = Icons.Default.Share,
              contentDescription = "Share",
              tint = Color(0xFF334155)
            )
          }
          IconButton(
            onClick = {
              OrderHistoryManager.callStoreMerchant(context)
            }
          ) {
            Icon(
              imageVector = Icons.Default.HelpOutline,
              contentDescription = "Help",
              tint = Color(0xFF334155)
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
      )
    },
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .background(Color(0xFFF8FAFC))
        .verticalScroll(rememberScrollState())
    ) {

      // 1. Interactive Grab-Style Phnom Penh City Map Canvas
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(290.dp)
          .background(Color(0xFFE5E7EB))
      ) {
        GrabPhnomPenhLiveMap(
          progress = animatedProgress,
          currentStage = currentStage,
          deliveryAddress = receipt.deliveryAddress
        )

        // Top-left: Live Speed & Distance Badge
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = Color.White.copy(alpha = 0.95f),
          shadowElevation = 3.dp,
          modifier = Modifier
            .padding(12.dp)
            .align(Alignment.TopStart)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.Motorcycle,
              contentDescription = null,
              tint = Color(0xFF00B14F), // Grab Green
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = when (currentStage) {
                GrabDeliveryStage.CONFIRMED -> "ហាងកំពុងត្រួតពិនិត្យ"
                GrabDeliveryStage.PACKING -> "កំពុងវេចខ្ចប់នៅដេប៉ូ"
                GrabDeliveryStage.DRIVER_ASSIGNED -> "ទទួលកញ្ចប់រួចរាល់"
                GrabDeliveryStage.ON_THE_WAY -> "ល្បឿន 42 km/h • 1.6 km"
                GrabDeliveryStage.ARRIVED -> "អ្នកដឹកជញ្ជូនបានមកដល់!"
                GrabDeliveryStage.DELIVERED -> "ការដឹកជញ្ជូនបានចប់សព្វគ្រប់"
              },
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            )
          }
        }

        // Top-right: Fast Forward / Demo Step Controls
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = Color.White.copy(alpha = 0.95f),
          shadowElevation = 3.dp,
          modifier = Modifier
            .padding(12.dp)
            .align(Alignment.TopEnd)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            IconButton(
              onClick = {
                // Cycle through stages for testing/demo
                val all = GrabDeliveryStage.values()
                val nextIdx = (currentStage.ordinal + 1) % all.size
                currentStage = all[nextIdx]
              },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(
                imageVector = Icons.Default.FastForward,
                contentDescription = "Next Stage",
                tint = ArdbGreenDark,
                modifier = Modifier.size(18.dp)
              )
            }
            IconButton(
              onClick = { isAutoSimulating = !isAutoSimulating },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(
                imageVector = if (isAutoSimulating) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = "Toggle Simulation",
                tint = if (isAutoSimulating) Color(0xFF00B14F) else Color(0xFF64748B),
                modifier = Modifier.size(18.dp)
              )
            }
          }
        }

        // Bottom-center: Floating ETA Countdown banner
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = Color(0xFF0F172A).copy(alpha = 0.92f),
          modifier = Modifier
            .padding(bottom = 12.dp)
            .align(Alignment.BottomCenter)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.DeliveryDining,
              contentDescription = null,
              tint = Color(0xFF4ADE80),
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (currentStage == GrabDeliveryStage.DELIVERED) {
                if (lang.isKhmer) "ទំនិញបានទទួលជោគជ័យ ✓" else "Order Delivered ✓"
              } else if (currentStage == GrabDeliveryStage.ARRIVED) {
                if (lang.isKhmer) "អ្នកដឹកជញ្ជូនបានមកដល់! 🔔" else "Driver is at your gate! 🔔"
              } else {
                if (lang.isKhmer) {
                  "មកដល់ក្នុងរង្វង់៖ %02d:%02d នាទី".format(minutesRemaining, secondsRemaining)
                } else {
                  "Est. Arrival: %02d:%02d mins".format(minutesRemaining, secondsRemaining)
                }
              },
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
        }
      }

      // 2. Grab-Style Real-Time Status Card & Stepper
      Card(
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = (-12).dp)
      ) {
        Column(modifier = Modifier.padding(16.dp)) {

          // Status Header
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (lang.isKhmer) currentStage.titleKhmer else currentStage.titleEnglish,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenDark
              )
              Text(
                text = if (lang.isKhmer) currentStage.descKhmer else currentStage.descEnglish,
                fontSize = 12.sp,
                color = Color(0xFF64748B),
                modifier = Modifier.padding(top = 2.dp)
              )
            }
            // Certified Safe Green Guarantee Pill
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFFDCFCE7),
              border = BorderStroke(1.dp, Color(0xFF86EFAC)),
              modifier = Modifier.padding(start = 8.dp)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = null,
                  tint = Color(0xFF16A34A),
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "GAP 100%",
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF16A34A)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // 4-Step Visual Progress Stepper
          GrabProgressStepper(currentStage = currentStage)

          Spacer(modifier = Modifier.height(16.dp))
          HorizontalDivider(color = Color(0xFFF1F5F9))
          Spacer(modifier = Modifier.height(14.dp))

          // 3. Authentic Grab Driver Profile Card
          GrabDriverCard(
            driverName = OrderHistoryManager.DRIVER_NAME,
            vehicle = OrderHistoryManager.DRIVER_VEHICLE,
            rating = OrderHistoryManager.DRIVER_RATING,
            trips = OrderHistoryManager.DRIVER_TRIPS,
            onCallClick = { OrderHistoryManager.callDriver(context) },
            onChatClick = { showChatDialog = true }
          )

          Spacer(modifier = Modifier.height(14.dp))
          HorizontalDivider(color = Color(0xFFF1F5F9))
          Spacer(modifier = Modifier.height(14.dp))

          // 4. Delivery Address & Store Hub Details
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFF8FAFC),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              // Origin (Store)
              Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                  shape = CircleShape,
                  color = Color(0xFFE0F2FE),
                  modifier = Modifier.size(24.dp)
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.Default.Storefront,
                      contentDescription = null,
                      tint = Color(0xFF0284C7),
                      modifier = Modifier.size(14.dp)
                    )
                  }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                  Text(
                    text = OrderHistoryManager.STORE_MERCHANT_NAME,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                  )
                  Text(
                    text = "ដេប៉ូបន្លែសុវត្ថិភាពខ្មែរ (Panha Phirum - 013 520 833)",
                    fontSize = 10.5.sp,
                    color = Color(0xFF64748B)
                  )
                }
              }

              Spacer(modifier = Modifier.height(8.dp))
              // Connecting line
              Box(
                modifier = Modifier
                  .padding(start = 11.dp)
                  .width(2.dp)
                  .height(14.dp)
                  .background(Color(0xFFCBD5E1))
              )
              Spacer(modifier = Modifier.height(8.dp))

              // Destination (Customer)
              Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                  shape = CircleShape,
                  color = Color(0xFFDCFCE7),
                  modifier = Modifier.size(24.dp)
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.Default.LocationOn,
                      contentDescription = null,
                      tint = Color(0xFF16A34A),
                      modifier = Modifier.size(14.dp)
                    )
                  }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                  Text(
                    text = receipt.customerName + " (" + receipt.customerPhone + ")",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                  )
                  Text(
                    text = receipt.deliveryAddress,
                    fontSize = 11.sp,
                    color = Color(0xFF475569)
                  )
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // 5. Expandable Order Items & Payment Details Accordion
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier
              .fillMaxWidth()
              .clickable { showOrderItemsDetails = !showOrderItemsDetails }
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = null,
                    tint = ArdbGreenPrimary,
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = if (lang.isKhmer) {
                      "ព័ត៌មានទំនិញ (${receipt.items.sumOf { it.quantity }} មុខ)"
                    } else {
                      "Order Summary (${receipt.items.sumOf { it.quantity }} items)"
                    },
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                  )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "${formatKhr(receipt.totalAmountKhr)} ៛",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = ArdbGreenPrimary
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Icon(
                    imageVector = if (showOrderItemsDetails) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              }

              AnimatedVisibility(visible = showOrderItemsDetails) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                  HorizontalDivider(color = Color(0xFFF1F5F9))
                  Spacer(modifier = Modifier.height(8.dp))

                  receipt.items.forEach { item ->
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                      horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                      Text(
                        text = "${item.product.nameKhmer} (${item.product.unit}) x${item.quantity}",
                        fontSize = 11.5.sp,
                        color = Color(0xFF334155),
                        modifier = Modifier.weight(1f)
                      )
                      Text(
                        text = "${formatKhr(item.product.priceKhr * item.quantity)} ៛",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF0F172A)
                      )
                    }
                  }

                  if (receipt.discountKhr > 0) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                      Text(
                        text = "បញ្ចុះតម្លៃ (${receipt.promoCodeApplied ?: "PROMO"}):",
                        fontSize = 11.5.sp,
                        color = Color(0xFF16A34A),
                        fontWeight = FontWeight.Bold
                      )
                      Text(
                        text = "-${formatKhr(receipt.discountKhr)} ៛",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF16A34A)
                      )
                    }
                  }

                  Spacer(modifier = Modifier.height(8.dp))
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                  ) {
                    Text(
                      text = "វិធីសាស្ត្រទូទាត់៖",
                      fontSize = 11.sp,
                      color = Color(0xFF64748B)
                    )
                    Surface(
                      shape = RoundedCornerShape(6.dp),
                      color = if (receipt.paymentMethod.contains("ABA")) Color(0xFFE0F2FE) else Color(0xFFFEF3C7)
                    ) {
                      Text(
                        text = receipt.paymentMethod,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (receipt.paymentMethod.contains("ABA")) Color(0xFF0284C7) else Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                      )
                    }
                  }
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // 6. Direct Merchant Communication buttons
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            OutlinedButton(
              onClick = { OrderHistoryManager.sendOrderViaTelegram(context, receipt) },
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .weight(1f)
                .height(40.dp)
            ) {
              Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, tint = Color(0xFF0088CC), modifier = Modifier.size(15.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("Telegram ហាង", fontSize = 11.5.sp, color = Color(0xFF0088CC), fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
              onClick = { OrderHistoryManager.callStoreMerchant(context) },
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .weight(1f)
                .height(40.dp)
            ) {
              Icon(Icons.Default.Call, contentDescription = null, tint = ArdbGreenDark, modifier = Modifier.size(15.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("ទូរស័ព្ទហាង", fontSize = 11.5.sp, color = ArdbGreenDark, fontWeight = FontWeight.Bold)
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          Button(
            onClick = onBackClick,
            colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .fillMaxWidth()
              .height(44.dp)
          ) {
            Text(
              text = if (lang.isKhmer) "ត្រឡប់ទៅកាន់ផ្សារបន្លែ" else "Back to Food Market",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold
            )
          }
        }
      }
    }
  }

  // Driver Chat Dialog Sheet
  if (showChatDialog) {
    GrabDriverChatDialog(
      driverName = OrderHistoryManager.DRIVER_NAME,
      messages = chatMessages,
      onSendMessage = { newText ->
        chatMessages.add(
          ChatMessage(
            sender = receipt.customerName,
            isFromDriver = false,
            text = newText,
            time = "10:35"
          )
        )
        // Simulated automatic polite driver response
        chatMessages.add(
          ChatMessage(
            sender = OrderHistoryManager.DRIVER_NAME,
            isFromDriver = true,
            text = when {
              newText.contains("ចាំ") || newText.contains("gate") || newText.contains("មុខ") ->
                "បាទបង! ខ្ញុំជិតដល់មុខផ្ទះហើយ ប្រហែល ៣ នាទីទៀតបង។"
              newText.contains("ទូរស័ព្ទ") || newText.contains("call") ->
                "បាទបង ពេលខ្ញុំទៅដល់ជិតមុខរបង ខ្ញុំនឹងទូរស័ព្ទជូនភ្លាម!"
              newText.contains("ធីប") || newText.contains("tip") ->
                "អរគុណច្រើនណាស់បង! សូមជូនពរសំណាងល្អ និងសុខភាពល្អ!"
              else ->
                "បាទបង ខ្ញុំបានទទួលសារហើយ កំពុងប្រញាប់ដឹកជូនបងដោយសុវត្ថិភាព!"
            },
            time = "10:36"
          )
        )
      },
      onDismiss = { showChatDialog = false }
    )
  }
}

/**
 * Visual 4-Step Progress Stepper
 */
@Composable
fun GrabProgressStepper(currentStage: GrabDeliveryStage) {
  val steps = listOf(
    Pair("ទទួលការកុម្ម៉ង់", Icons.Default.Inventory2),
    Pair("វេចខ្ចប់បន្លែ", Icons.Default.ShoppingBag),
    Pair("កំពុងធ្វើដំណើរ", Icons.Default.DeliveryDining),
    Pair("បានមកដល់", Icons.Default.Home)
  )

  val activeStep = when (currentStage) {
    GrabDeliveryStage.CONFIRMED -> 0
    GrabDeliveryStage.PACKING -> 1
    GrabDeliveryStage.DRIVER_ASSIGNED -> 2
    GrabDeliveryStage.ON_THE_WAY -> 2
    GrabDeliveryStage.ARRIVED -> 3
    GrabDeliveryStage.DELIVERED -> 3
  }

  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    steps.forEachIndexed { index, (label, icon) ->
      val isPassed = index <= activeStep
      val isCurrent = index == activeStep

      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.weight(1f)
      ) {
        Surface(
          shape = CircleShape,
          color = if (isPassed) Color(0xFF00B14F) else Color(0xFFE2E8F0),
          modifier = Modifier.size(if (isCurrent) 36.dp else 28.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = if (isPassed && !isCurrent) Icons.Default.CheckCircle else icon,
              contentDescription = null,
              tint = if (isPassed) Color.White else Color(0xFF94A3B8),
              modifier = Modifier.size(if (isCurrent) 18.dp else 14.dp)
            )
          }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = label,
          fontSize = 9.5.sp,
          fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
          color = if (isCurrent) Color(0xFF00B14F) else Color(0xFF64748B),
          textAlign = TextAlign.Center,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }

      if (index < steps.size - 1) {
        Box(
          modifier = Modifier
            .weight(0.6f)
            .height(3.dp)
            .padding(bottom = 14.dp)
            .background(
              if (index < activeStep) Color(0xFF00B14F) else Color(0xFFE2E8F0),
              shape = RoundedCornerShape(2.dp)
            )
        )
      }
    }
  }
}

/**
 * Authentic Grab Driver Profile Card with Quick Call and Chat Actions
 */
@Composable
fun GrabDriverCard(
  driverName: String,
  vehicle: String,
  rating: String,
  trips: String,
  onCallClick: () -> Unit,
  onChatClick: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = Color(0xFFF1F5F9),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Driver Avatar with Helmet Badge
      Box(modifier = Modifier.size(48.dp)) {
        Surface(
          shape = CircleShape,
          color = Color(0xFF00B14F),
          modifier = Modifier.fillMaxSize()
        ) {
          Box(contentAlignment = Alignment.Center) {
            Text(
              text = "CP",
              fontSize = 18.sp,
              fontWeight = FontWeight.Black,
              color = Color.White
            )
          }
        }
        Surface(
          shape = CircleShape,
          color = Color.White,
          modifier = Modifier
            .size(18.dp)
            .align(Alignment.BottomEnd)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Default.Motorcycle,
              contentDescription = null,
              tint = Color(0xFF00B14F),
              modifier = Modifier.size(12.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      // Driver info
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = driverName,
          fontSize = 13.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A)
        )
        Text(
          text = vehicle,
          fontSize = 11.sp,
          color = Color(0xFF475569)
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.padding(top = 2.dp)
        ) {
          Text(
            text = "⭐ $rating",
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD97706)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = "($trips trips)",
            fontSize = 10.sp,
            color = Color(0xFF64748B)
          )
        }
      }

      // Action Buttons (Call & Chat)
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Surface(
          shape = CircleShape,
          color = Color(0xFF00B14F),
          modifier = Modifier
            .size(38.dp)
            .clickable { onCallClick() }
            .testTag("driver_call_action")
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Default.Call,
              contentDescription = "Call Driver",
              tint = Color.White,
              modifier = Modifier.size(18.dp)
            )
          }
        }

        Surface(
          shape = CircleShape,
          color = Color.White,
          border = BorderStroke(1.dp, Color(0xFF00B14F)),
          modifier = Modifier
            .size(38.dp)
            .clickable { onChatClick() }
            .testTag("driver_chat_action")
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Default.Chat,
              contentDescription = "Chat with Driver",
              tint = Color(0xFF00B14F),
              modifier = Modifier.size(18.dp)
            )
          }
        }
      }
    }
  }
}

/**
 * Interactive Driver Chat Dialog Sheet
 */
@Composable
fun GrabDriverChatDialog(
  driverName: String,
  messages: List<ChatMessage>,
  onSendMessage: (String) -> Unit,
  onDismiss: () -> Unit
) {
  var inputMsg by remember { mutableStateOf("") }
  val listState = rememberLazyListState()
  val scope = rememberCoroutineScope()

  val quickReplies = listOf(
    "ខ្ញុំកំពុងចាំនៅមុខផ្ទះ / Waiting outside",
    "សូមទូរស័ព្ទមកពេលជិតដល់ / Call when arrived",
    "ផ្ញើនៅសន្តិសុខ / Leave with security",
    "ទុកប្រាក់អាប់ជាធីប! / Keep change as tip"
  )

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(max = 520.dp)
    ) {
      Column(modifier = Modifier.fillMaxSize()) {
        // Chat Header
        Surface(
          color = Color(0xFF00B14F),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                shape = CircleShape,
                color = Color.White,
                modifier = Modifier.size(32.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(Icons.Default.Motorcycle, contentDescription = null, tint = Color(0xFF00B14F), modifier = Modifier.size(18.dp))
                }
              }
              Spacer(modifier = Modifier.width(8.dp))
              Column {
                Text(text = driverName, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(text = "Online • Active Delivery", fontSize = 10.5.sp, color = Color.White.copy(alpha = 0.85f))
              }
            }
            IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
              Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
            }
          }
        }

        // Quick Reply Chips
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          quickReplies.take(2).forEach { chip ->
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFFF1F5F9),
              border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
              modifier = Modifier.clickable {
                onSendMessage(chip)
                scope.launch {
                  listState.animateScrollToItem((messages.size).coerceAtLeast(0))
                }
              }
            ) {
              Text(
                text = chip.split(" / ").first(),
                fontSize = 10.5.sp,
                color = Color(0xFF334155),
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }

        HorizontalDivider(color = Color(0xFFF1F5F9))

        // Message List
        LazyColumn(
          state = listState,
          modifier = Modifier
            .weight(1f)
            .padding(horizontal = 12.dp, vertical = 8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          items(messages) { msg ->
            val isDriver = msg.isFromDriver
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = if (isDriver) Arrangement.Start else Arrangement.End
            ) {
              Surface(
                shape = RoundedCornerShape(
                  topStart = 14.dp,
                  topEnd = 14.dp,
                  bottomStart = if (isDriver) 2.dp else 14.dp,
                  bottomEnd = if (isDriver) 14.dp else 2.dp
                ),
                color = if (isDriver) Color(0xFFE2E8F0) else Color(0xFF00B14F),
                modifier = Modifier.widthIn(max = 240.dp)
              ) {
                Column(modifier = Modifier.padding(10.dp)) {
                  Text(
                    text = msg.text,
                    fontSize = 12.sp,
                    color = if (isDriver) Color(0xFF0F172A) else Color.White
                  )
                  Text(
                    text = msg.time,
                    fontSize = 9.5.sp,
                    color = if (isDriver) Color(0xFF64748B) else Color.White.copy(alpha = 0.75f),
                    textAlign = TextAlign.End,
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(top = 2.dp)
                  )
                }
              }
            }
          }
        }

        // Chat Input Box
        Surface(
          color = Color(0xFFF8FAFC),
          border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            OutlinedTextField(
              value = inputMsg,
              onValueChange = { inputMsg = it },
              placeholder = { Text("ផ្ញើសារទៅកាន់អ្នកដឹកជញ្ជូន...", fontSize = 11.5.sp) },
              modifier = Modifier
                .weight(1f)
                .height(44.dp),
              shape = RoundedCornerShape(20.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF00B14F),
                unfocusedBorderColor = Color(0xFFCBD5E1)
              ),
              singleLine = true
            )
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(
              onClick = {
                if (inputMsg.isNotBlank()) {
                  onSendMessage(inputMsg.trim())
                  inputMsg = ""
                  scope.launch {
                    listState.animateScrollToItem((messages.size).coerceAtLeast(0))
                  }
                }
              },
              modifier = Modifier
                .size(40.dp)
                .background(Color(0xFF00B14F), CircleShape)
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Send",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Pulsing Live Green Dot in header
 */
@Composable
fun PulsingLiveDot() {
  val infiniteTransition = rememberInfiniteTransition(label = "live_pulse")
  val alpha by infiniteTransition.animateFloat(
    initialValue = 0.3f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(800, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "alpha"
  )

  Surface(
    shape = RoundedCornerShape(6.dp),
    color = Color(0xFFDCFCE7)
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(7.dp)
          .background(Color(0xFF00B14F).copy(alpha = alpha), CircleShape)
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = "LIVE",
        fontSize = 9.sp,
        fontWeight = FontWeight.Black,
        color = Color(0xFF00B14F)
      )
    }
  }
}

/**
 * Custom Phnom Penh City Map Canvas featuring roads, parks, Tonle Sap curve,
 * Safe Farm Depot pin, Customer Home pin, Grab Green route, and animated delivery scooter
 */
@Composable
fun GrabPhnomPenhLiveMap(
  progress: Float,
  currentStage: GrabDeliveryStage,
  deliveryAddress: String
) {
  val infiniteTransition = rememberInfiniteTransition(label = "radar_pulse")
  val pulseRadius by infiniteTransition.animateFloat(
    initialValue = 10f,
    targetValue = 35f,
    animationSpec = infiniteRepeatable(
      animation = tween(1200, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "pulse_radius"
  )
  val pulseAlpha by infiniteTransition.animateFloat(
    initialValue = 0.8f,
    targetValue = 0.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(1200, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "pulse_alpha"
  )

  Canvas(modifier = Modifier.fillMaxSize()) {
    val w = size.width
    val h = size.height

    // 1. Map Base Canvas (Light Urban Grey)
    drawRect(color = Color(0xFFF1F5F9))

    // 2. Geographic River Curve (Tonle Sap / Mekong Riverside on right side)
    val riverPath = Path().apply {
      moveTo(w * 0.78f, 0f)
      cubicTo(
        w * 0.72f, h * 0.35f,
        w * 0.85f, h * 0.7f,
        w * 0.75f, h
      )
      lineTo(w, h)
      lineTo(w, 0f)
      close()
    }
    drawPath(
      path = riverPath,
      brush = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBAE6FD), Color(0xFF7DD3FC)),
        startX = w * 0.75f,
        endX = w
      )
    )

    // 3. Green Parks (Wat Phnom / Independence Monument park patches)
    drawCircle(
      color = Color(0xFFBBF7D0).copy(alpha = 0.7f),
      center = Offset(w * 0.65f, h * 0.22f),
      radius = 28f
    )
    drawCircle(
      color = Color(0xFFBBF7D0).copy(alpha = 0.7f),
      center = Offset(w * 0.58f, h * 0.62f),
      radius = 34f
    )

    // 4. Secondary Urban Street Grid lines
    val minorRoadColor = Color(0xFFE2E8F0)
    for (i in 1..8) {
      val y = h * (i / 9f)
      drawLine(
        color = minorRoadColor,
        start = Offset(0f, y),
        end = Offset(w * 0.75f, y),
        strokeWidth = 3f
      )
    }
    for (i in 1..7) {
      val x = w * (i / 8f)
      drawLine(
        color = minorRoadColor,
        start = Offset(x, 0f),
        end = Offset(x, h),
        strokeWidth = 3f
      )
    }

    // 5. Major Boulevards (Russian Blvd, Preah Monivong Blvd, Preah Norodom Blvd)
    val majorRoadColor = Color.White
    // Preah Monivong Blvd (Diagonal arterial)
    drawLine(
      color = majorRoadColor,
      start = Offset(w * 0.3f, 0f),
      end = Offset(w * 0.55f, h),
      strokeWidth = 14f,
      cap = StrokeCap.Round
    )
    // Russian Blvd (Horizontal arterial)
    drawLine(
      color = majorRoadColor,
      start = Offset(0f, h * 0.45f),
      end = Offset(w * 0.75f, h * 0.45f),
      strokeWidth = 14f,
      cap = StrokeCap.Round
    )
    // Preah Norodom Blvd
    drawLine(
      color = majorRoadColor,
      start = Offset(w * 0.58f, 0f),
      end = Offset(w * 0.65f, h),
      strokeWidth = 12f,
      cap = StrokeCap.Round
    )

    // 6. Delivery Path Polyline: Safe Khmer Veg Depot -> Customer Home
    // Key Waypoints:
    // P0: Depot (w * 0.18f, h * 0.78f) - St 271 / Boeung Tumpun
    // P1: Monivong Junction (w * 0.38f, h * 0.62f)
    // P2: Russian Blvd Corner (w * 0.45f, h * 0.45f)
    // P3: Norodom Corner (w * 0.58f, h * 0.45f)
    // P4: Customer Home (w * 0.68f, h * 0.32f)
    val points = listOf(
      Offset(w * 0.18f, h * 0.78f),
      Offset(w * 0.38f, h * 0.62f),
      Offset(w * 0.45f, h * 0.45f),
      Offset(w * 0.58f, h * 0.45f),
      Offset(w * 0.68f, h * 0.32f)
    )

    val routePath = Path().apply {
      moveTo(points[0].x, points[0].y)
      for (i in 1 until points.size) {
        lineTo(points[i].x, points[i].y)
      }
    }

    // Shadow route underlay
    drawPath(
      path = routePath,
      color = Color(0x3300B14F),
      style = Stroke(
        width = 14f,
        cap = StrokeCap.Round,
        join = StrokeJoin.Round
      )
    )

    // Active Grab Green Route
    drawPath(
      path = routePath,
      color = Color(0xFF00B14F),
      style = Stroke(
        width = 8f,
        cap = StrokeCap.Round,
        join = StrokeJoin.Round,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 10f), 0f)
      )
    )

    // 7. Depot Marker (Panha Phirum - Safe Khmer Veg)
    val depotPos = points.first()
    drawCircle(
      color = Color(0xFF0284C7).copy(alpha = 0.25f),
      center = depotPos,
      radius = 24f
    )
    drawCircle(
      color = Color(0xFF0284C7),
      center = depotPos,
      radius = 12f
    )
    drawCircle(
      color = Color.White,
      center = depotPos,
      radius = 6f
    )

    // 8. Destination Marker (Customer Home)
    val destPos = points.last()
    drawCircle(
      color = Color(0xFFEF4444).copy(alpha = 0.25f),
      center = destPos,
      radius = 26f
    )
    drawCircle(
      color = Color(0xFFEF4444),
      center = destPos,
      radius = 13f
    )
    drawCircle(
      color = Color.White,
      center = destPos,
      radius = 6f
    )

    // 9. Calculate Animated Driver Position along Waypoints Polyline
    val totalSegments = points.size - 1
    val scaled = (progress * totalSegments).coerceIn(0f, (totalSegments - 0.001f))
    val segIdx = scaled.toInt()
    val segFraction = scaled - segIdx

    val pStart = points[segIdx]
    val pEnd = points[segIdx + 1]
    val driverPos = Offset(
      x = pStart.x + (pEnd.x - pStart.x) * segFraction,
      y = pStart.y + (pEnd.y - pStart.y) * segFraction
    )

    // Heading angle in radians
    val angle = atan2(pEnd.y - pStart.y, pEnd.x - pStart.x)

    // Radar pulsing ring around driver
    drawCircle(
      color = Color(0xFF00B14F).copy(alpha = pulseAlpha),
      center = driverPos,
      radius = pulseRadius
    )

    // Driver Scooter Halo Outer
    drawCircle(
      color = Color.White,
      center = driverPos,
      radius = 17f
    )
    // Driver Scooter Core Grab Green
    drawCircle(
      color = Color(0xFF00B14F),
      center = driverPos,
      radius = 13f
    )
    // Driver Directional Pointer Triangle
    val tipLength = 16f
    val tipPos = Offset(
      x = driverPos.x + tipLength * kotlin.math.cos(angle).toFloat(),
      y = driverPos.y + tipLength * kotlin.math.sin(angle).toFloat()
    )
    drawLine(
      color = Color.White,
      start = driverPos,
      end = tipPos,
      strokeWidth = 4f,
      cap = StrokeCap.Round
    )
  }
}
