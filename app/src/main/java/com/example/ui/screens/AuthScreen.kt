package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.UserProfile
import com.example.model.UserSessionManager
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.SafeKhmerVegLogo
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary

@Composable
fun AuthScreen(
  onAuthenticated: (UserProfile) -> Unit,
  onLanguageToggle: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val keyboardController = LocalSoftwareKeyboardController.current

  // 0 = Old Users Login, 1 = New Users Register
  var selectedTab by remember { mutableIntStateOf(0) }

  // Form states
  var fullName by remember { mutableStateOf("") }
  var phone by remember { mutableStateOf("012 345 678") }
  var pinCode by remember { mutableStateOf("") }
  var confirmPinCode by remember { mutableStateOf("") }
  var address by remember { mutableStateOf("ភ្នំពេញ (រាជធានី)") }
  var pinVisible by remember { mutableStateOf(false) }

  var errorMessage by remember { mutableStateOf<String?>(null) }
  var successMessage by remember { mutableStateOf<String?>(null) }
  val scrollState = rememberScrollState()

  // Available saved / demo accounts for quick one-tap sign in for old users
  var savedAccounts by remember { mutableStateOf(UserSessionManager.getAllAccounts()) }

  // Refresh saved accounts list whenever tab changes
  LaunchedEffect(selectedTab) {
    savedAccounts = UserSessionManager.getAllAccounts()
    errorMessage = null
    successMessage = null
  }

  fun handleLogin() {
    keyboardController?.hide()
    val cleanPhone = phone.trim()
    val cleanPin = pinCode.trim()

    if (cleanPhone.length < 8) {
      errorMessage = if (lang.isKhmer)
        "សូមបញ្ចូលលេខទូរស័ព្ទឱ្យបានត្រឹមត្រូវ (យ៉ាងតិច ៨ ខ្ទង់)"
      else
        "Please enter a valid phone number (at least 8 digits)"
      return
    }

    if (cleanPin.length < 4) {
      errorMessage = if (lang.isKhmer)
        "សូមបញ្ចូលលេខកូដ PIN យ៉ាងតិច ៤ ខ្ទង់ (PIN លំនាំដើម: 1234)"
      else
        "Please enter at least 4 digits for PIN code (Default App PIN: 1234)"
      return
    }

    val result = UserSessionManager.authenticateWithPin(cleanPhone, cleanPin)
    result.onSuccess { user ->
      onAuthenticated(user)
    }.onFailure { err ->
      errorMessage = if (err.message == "PIN_INCORRECT") {
        if (lang.isKhmer)
          "លេខកូដសម្ងាត់ PIN មិនត្រឹមត្រូវទេ! (អ្នកអាចប្រើ PIN កម្មវិធីលំនាំដើម: 1234)"
        else
          "Incorrect PIN code! (You can use the default App PIN: 1234)"
      } else {
        if (lang.isKhmer)
          "រកមិនឃើញគណនីនេះទេ! សូមពិនិត្យលេខទូរស័ព្ទ ឬចុះឈ្មោះគណនីថ្មី (ឬប្រើ PIN លំនាំដើម: 1234)"
        else
          "Account not found! Please check phone, register a new account, or use default PIN: 1234"
      }
    }
  }

  fun handleRegister() {
    keyboardController?.hide()
    val cleanName = fullName.trim()
    val cleanPhone = phone.trim()
    val cleanPin = pinCode.trim()
    val cleanConfirm = confirmPinCode.trim()

    if (cleanName.isBlank()) {
      errorMessage = if (lang.isKhmer) "សូមបញ្ចូលឈ្មោះពេញរបស់អ្នក" else "Please enter your full name"
      return
    }

    if (cleanPhone.length < 8) {
      errorMessage = if (lang.isKhmer)
        "សូមបញ្ចូលលេខទូរស័ព្ទឱ្យបានត្រឹមត្រូវ (យ៉ាងតិច ៨ ខ្ទង់)"
      else
        "Please enter a valid phone number (at least 8 digits)"
      return
    }

    if (cleanPin.length < 4) {
      errorMessage = if (lang.isKhmer)
        "លេខកូដសម្ងាត់ PIN ត្រូវមានយ៉ាងតិច ៤ ខ្ទង់"
      else
        "PIN code must be at least 4 digits"
      return
    }

    if (cleanPin != cleanConfirm) {
      errorMessage = if (lang.isKhmer)
        "លេខកូដ PIN ផ្ទៀងផ្ទាត់មិនត្រូវគ្នាទេ"
      else
        "Confirm PIN does not match"
      return
    }

    val newUser = UserProfile(
      name = cleanName,
      phone = cleanPhone,
      pin = cleanPin,
      address = if (address.isBlank()) "ភ្នំពេញ (រាជធានី)" else address.trim(),
      role = if (lang.isKhmer) "អតិថិជនថ្មី" else "New Member"
    )

    UserSessionManager.registerNewUser(newUser)
    successMessage = if (lang.isKhmer) "ចុះឈ្មោះជោគជ័យ! កំពុងចូលកម្មវិធី..." else "Registered successfully! Signing in..."
    onAuthenticated(newUser)
  }

  fun handleGuestContinue() {
    keyboardController?.hide()
    val guestUser = UserProfile(
      name = if (lang.isKhmer) "ភ្ញៀវទូទៅ" else "Guest Customer",
      phone = "012 345 678",
      pin = "1234"
    )
    UserSessionManager.saveUser(guestUser)
    onAuthenticated(guestUser)
  }

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(
            Color(0xFF0D3B2E),
            Color(0xFF064E3B),
            Color(0xFF022C22)
          )
        )
      )
  ) {
    // Top Language toggle
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .padding(horizontal = 20.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.End
    ) {
      LanguageTogglePill(
        currentLanguage = lang,
        onLanguageChange = onLanguageToggle,
        modifier = Modifier.testTag("auth_language_toggle")
      )
    }

    Column(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(scrollState)
        .imePadding()
        .padding(horizontal = 20.dp, vertical = 32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      // Branding Header
      Surface(
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 8.dp,
        modifier = Modifier.size(76.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          SafeKhmerVegLogo(modifier = Modifier.size(68.dp))
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = if (lang.isKhmer) "កសិផលសុវត្ថិភាពខ្មែរ" else "Safe Khmer Produce",
        color = Color.White,
        fontSize = 22.sp,
        fontWeight = FontWeight.ExtraBold,
        textAlign = TextAlign.Center
      )

      Text(
        text = if (lang.isKhmer) "ធនាគារអភិវឌ្ឍន៍ជនបទ និងកសិកម្ម (ARDB)" else "Agricultural & Rural Development Bank",
        color = Color(0xFFA7F3D0),
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(16.dp))

      // SMS Not Available / App PIN Explanation Banner
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("auth_sms_notice_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7).copy(alpha = 0.95f))
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.Top
        ) {
          Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = Color(0xFFB45309),
            modifier = Modifier
              .size(20.dp)
              .padding(top = 2.dp)
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = if (lang.isKhmer)
                "ប្រព័ន្ធផ្ទៀងផ្ទាត់ដោយលេខកូដសម្ងាត់ PIN"
              else
                "Sign In via App PIN Code",
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF92400E)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = if (lang.isKhmer)
                "ដោយសារប្រព័ន្ធមិនទាន់អាចផ្ញើសារ SMS (OTP) បាននៅឡើយ សូមប្រើប្រាស់លេខកូដសម្ងាត់ PIN នៃកម្មវិធី (PIN លំនាំដើម: 1234) ឬ PIN គណនីរបស់អ្នកដើម្បីចូលប្រើប្រាស់។"
              else
                "Since SMS OTP is not currently available, please use the App PIN Code (Default App PIN: 1234) or your registered account PIN to sign in.",
              fontSize = 11.sp,
              lineHeight = 15.sp,
              color = Color(0xFF78350F)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Card Container for Sign In / Register
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("auth_card"),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 12.dp
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
        ) {
          // Tab Selection: Old Users (Sign In) vs New Users (Register)
          TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color(0xFFF1F5F9),
            modifier = Modifier
              .clip(RoundedCornerShape(14.dp))
              .height(44.dp),
            indicator = { tabPositions ->
              Box(
                Modifier
                  .tabIndicatorOffset(tabPositions[selectedTab])
                  .fillMaxSize()
                  .background(ArdbGreenPrimary, RoundedCornerShape(12.dp))
              )
            },
            divider = {}
          ) {
            Tab(
              selected = selectedTab == 0,
              onClick = {
                selectedTab = 0
                errorMessage = null
              },
              modifier = Modifier.testTag("tab_login")
            ) {
              Text(
                text = if (lang.isKhmer) "ចូលគណនី (អ្នកចាស់)" else "Sign In (Old Users)",
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = if (selectedTab == 0) Color.White else Color(0xFF64748B)
              )
            }
            Tab(
              selected = selectedTab == 1,
              onClick = {
                selectedTab = 1
                errorMessage = null
              },
              modifier = Modifier.testTag("tab_register")
            ) {
              Text(
                text = if (lang.isKhmer) "ចុះឈ្មោះ (អ្នកថ្មី)" else "Register (New Users)",
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = if (selectedTab == 1) Color.White else Color(0xFF64748B)
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Error message banner
          AnimatedVisibility(visible = errorMessage != null) {
            errorMessage?.let { error ->
              Surface(
                color = Color(0xFFFEF2F2),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(bottom = 12.dp)
              ) {
                Row(
                  modifier = Modifier.padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.ErrorOutline,
                    contentDescription = null,
                    tint = Color(0xFFDC2626),
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = error,
                    color = Color(0xFFDC2626),
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    fontWeight = FontWeight.Medium
                  )
                }
              }
            }
          }

          // Success message banner
          AnimatedVisibility(visible = successMessage != null) {
            successMessage?.let { success ->
              Surface(
                color = Color(0xFFF0FDF4),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(bottom = 12.dp)
              ) {
                Row(
                  modifier = Modifier.padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = ArdbGreenDark,
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = success,
                    color = ArdbGreenDark,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    fontWeight = FontWeight.Medium
                  )
                }
              }
            }
          }

          // TAB 0: OLD USERS SIGN IN
          if (selectedTab == 0) {
            // Phone Number Input
            OutlinedTextField(
              value = phone,
              onValueChange = {
                phone = it
                errorMessage = null
              },
              label = { Text(if (lang.isKhmer) "លេខទូរស័ព្ទគណនី" else "Account Phone Number", fontSize = 12.sp) },
              placeholder = { Text("012 345 678", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Phone,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
              ),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_phone_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // App PIN Code Input
            OutlinedTextField(
              value = pinCode,
              onValueChange = {
                if (it.length <= 6) {
                  pinCode = it
                  errorMessage = null
                }
              },
              label = { Text(if (lang.isKhmer) "លេខកូដសម្ងាត់ PIN កម្មវិធី (៤-៦ ខ្ទង់)" else "App PIN Code (4–6 digits)", fontSize = 12.sp) },
              placeholder = { Text("1234", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Lock,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              trailingIcon = {
                IconButton(onClick = { pinVisible = !pinVisible }) {
                  Icon(
                    imageVector = if (pinVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = "Toggle PIN visibility",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(18.dp)
                  )
                }
              },
              visualTransformation = if (pinVisible) VisualTransformation.None else PasswordVisualTransformation(),
              keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done
              ),
              keyboardActions = KeyboardActions(
                onDone = { handleLogin() }
              ),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_pin_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            // Quick Fill Default App PIN Button
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFEFF6FF),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE)),
                modifier = Modifier.clickable {
                  pinCode = "1234"
                  errorMessage = null
                }
              ) {
                Text(
                  text = if (lang.isKhmer) "⚡ បំពេញ PIN លំនាំដើម: 1234" else "⚡ Fill Default PIN: 1234",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1D4ED8),
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }

              TextButton(
                onClick = {
                  pinCode = "1234"
                  errorMessage = null
                },
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
              ) {
                Text(
                  text = if (lang.isKhmer) "ភ្លេច PIN?" else "Forgot PIN?",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = ArdbGreenPrimary
                )
              }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Submit Button: Login
            Button(
              onClick = { handleLogin() },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("auth_submit_button"),
              colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
              shape = RoundedCornerShape(14.dp)
            ) {
              Text(
                text = if (lang.isKhmer) "ចូលកម្មវិធីដោយប្រើ PIN" else "Sign In with PIN",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }

          // TAB 1: NEW USERS REGISTER
          if (selectedTab == 1) {
            Text(
              text = if (lang.isKhmer) "បង្កើតគណនីថ្មី និងកំណត់លេខកូដសម្ងាត់ PIN:" else "Create New Account & Set App PIN:",
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              color = Color(0xFF475569)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Full Name Input
            OutlinedTextField(
              value = fullName,
              onValueChange = {
                fullName = it
                errorMessage = null
              },
              label = { Text(if (lang.isKhmer) "ឈ្មោះពេញ" else "Full Name", fontSize = 12.sp) },
              placeholder = { Text("Panha Phirum", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Person,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_name_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Phone Number Input
            OutlinedTextField(
              value = phone,
              onValueChange = {
                phone = it
                errorMessage = null
              },
              label = { Text(if (lang.isKhmer) "លេខទូរស័ព្ទ" else "Phone Number", fontSize = 12.sp) },
              placeholder = { Text("012 345 678", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Phone,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
              ),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_phone_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Address / Province Input
            OutlinedTextField(
              value = address,
              onValueChange = {
                address = it
                errorMessage = null
              },
              label = { Text(if (lang.isKhmer) "រាជធានី / ខេត្ត / ទីតាំង" else "City / Province / Location", fontSize = 12.sp) },
              placeholder = { Text("ភ្នំពេញ (រាជធានី)", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.LocationOn,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_address_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Create App PIN Input
            OutlinedTextField(
              value = pinCode,
              onValueChange = {
                if (it.length <= 6) {
                  pinCode = it
                  errorMessage = null
                }
              },
              label = { Text(if (lang.isKhmer) "បង្កើតលេខកូដសម្ងាត់ PIN កម្មវិធី (៤-៦ ខ្ទង់)" else "Create App PIN Code (4–6 digits)", fontSize = 12.sp) },
              placeholder = { Text("1234", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Lock,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              trailingIcon = {
                IconButton(onClick = { pinVisible = !pinVisible }) {
                  Icon(
                    imageVector = if (pinVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = "Toggle PIN visibility",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(18.dp)
                  )
                }
              },
              visualTransformation = if (pinVisible) VisualTransformation.None else PasswordVisualTransformation(),
              keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Next
              ),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_pin_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Confirm App PIN Input
            OutlinedTextField(
              value = confirmPinCode,
              onValueChange = {
                if (it.length <= 6) {
                  confirmPinCode = it
                  errorMessage = null
                }
              },
              label = { Text(if (lang.isKhmer) "ផ្ទៀងផ្ទាត់លេខកូដសម្ងាត់ PIN" else "Confirm App PIN Code", fontSize = 12.sp) },
              placeholder = { Text("1234", fontSize = 12.sp) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Lock,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(18.dp)
                )
              },
              visualTransformation = if (pinVisible) VisualTransformation.None else PasswordVisualTransformation(),
              keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done
              ),
              keyboardActions = KeyboardActions(
                onDone = { handleRegister() }
              ),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("auth_confirm_pin_input"),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ArdbGreenPrimary,
                unfocusedBorderColor = Color(0xFFCBD5E1)
              )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Helpful helper note
            Text(
              text = if (lang.isKhmer)
                "💡 លេខកូដ PIN នេះនឹងត្រូវប្រើប្រាស់ដើម្បីចូលគណនីរបស់អ្នកនៅពេលក្រោយជំនួសការផ្ញើសារ SMS (OTP)។"
              else
                "💡 This PIN code will be used to log in to your account anytime without needing SMS verification.",
              fontSize = 11.sp,
              color = Color(0xFF64748B),
              lineHeight = 15.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Submit Button: Register
            Button(
              onClick = { handleRegister() },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("auth_register_button"),
              colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
              shape = RoundedCornerShape(14.dp)
            ) {
              Text(
                text = if (lang.isKhmer) "បង្កើតគណនី និងចូលប្រើប្រាស់" else "Register & Sign In",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          // Continue as Guest button
          TextButton(
            onClick = { handleGuestContinue() },
            modifier = Modifier
              .fillMaxWidth()
              .testTag("auth_guest_button")
          ) {
            Text(
              text = if (lang.isKhmer) "បន្តជាភ្ញៀវ (រំលងការចុះឈ្មោះ) →" else "Continue as Guest (Skip for now) →",
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              color = Color(0xFF475569)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Footer note
      Text(
        text = if (lang.isKhmer) "គាំទ្រដោយធនាគារ ARDB ដើម្បីកសិករ និងអ្នកប្រើប្រាស់កម្ពុជា"
        else "Supported by ARDB Bank for Cambodian farmers and consumers",
        fontSize = 11.sp,
        color = Color(0xFFA7F3D0).copy(alpha = 0.85f),
        textAlign = TextAlign.Center
      )
    }
  }
}

