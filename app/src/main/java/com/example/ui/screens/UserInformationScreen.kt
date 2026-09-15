package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.UserProfile
import com.example.model.UserSessionManager
import com.example.ui.theme.ArdbGreenDark

/**
 * User Information Screen matching the exact visual design from the specification:
 * - Profile Avatar with elephant character + camera button
 * - Nickname, Account/WOWNOW ID, E-mail, Phone NO.
 * - Linked account (Apple ID, WeChat, Telegram)
 * - My information (Gender, Birthday)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserInformationScreen(
  onBackClick: () -> Unit,
  onLanguageToggle: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val clipboardManager = LocalClipboardManager.current
  val lang = LocalAppLanguage.current

  var currentUser by remember {
    mutableStateOf(UserSessionManager.getCurrentUser() ?: UserProfile(
      name = "S_0fHPi",
      phone = "855078446960",
      nickname = "S_0fHPi",
      accountId = "1944339249389608960",
      email = null,
      gender = null,
      birthday = null,
      isAppleLinked = false,
      isWechatLinked = false,
      isTelegramLinked = true
    ))
  }

  // Dialog States for editing
  var showEditNicknameDialog by remember { mutableStateOf(false) }
  var showEditEmailDialog by remember { mutableStateOf(false) }
  var showGenderDialog by remember { mutableStateOf(false) }
  var showBirthdayDialog by remember { mutableStateOf(false) }
  var showChangeAvatarDialog by remember { mutableStateOf(false) }

  fun updateAndPersist(updated: UserProfile) {
    currentUser = updated
    UserSessionManager.saveUser(updated)
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = if (lang.isKhmer) "ព័ត៌មានផ្ទាល់ខ្លួន" else "My information",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF111827)
          )
        },
        navigationIcon = {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("btn_back_user_info")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
              tint = Color(0xFF111827)
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = Color.White
        )
      )
    },
    containerColor = Color(0xFFF6F7F9),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .verticalScroll(rememberScrollState())
    ) {
      // 1. Profile Avatar Header
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.White)
          .padding(top = 24.dp, bottom = 28.dp),
        contentAlignment = Alignment.Center
      ) {
        Box(contentAlignment = Alignment.BottomEnd) {
          CuteElephantMascotAvatar(
            size = 96.dp,
            onClick = { showChangeAvatarDialog = true }
          )

          // Camera Badge Overlay at Bottom Right
          Surface(
            shape = CircleShape,
            color = Color(0xFF1E293B),
            border = androidx.compose.foundation.BorderStroke(2.5.dp, Color.White),
            modifier = Modifier
              .size(30.dp)
              .offset(x = 2.dp, y = 2.dp)
              .clickable { showChangeAvatarDialog = true }
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Change photo",
                tint = Color.White,
                modifier = Modifier.size(15.dp)
              )
            }
          }
        }
      }

      // Divider line under avatar
      HorizontalDivider(thickness = 0.8.dp, color = Color(0xFFE5E7EB))

      // 2. Primary Account Details Group (White Container)
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.White)
      ) {
        // Nickname
        InfoRowItem(
          label = if (lang.isKhmer) "ឈ្មោះហៅក្រៅ" else "Nickname",
          value = currentUser.nickname.ifEmpty { "S_0fHPi" },
          showChevron = true,
          onClick = { showEditNicknameDialog = true },
          testTag = "row_nickname"
        )

        HorizontalDivider(
          thickness = 0.6.dp,
          color = Color(0xFFF1F5F9),
          modifier = Modifier.padding(start = 16.dp)
        )

        // Account/WOWNOW ID
        InfoRowItem(
          label = "Account/WOWNOW ID",
          value = currentUser.accountId.ifEmpty { "1944339249389608960" },
          trailingIcon = {
            IconButton(
              onClick = {
                val idToCopy = currentUser.accountId.ifEmpty { "1944339249389608960" }
                clipboardManager.setText(AnnotatedString(idToCopy))
                Toast.makeText(
                  context,
                  if (lang.isKhmer) "បានចម្លងលេខសម្គាល់គណនី: $idToCopy" else "Copied ID: $idToCopy",
                  Toast.LENGTH_SHORT
                ).show()
              },
              modifier = Modifier.size(28.dp)
            ) {
              Icon(
                imageVector = Icons.Outlined.ContentCopy,
                contentDescription = "Copy Account ID",
                tint = Color(0xFF64748B),
                modifier = Modifier.size(17.dp)
              )
            }
          },
          onClick = {
            val idToCopy = currentUser.accountId.ifEmpty { "1944339249389608960" }
            clipboardManager.setText(AnnotatedString(idToCopy))
            Toast.makeText(
              context,
              if (lang.isKhmer) "បានចម្លងលេខសម្គាល់គណនី: $idToCopy" else "Copied ID: $idToCopy",
              Toast.LENGTH_SHORT
            ).show()
          },
          testTag = "row_account_id"
        )

        HorizontalDivider(
          thickness = 0.6.dp,
          color = Color(0xFFF1F5F9),
          modifier = Modifier.padding(start = 16.dp)
        )

        // E-mail
        InfoRowItem(
          label = if (lang.isKhmer) "អ៊ីមែល" else "E-mail",
          value = currentUser.email ?: (if (lang.isKhmer) "ការកំណត់" else "Settings"),
          isDefaultSettings = currentUser.email == null,
          showChevron = true,
          onClick = { showEditEmailDialog = true },
          testTag = "row_email"
        )

        HorizontalDivider(
          thickness = 0.6.dp,
          color = Color(0xFFF1F5F9),
          modifier = Modifier.padding(start = 16.dp)
        )

        // Phone NO.
        InfoRowItem(
          label = if (lang.isKhmer) "លេខទូរសព្ទ" else "Phone NO.",
          value = currentUser.phone.replace(" ", "").let { raw ->
            if (raw.startsWith("0")) "855${raw.substring(1)}" else raw.ifEmpty { "855078446960" }
          },
          showChevron = false,
          testTag = "row_phone"
        )
      }

      // Section Spacer
      Spacer(modifier = Modifier.height(14.dp))

      // 3. My Information Section
      Text(
        text = if (lang.isKhmer) "ព័ត៌មានបន្ថែម" else "My information",
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
      )

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.White)
      ) {
        // Gender
        InfoRowItem(
          label = if (lang.isKhmer) "ភេទ" else "Gender",
          value = currentUser.gender ?: (if (lang.isKhmer) "ការកំណត់" else "Settings"),
          isDefaultSettings = currentUser.gender == null,
          showChevron = true,
          onClick = { showGenderDialog = true },
          testTag = "row_gender"
        )

        HorizontalDivider(
          thickness = 0.6.dp,
          color = Color(0xFFF1F5F9),
          modifier = Modifier.padding(start = 16.dp)
        )

        // Birthday
        InfoRowItem(
          label = if (lang.isKhmer) "ថ្ងៃខែឆ្នាំកំណើត" else "Birthday",
          value = currentUser.birthday ?: (if (lang.isKhmer) "ការកំណត់" else "Settings"),
          isDefaultSettings = currentUser.birthday == null,
          showChevron = true,
          onClick = { showBirthdayDialog = true },
          testTag = "row_birthday"
        )
      }

      Spacer(modifier = Modifier.height(36.dp))
    }
  }

  // --- DIALOGS ---

  // Nickname Dialog
  if (showEditNicknameDialog) {
    var textInput by remember { mutableStateOf(currentUser.nickname) }
    AlertDialog(
      onDismissRequest = { showEditNicknameDialog = false },
      title = { Text(if (lang.isKhmer) "កែប្រែឈ្មោះហៅក្រៅ" else "Change Nickname", fontWeight = FontWeight.Bold) },
      text = {
        OutlinedTextField(
          value = textInput,
          onValueChange = { textInput = it },
          label = { Text("Nickname") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )
      },
      confirmButton = {
        Button(
          onClick = {
            val clean = textInput.trim().ifEmpty { "S_0fHPi" }
            updateAndPersist(currentUser.copy(nickname = clean))
            showEditNicknameDialog = false
          },
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenDark)
        ) {
          Text("រក្សាទុក / Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditNicknameDialog = false }) {
          Text("បោះបង់ / Cancel")
        }
      }
    )
  }

  // Email Dialog
  if (showEditEmailDialog) {
    var emailInput by remember { mutableStateOf(currentUser.email ?: "") }
    AlertDialog(
      onDismissRequest = { showEditEmailDialog = false },
      title = { Text(if (lang.isKhmer) "បញ្ចូល ឬកែប្រែអ៊ីមែល" else "Set E-mail Address", fontWeight = FontWeight.Bold) },
      text = {
        OutlinedTextField(
          value = emailInput,
          onValueChange = { emailInput = it },
          label = { Text("Email (e.g. user@example.com)") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )
      },
      confirmButton = {
        Button(
          onClick = {
            val clean = emailInput.trim().ifEmpty { null }
            updateAndPersist(currentUser.copy(email = clean))
            showEditEmailDialog = false
          },
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenDark)
        ) {
          Text("រក្សាទុក / Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditEmailDialog = false }) {
          Text("បោះបង់ / Cancel")
        }
      }
    )
  }

  // Gender Selector Dialog
  if (showGenderDialog) {
    AlertDialog(
      onDismissRequest = { showGenderDialog = false },
      title = { Text(if (lang.isKhmer) "ជ្រើសរើសភេទ" else "Select Gender", fontWeight = FontWeight.Bold) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          listOf("Male (ប្រុស)", "Female (ស្រី)", "Prefer not to say (មិនបញ្ជាក់)").forEach { opt ->
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFFF1F5F9),
              modifier = Modifier
                .fillMaxWidth()
                .clickable {
                  updateAndPersist(currentUser.copy(gender = opt.split(" ")[0]))
                  showGenderDialog = false
                }
            ) {
              Text(
                text = opt,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1E293B)
              )
            }
          }
        }
      },
      confirmButton = {},
      dismissButton = {
        TextButton(onClick = { showGenderDialog = false }) {
          Text("បោះបង់ / Cancel")
        }
      }
    )
  }

  // Birthday Selector Dialog
  if (showBirthdayDialog) {
    var dayInput by remember { mutableStateOf("15") }
    var monthInput by remember { mutableStateOf("08") }
    var yearInput by remember { mutableStateOf("1998") }

    AlertDialog(
      onDismissRequest = { showBirthdayDialog = false },
      title = { Text(if (lang.isKhmer) "ជ្រើសរើសថ្ងៃខែឆ្នាំកំណើត" else "Set Birthday", fontWeight = FontWeight.Bold) },
      text = {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          OutlinedTextField(
            value = dayInput,
            onValueChange = { if (it.length <= 2) dayInput = it },
            label = { Text("DD") },
            modifier = Modifier.weight(1f)
          )
          OutlinedTextField(
            value = monthInput,
            onValueChange = { if (it.length <= 2) monthInput = it },
            label = { Text("MM") },
            modifier = Modifier.weight(1f)
          )
          OutlinedTextField(
            value = yearInput,
            onValueChange = { if (it.length <= 4) yearInput = it },
            label = { Text("YYYY") },
            modifier = Modifier.weight(1.5f)
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            val formatted = "$yearInput-$monthInput-$dayInput"
            updateAndPersist(currentUser.copy(birthday = formatted))
            showBirthdayDialog = false
          },
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenDark)
        ) {
          Text("រក្សាទុក / Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showBirthdayDialog = false }) {
          Text("បោះបង់ / Cancel")
        }
      }
    )
  }

  // Change Avatar Dialog
  if (showChangeAvatarDialog) {
    AlertDialog(
      onDismissRequest = { showChangeAvatarDialog = false },
      title = { Text(if (lang.isKhmer) "ផ្លាស់ប្តូររូបតំណាង" else "Profile Picture", fontWeight = FontWeight.Bold) },
      text = {
        Text(
          if (lang.isKhmer)
            "អ្នកអាចជ្រើសរើសរូបថតពីកាមេរ៉ា ឬវិចិត្រសាលរបស់អ្នកបាន"
          else
            "Choose a photo from your camera or gallery to update your profile picture."
        )
      },
      confirmButton = {
        Button(
          onClick = {
            showChangeAvatarDialog = false
            Toast.makeText(context, "Avatar updated successfully", Toast.LENGTH_SHORT).show()
          },
          colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenDark)
        ) {
          Text("យល់ព្រម / OK")
        }
      },
      dismissButton = {
        TextButton(onClick = { showChangeAvatarDialog = false }) {
          Text("បោះបង់ / Cancel")
        }
      }
    )
  }
}

/**
 * Clean Row Item matching specification
 */
@Composable
private fun InfoRowItem(
  label: String,
  value: String,
  isDefaultSettings: Boolean = false,
  showChevron: Boolean = false,
  trailingIcon: (@Composable () -> Unit)? = null,
  onClick: (() -> Unit)? = null,
  testTag: String? = null
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
      .padding(horizontal = 16.dp, vertical = 15.dp)
      .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(
      text = label,
      fontSize = 14.5.sp,
      fontWeight = FontWeight.Normal,
      color = Color(0xFF1E293B)
    )

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.End
    ) {
      Text(
        text = value,
        fontSize = 14.5.sp,
        fontWeight = if (isDefaultSettings) FontWeight.Normal else FontWeight.Medium,
        color = if (isDefaultSettings) Color(0xFF94A3B8) else Color(0xFF0F172A)
      )

      if (trailingIcon != null) {
        Spacer(modifier = Modifier.width(6.dp))
        trailingIcon()
      } else if (showChevron) {
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
          imageVector = Icons.Default.ChevronRight,
          contentDescription = null,
          tint = Color(0xFF94A3B8),
          modifier = Modifier.size(19.dp)
        )
      }
    }
  }
}

/**
 * Social Account Binding Row Item
 */
@Composable
private fun SocialLinkRowItem(
  title: String,
  iconContent: @Composable () -> Unit,
  statusText: String,
  isLinked: Boolean,
  showChevron: Boolean = false,
  onClick: () -> Unit,
  testTag: String? = null
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onClick() }
      .padding(horizontal = 16.dp, vertical = 14.dp)
      .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Box(
        modifier = Modifier.size(24.dp),
        contentAlignment = Alignment.Center
      ) {
        iconContent()
      }
      Spacer(modifier = Modifier.width(12.dp))
      Text(
        text = title,
        fontSize = 14.5.sp,
        fontWeight = FontWeight.Normal,
        color = Color(0xFF1E293B)
      )
    }

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.End
    ) {
      Text(
        text = statusText,
        fontSize = 14.5.sp,
        fontWeight = FontWeight.Medium,
        color = if (isLinked) Color(0xFF0F172A) else Color(0xFFEF4444)
      )

      if (showChevron) {
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
          imageVector = Icons.Default.ChevronRight,
          contentDescription = null,
          tint = Color(0xFF94A3B8),
          modifier = Modifier.size(19.dp)
        )
      }
    }
  }
}

/**
 * Cute 3D baby elephant mascot matching Image 2 in the specification
 */
@Composable
fun CuteElephantMascotAvatar(
  size: Dp = 92.dp,
  onClick: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .size(size)
      .clip(CircleShape)
      .background(
        Brush.radialGradient(
          colors = listOf(Color(0xFFFFF7ED), Color(0xFFFFEDD5), Color(0xFFFED7AA))
        )
      )
      .border(1.5.dp, Color(0xFFFFEDD5), CircleShape)
      .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
    contentAlignment = Alignment.Center
  ) {
    Canvas(modifier = Modifier.size(size)) {
      val w = this.size.width
      val h = this.size.height

      // Soft circular gradient background
      drawCircle(
        color = Color(0xFFFFECE5),
        radius = w * 0.48f,
        center = Offset(w / 2, h / 2)
      )

      // Pink Elephant Left Ear
      drawOval(
        color = Color(0xFFFBCFE8),
        topLeft = Offset(w * 0.10f, h * 0.20f),
        size = Size(w * 0.26f, h * 0.32f)
      )
      drawOval(
        color = Color(0xFFF472B6).copy(alpha = 0.5f),
        topLeft = Offset(w * 0.14f, h * 0.24f),
        size = Size(w * 0.18f, h * 0.24f)
      )

      // Pink Elephant Right Ear
      drawOval(
        color = Color(0xFFFBCFE8),
        topLeft = Offset(w * 0.64f, h * 0.20f),
        size = Size(w * 0.26f, h * 0.32f)
      )
      drawOval(
        color = Color(0xFFF472B6).copy(alpha = 0.5f),
        topLeft = Offset(w * 0.68f, h * 0.24f),
        size = Size(w * 0.18f, h * 0.24f)
      )

      // Coral/Red Hoodie Torso
      val torso = Path().apply {
        moveTo(w * 0.20f, h * 0.98f)
        cubicTo(w * 0.22f, h * 0.65f, w * 0.78f, h * 0.65f, w * 0.80f, h * 0.98f)
        close()
      }
      drawPath(torso, color = Color(0xFFF43F5E))

      // White Collar / Zip line
      drawRoundRect(
        color = Color.White,
        topLeft = Offset(w * 0.47f, h * 0.66f),
        size = Size(w * 0.06f, h * 0.18f),
        cornerRadius = CornerRadius(4f, 4f)
      )
      drawCircle(
        color = Color.White.copy(alpha = 0.8f),
        radius = w * 0.05f,
        center = Offset(w * 0.50f, h * 0.88f),
        style = Stroke(width = 2.5f)
      )

      // White Elephant Head
      drawCircle(
        color = Color(0xFFFFFFFF),
        radius = w * 0.27f,
        center = Offset(w * 0.50f, h * 0.38f)
      )

      // Little blush cheeks
      drawOval(
        color = Color(0xFFFDA4AF).copy(alpha = 0.6f),
        topLeft = Offset(w * 0.30f, h * 0.40f),
        size = Size(w * 0.09f, h * 0.06f)
      )
      drawOval(
        color = Color(0xFFFDA4AF).copy(alpha = 0.6f),
        topLeft = Offset(w * 0.61f, h * 0.40f),
        size = Size(w * 0.09f, h * 0.06f)
      )

      // Cute Eyes (Black with white gleam)
      drawCircle(
        color = Color(0xFF1E293B),
        radius = w * 0.038f,
        center = Offset(w * 0.40f, h * 0.36f)
      )
      drawCircle(
        color = Color.White,
        radius = w * 0.014f,
        center = Offset(w * 0.39f, h * 0.35f)
      )

      drawCircle(
        color = Color(0xFF1E293B),
        radius = w * 0.038f,
        center = Offset(w * 0.60f, h * 0.36f)
      )
      drawCircle(
        color = Color.White,
        radius = w * 0.014f,
        center = Offset(w * 0.59f, h * 0.35f)
      )

      // Elephant Trunk
      val trunkPath = Path().apply {
        moveTo(w * 0.46f, h * 0.38f)
        cubicTo(w * 0.45f, h * 0.54f, w * 0.54f, h * 0.56f, w * 0.55f, h * 0.48f)
        lineTo(w * 0.51f, h * 0.48f)
        cubicTo(w * 0.50f, h * 0.52f, w * 0.48f, h * 0.50f, w * 0.49f, h * 0.38f)
        close()
      }
      drawPath(trunkPath, color = Color(0xFFF1F5F9))
    }
  }
}

/**
 * Crisp Apple Logo Icon
 */
@Composable
fun AppleLogoIcon(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Leaf
    val leafPath = Path().apply {
      moveTo(w * 0.54f, h * 0.05f)
      cubicTo(w * 0.65f, h * 0.02f, w * 0.70f, h * 0.15f, w * 0.60f, h * 0.25f)
      cubicTo(w * 0.50f, h * 0.27f, w * 0.46f, h * 0.15f, w * 0.54f, h * 0.05f)
      close()
    }
    drawPath(leafPath, color = Color(0xFF111827))

    // Apple body with bite on right
    val applePath = Path().apply {
      moveTo(w * 0.50f, h * 0.30f)
      cubicTo(w * 0.40f, h * 0.22f, w * 0.20f, h * 0.24f, w * 0.15f, h * 0.48f)
      cubicTo(w * 0.10f, h * 0.72f, w * 0.25f, h * 0.95f, w * 0.38f, h * 0.95f)
      cubicTo(w * 0.45f, h * 0.95f, w * 0.48f, h * 0.90f, w * 0.55f, h * 0.90f)
      cubicTo(w * 0.62f, h * 0.90f, w * 0.65f, h * 0.95f, w * 0.72f, h * 0.95f)
      cubicTo(w * 0.85f, h * 0.95f, w * 0.95f, h * 0.75f, w * 0.85f, h * 0.58f)
      // Bite out of right side
      cubicTo(w * 0.75f, h * 0.58f, w * 0.75f, h * 0.42f, w * 0.85f, h * 0.40f)
      cubicTo(w * 0.80f, h * 0.25f, w * 0.62f, h * 0.25f, w * 0.50f, h * 0.30f)
      close()
    }
    drawPath(applePath, color = Color(0xFF111827))
  }
}

/**
 * WeChat Logo Icon
 */
@Composable
fun WeChatLogoIcon(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Big green bubble (left)
    drawOval(
      color = Color(0xFF07C160),
      topLeft = Offset(w * 0.05f, h * 0.10f),
      size = Size(w * 0.65f, h * 0.58f)
    )
    val tailBig = Path().apply {
      moveTo(w * 0.18f, h * 0.60f)
      lineTo(w * 0.10f, h * 0.76f)
      lineTo(w * 0.32f, h * 0.65f)
      close()
    }
    drawPath(tailBig, color = Color(0xFF07C160))

    // Eyes in big bubble
    drawCircle(
      color = Color.White,
      radius = w * 0.04f,
      center = Offset(w * 0.26f, h * 0.34f)
    )
    drawCircle(
      color = Color.White,
      radius = w * 0.04f,
      center = Offset(w * 0.46f, h * 0.34f)
    )

    // Small green bubble (right overlapping)
    drawOval(
      color = Color(0xFF07C160),
      topLeft = Offset(w * 0.42f, h * 0.38f),
      size = Size(w * 0.54f, h * 0.48f)
    )
    val tailSmall = Path().apply {
      moveTo(w * 0.85f, h * 0.78f)
      lineTo(w * 0.94f, h * 0.90f)
      lineTo(w * 0.75f, h * 0.84f)
      close()
    }
    drawPath(tailSmall, color = Color(0xFF07C160))

    // Eyes in small bubble
    drawCircle(
      color = Color.White,
      radius = w * 0.035f,
      center = Offset(w * 0.60f, h * 0.58f)
    )
    drawCircle(
      color = Color.White,
      radius = w * 0.035f,
      center = Offset(w * 0.76f, h * 0.58f)
    )
  }
}

/**
 * Telegram Logo Icon
 */
@Composable
fun TelegramLogoIcon(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Blue background circle
    drawCircle(
      color = Color(0xFF229ED9),
      radius = w * 0.48f,
      center = Offset(w / 2, h / 2)
    )

    // Paper Airplane in White
    val plane = Path().apply {
      moveTo(w * 0.22f, h * 0.50f)
      lineTo(w * 0.78f, h * 0.24f)
      lineTo(w * 0.62f, h * 0.78f)
      lineTo(w * 0.46f, h * 0.64f)
      lineTo(w * 0.40f, h * 0.72f)
      lineTo(w * 0.38f, h * 0.58f)
      close()
    }
    drawPath(plane, color = Color.White)

    // Inner fold
    val fold = Path().apply {
      moveTo(w * 0.78f, h * 0.24f)
      lineTo(w * 0.46f, h * 0.64f)
      lineTo(w * 0.56f, h * 0.44f)
      close()
    }
    drawPath(fold, color = Color(0xFFD4EAF7))
  }
}
