package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.example.ui.theme.PriceDownGreen
import com.example.ui.theme.PriceNeutralGray
import com.example.ui.theme.PriceUpRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArdbHomeTopBar(
  onNotificationClick: () -> Unit,
  onSettingsClick: () -> Unit,
  unreadNotifications: Int = 2
) {
  Surface(
    color = ArdbGreenPrimary,
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.weight(1f)
      ) {
        // ARDB Emblem Icon
        Surface(
          shape = CircleShape,
          color = Color.White,
          modifier = Modifier.size(38.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            ArdbBankEmblem(modifier = Modifier.size(28.dp))
          }
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column {
          Text(
            text = "ARDB ដើម្បីក...",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = "ធនាគារអភិវឌ្ឍន៍ជនបទ និងកសិកម្ម",
            fontSize = 11.sp,
            color = Color.White.copy(alpha = 0.85f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Row(verticalAlignment = Alignment.CenterVertically) {
        BadgedBox(
          badge = {
            if (unreadNotifications > 0) {
              Badge(
                containerColor = Color(0xFFFF5252),
                contentColor = Color.White
              ) {
                Text(text = "$unreadNotifications", fontSize = 10.sp)
              }
            }
          }
        ) {
          IconButton(
            onClick = onNotificationClick,
            modifier = Modifier
              .size(38.dp)
              .testTag("notification_button")
          ) {
            Icon(
              imageVector = Icons.Default.Notifications,
              contentDescription = "Notifications",
              tint = Color.White
            )
          }
        }

        Spacer(modifier = Modifier.width(4.dp))

        IconButton(
          onClick = onSettingsClick,
          modifier = Modifier
            .size(38.dp)
            .testTag("settings_button")
        ) {
          Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Settings",
            tint = Color.White
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArdbSubScreenTopBar(
  titleKhmer: String,
  onBackClick: () -> Unit,
  actions: @Composable () -> Unit = {}
) {
  TopAppBar(
    title = {
      Text(
        text = titleKhmer,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = ArdbGreenPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    },
    navigationIcon = {
      IconButton(
        onClick = onBackClick,
        modifier = Modifier.testTag("back_button")
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBack,
          contentDescription = "Back",
          tint = ArdbGreenPrimary
        )
      }
    },
    actions = { actions() },
    colors = TopAppBarDefaults.topAppBarColors(
      containerColor = Color.White,
      titleContentColor = ArdbGreenPrimary
    )
  )
}

/**
 * Custom Khmer Riel Symbol (៛) in double circle matching the ARDB Commodity icon
 */
@Composable
fun RielCurrencyBadge(
  modifier: Modifier = Modifier,
  tintColor: Color = CardBlueIcon,
  badgeSize: Int = 46
) {
  Box(
    modifier = modifier
      .size(badgeSize.dp)
      .clip(CircleShape)
      .border(2.dp, tintColor, CircleShape),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = "៛",
      fontSize = (badgeSize * 0.55).sp,
      fontWeight = FontWeight.Black,
      color = tintColor,
      textAlign = TextAlign.Center
    )
  }
}

/**
 * Shopping Basket with fresh agricultural produce for the Foodstuff Market
 */
@Composable
fun ShoppingBasketFoodBadge(
  modifier: Modifier = Modifier,
  tintColor: Color = CardBlueIcon,
  badgeSize: Int = 46
) {
  Canvas(modifier = modifier.size(badgeSize.dp)) {
    val w = size.width
    val h = size.height

    // Basket Handle (Top arch)
    val handlePath = Path().apply {
      moveTo(w * 0.28f, h * 0.44f)
      cubicTo(w * 0.28f, h * 0.12f, w * 0.72f, h * 0.12f, w * 0.72f, h * 0.44f)
    }
    drawPath(
      handlePath,
      color = tintColor,
      style = Stroke(width = 3.5f)
    )

    // Fresh Produce Top Leaves / Fruit peeking out
    drawCircle(
      color = Color(0xFFE53935), // Tomato / Apple
      radius = w * 0.11f,
      center = Offset(w * 0.40f, h * 0.40f)
    )
    drawCircle(
      color = Color(0xFF43A047), // Fresh leafy produce
      radius = w * 0.12f,
      center = Offset(w * 0.60f, h * 0.38f)
    )

    // Basket Trapezoid Body
    val basketPath = Path().apply {
      moveTo(w * 0.15f, h * 0.44f)
      lineTo(w * 0.85f, h * 0.44f)
      lineTo(w * 0.76f, h * 0.88f)
      quadraticTo(w * 0.75f, h * 0.92f, w * 0.70f, h * 0.92f)
      lineTo(w * 0.30f, h * 0.92f)
      quadraticTo(w * 0.25f, h * 0.92f, w * 0.24f, h * 0.88f)
      close()
    }
    drawPath(basketPath, color = tintColor)

    // Basket Weave Lines
    drawLine(
      color = Color.White.copy(alpha = 0.85f),
      start = Offset(w * 0.20f, h * 0.60f),
      end = Offset(w * 0.80f, h * 0.60f),
      strokeWidth = 2.5f
    )
    drawLine(
      color = Color.White.copy(alpha = 0.85f),
      start = Offset(w * 0.24f, h * 0.76f),
      end = Offset(w * 0.76f, h * 0.76f),
      strokeWidth = 2.5f
    )
    drawLine(
      color = Color.White.copy(alpha = 0.85f),
      start = Offset(w * 0.40f, h * 0.44f),
      end = Offset(w * 0.38f, h * 0.92f),
      strokeWidth = 2.2f
    )
    drawLine(
      color = Color.White.copy(alpha = 0.85f),
      start = Offset(w * 0.60f, h * 0.44f),
      end = Offset(w * 0.62f, h * 0.92f),
      strokeWidth = 2.2f
    )
  }
}


/**
 * Sprouting plant nurtured in hand icon matching ARDB Technical Support icon
 */
@Composable
fun SproutInHandBadge(
  modifier: Modifier = Modifier,
  tintColor: Color = CardGreenIcon,
  badgeSize: Int = 46
) {
  Canvas(
    modifier = modifier.size(badgeSize.dp)
  ) {
    val w = size.width
    val h = size.height

    // Hand curve
    val handPath = Path().apply {
      moveTo(w * 0.15f, h * 0.65f)
      quadraticTo(w * 0.45f, h * 0.85f, w * 0.85f, h * 0.60f)
      lineTo(w * 0.80f, h * 0.52f)
      quadraticTo(w * 0.50f, h * 0.72f, w * 0.22f, h * 0.58f)
      close()
    }
    drawPath(handPath, color = tintColor)

    // Sprout Left Leaf
    val leftLeaf = Path().apply {
      moveTo(w * 0.48f, h * 0.45f)
      cubicTo(w * 0.20f, h * 0.40f, w * 0.25f, h * 0.15f, w * 0.45f, h * 0.22f)
      cubicTo(w * 0.48f, h * 0.30f, w * 0.48f, h * 0.40f, w * 0.48f, h * 0.45f)
      close()
    }
    drawPath(leftLeaf, color = tintColor)

    // Sprout Right Leaf
    val rightLeaf = Path().apply {
      moveTo(w * 0.52f, h * 0.45f)
      cubicTo(w * 0.75f, h * 0.35f, w * 0.80f, h * 0.10f, w * 0.58f, h * 0.18f)
      cubicTo(w * 0.52f, h * 0.28f, w * 0.52f, h * 0.38f, w * 0.52f, h * 0.45f)
      close()
    }
    drawPath(rightLeaf, color = tintColor)

    // Stem
    drawLine(
      color = tintColor,
      start = Offset(w * 0.50f, h * 0.42f),
      end = Offset(w * 0.50f, h * 0.65f),
      strokeWidth = 3.5f
    )
  }
}

/**
 * 4 rounded geometric blocks matching the "Other" card in Screenshot 3
 */
@Composable
fun FourShapesBadge(
  modifier: Modifier = Modifier,
  tintColor: Color = CardAmberIcon,
  badgeSize: Int = 46
) {
  Canvas(modifier = modifier.size(badgeSize.dp)) {
    val w = size.width
    val h = size.height
    val blockSize = w * 0.36f
    val radius = CornerRadius(8f, 8f)

    // Top-Left block
    drawRoundRect(
      color = tintColor,
      topLeft = Offset(w * 0.08f, h * 0.08f),
      size = Size(blockSize, blockSize),
      cornerRadius = radius
    )

    // Top-Right block
    drawRoundRect(
      color = tintColor,
      topLeft = Offset(w * 0.56f, h * 0.08f),
      size = Size(blockSize, blockSize),
      cornerRadius = radius
    )

    // Bottom-Left block
    drawRoundRect(
      color = tintColor,
      topLeft = Offset(w * 0.08f, h * 0.56f),
      size = Size(blockSize, blockSize),
      cornerRadius = radius
    )

    // Bottom-Right Diamond / shape
    val diamondPath = Path().apply {
      moveTo(w * 0.74f, h * 0.56f)
      lineTo(w * 0.92f, h * 0.74f)
      lineTo(w * 0.74f, h * 0.92f)
      lineTo(w * 0.56f, h * 0.74f)
      close()
    }
    drawPath(diamondPath, color = tintColor)
  }
}

/**
 * ARDB Official Bank Emblem
 */
@Composable
fun ArdbBankEmblem(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Outer green circle with golden accents
    drawCircle(
      color = ArdbGreenPrimary,
      radius = w * 0.46f,
      center = Offset(w / 2, h / 2),
      style = Stroke(width = 2.5f)
    )

    // Inner rice sheaves
    val sheafPath = Path().apply {
      moveTo(w * 0.30f, h * 0.75f)
      cubicTo(w * 0.20f, h * 0.40f, w * 0.50f, h * 0.20f, w * 0.50f, h * 0.20f)
      cubicTo(w * 0.50f, h * 0.20f, w * 0.80f, h * 0.40f, w * 0.70f, h * 0.75f)
      close()
    }
    drawPath(sheafPath, color = Color(0xFFC58B12))

    drawCircle(
      color = ArdbGreenPrimary,
      radius = w * 0.22f,
      center = Offset(w / 2, h / 0.52f * 0.5f)
    )
  }
}

/**
 * Large Main Feature Navigation Card matching the visual design in Screenshot 3
 */
@Composable
fun FeatureNavCard(
  titleKhmer: String,
  titleEnglish: String,
  backgroundColor: Color,
  borderColor: Color,
  iconContent: @Composable () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = ""
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .border(1.dp, borderColor, RoundedCornerShape(20.dp))
      .clickable(onClick = onClick)
      .testTag(testTag),
    color = backgroundColor,
    shadowElevation = 0.dp
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 22.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier.size(54.dp),
        contentAlignment = Alignment.Center
      ) {
        iconContent()
      }

      Spacer(modifier = Modifier.width(16.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = titleKhmer,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF23272F),
          lineHeight = 26.sp
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = titleEnglish,
          fontSize = 13.sp,
          fontWeight = FontWeight.SemiBold,
          color = Color(0xFF4A5568),
          letterSpacing = 0.5.sp
        )
      }
    }
  }
}

/**
 * Secondary Category Menu Card matching Screenshot 1 & 4
 */
@Composable
fun SecondaryMenuCard(
  titleKhmer: String,
  subtitleKhmer: String? = null,
  iconContent: @Composable () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = ""
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag(testTag),
    color = Color.White,
    shadowElevation = 0.5.dp
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 18.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier.size(44.dp),
        contentAlignment = Alignment.Center
      ) {
        iconContent()
      }

      Spacer(modifier = Modifier.width(16.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = titleKhmer,
          fontSize = 17.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B),
          lineHeight = 23.sp
        )
        if (!subtitleKhmer.isNullOrEmpty()) {
          Spacer(modifier = Modifier.height(3.dp))
          Text(
            text = subtitleKhmer,
            fontSize = 13.sp,
            color = Color(0xFF64748B)
          )
        }
      }

      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
        contentDescription = "Navigate",
        tint = Color(0xFF94A3B8),
        modifier = Modifier.size(16.dp)
      )
    }
  }
}

@Composable
fun ChangePercentageBadge(
  changePercent: Double,
  modifier: Modifier = Modifier
) {
  val (bgColor, textColor, text) = when {
    changePercent > 0.0 -> Triple(
      Color(0xFFFFF3E0),
      PriceUpRed,
      "+${String.format("%.2f", changePercent)}%"
    )
    changePercent < 0.0 -> Triple(
      Color(0xFFE8F5E9),
      PriceDownGreen,
      "${String.format("%.2f", changePercent)}%"
    )
    else -> Triple(
      Color(0xFFF1F5F9),
      PriceNeutralGray,
      "0.00%"
    )
  }

  Surface(
    shape = RoundedCornerShape(6.dp),
    color = bgColor,
    modifier = modifier
  ) {
    Text(
      text = text,
      color = textColor,
      fontSize = 11.sp,
      fontWeight = FontWeight.Bold,
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
    )
  }
}
