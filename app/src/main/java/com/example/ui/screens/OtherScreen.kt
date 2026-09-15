package com.example.ui.screens

import android.content.Context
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.components.FourShapesBadge
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardAmberBg
import com.example.ui.theme.CardAmberBorder
import com.example.ui.theme.CardAmberIcon

private const val FACEBOOK_PAGE_WEB_URL = "https://www.facebook.com/SafeKhmerVegetable"
private const val FACEBOOK_PAGE_ID_OR_NAME = "SafeKhmerVegetable"

private const val INSTAGRAM_PROFILE_WEB_URL = "https://www.instagram.com/seyloseylo"
private const val INSTAGRAM_USERNAME = "seyloseylo"

private const val GOOGLE_MAPS_LOCATION_URL = "https://share.google/43DpF12qzBpgf3U7K"

/**
 * Page 3 Replacement: Contact Us & Social Links
 * Dedicated to បន្លែខ្មែរសុវត្ថិភាព (Safe Khmer Vegetable)
 */
@Composable
fun OtherScreen(
  onBackClick: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val context = LocalContext.current
  val clipboardManager = LocalClipboardManager.current
  val scrollState = rememberScrollState()

  var copiedItem by remember { mutableStateOf<String?>(null) }

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "ទំនាក់ទំនង និងបណ្តាញសង្គម",
        titleEnglish = "Contact & Social Links",
        onBackClick = onBackClick,
        onLanguageToggle = onLanguageToggle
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

      // Hero Brand Badge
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

      // Brand Title
      Text(
        text = "បន្លែខ្មែរសុវត្ថិភាព",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = ArdbGreenDark
      )

      Text(
        text = "SAFE KHMER VEGETABLE",
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF166534),
        letterSpacing = 1.2.sp
      )

      Spacer(modifier = Modifier.height(4.dp))

      Surface(
        color = Color(0xFFE0F2FE),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Verified,
            contentDescription = "Verified",
            tint = Color(0xFF0284C7),
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "ទំព័រផ្លូវការ និងបណ្តាញសង្គមតំណភ្ជាប់ផ្ទាល់ (Official Channels)",
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF0369A1)
          )
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Content Column
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Section Header
        Text(
          text = "បណ្តាញសង្គមផ្លូវការ (Social Media Channels)",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )

        // CARD 1: Facebook Page Card
        SocialLinkCard(
          platformName = "Facebook",
          platformAccountKh = "បន្លែខ្មែរសុវត្ថិភាព",
          platformAccountEn = "Safe Khmer Vegetable",
          urlDisplay = "facebook.com/SafeKhmerVegetable",
          themeColor = Color(0xFF1877F2),
          headerBgGradient = Brush.horizontalGradient(
            listOf(Color(0xFF1877F2), Color(0xFF2563EB))
          ),
          onOpenInApp = {
            launchFacebookPage(
              context = context,
              pageWebUrl = FACEBOOK_PAGE_WEB_URL,
              pageIdOrName = FACEBOOK_PAGE_ID_OR_NAME
            )
          },
          onCopyLink = {
            clipboardManager.setText(AnnotatedString(FACEBOOK_PAGE_WEB_URL))
            copiedItem = "Facebook"
            Toast.makeText(context, "បានចម្លងតំណភ្ជាប់ Facebook!", Toast.LENGTH_SHORT).show()
          },
          onShareLink = {
            shareText(
              context = context,
              title = "Safe Khmer Vegetable on Facebook",
              text = "សូមចូលរួមតាមដានទំព័រ Facebook បន្លែខ្មែរសុវត្ថិភាព (Safe Khmer Vegetable): $FACEBOOK_PAGE_WEB_URL"
            )
          },
          isCopied = copiedItem == "Facebook",
          testTag = "card_facebook_channel"
        )

        // CARD 2: Instagram Profile Card
        SocialLinkCard(
          platformName = "Instagram",
          platformAccountKh = "@seyloseylo",
          platformAccountEn = "Safe Khmer Vegetable Official",
          urlDisplay = "instagram.com/seyloseylo",
          themeColor = Color(0xFFE1306C),
          headerBgGradient = Brush.horizontalGradient(
            listOf(Color(0xFF833AB4), Color(0xFFFD1D1D), Color(0xFFF77737))
          ),
          onOpenInApp = {
            launchInstagramProfile(
              context = context,
              profileWebUrl = INSTAGRAM_PROFILE_WEB_URL,
              username = INSTAGRAM_USERNAME
            )
          },
          onCopyLink = {
            clipboardManager.setText(AnnotatedString(INSTAGRAM_PROFILE_WEB_URL))
            copiedItem = "Instagram"
            Toast.makeText(context, "បានចម្លងតំណភ្ជាប់ Instagram!", Toast.LENGTH_SHORT).show()
          },
          onShareLink = {
            shareText(
              context = context,
              title = "Safe Khmer Vegetable on Instagram",
              text = "សូមតាមដាន Instagram របស់បន្លែខ្មែរសុវត្ថិភាព: @seyloseylo $INSTAGRAM_PROFILE_WEB_URL"
            )
          },
          isCopied = copiedItem == "Instagram",
          testTag = "card_instagram_channel"
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Direct Inquiries & Hotline
        Text(
          text = "ការបញ្ជាទិញ និងទំនាក់ទំនងផ្ទាល់ (Inquiries & Orders)",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )

        // Contact Hotline Banner
        Card(
          modifier = Modifier.fillMaxWidth(),
          colors = CardDefaults.cardColors(containerColor = ArdbGreenContainer),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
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
                  text = "សេវាកម្មអតិថិជន និងការបញ្ជាទិញ",
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Bold,
                  color = ArdbGreenDark
                )
                Text(
                  text = "096 723 4566",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B)
                )
              }

              Button(
                onClick = {
                  val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0967234566"))
                  context.startActivity(callIntent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
                shape = RoundedCornerShape(8.dp)
              ) {
                Text("ហៅចេញ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
              }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFD7ECD9))
            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = ArdbGreenDark,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "ដឹកជញ្ជូនរហ័សដល់គេហដ្ឋានក្នុងរាជធានីភ្នំពេញ និងបណ្តាខេត្ត",
                fontSize = 12.sp,
                color = ArdbGreenDark,
                fontWeight = FontWeight.Medium
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Store Location on Google Maps Header
        Text(
          text = "ទីតាំងហាងផ្ទាល់ (Store Location on Map)",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )

        // CARD 3: Google Maps Location Card
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .testTag("card_google_maps_location"),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            // Header Ribbon
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .background(
                  Brush.horizontalGradient(
                    listOf(Color(0xFF0F9D58), Color(0xFF34A853), Color(0xFF4285F4))
                  )
                )
                .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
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
                      Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Google Maps",
                        tint = Color(0xFFEA4335),
                        modifier = Modifier.size(20.dp)
                      )
                    }
                  }
                  Spacer(modifier = Modifier.width(10.dp))
                  Column {
                    Text(
                      text = "Google Maps",
                      fontSize = 15.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White
                    )
                    Text(
                      text = "Store Pin & Directions",
                      fontSize = 11.sp,
                      color = Color.White.copy(alpha = 0.9f)
                    )
                  }
                }

                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = Color.White.copy(alpha = 0.25f)
                ) {
                  Text(
                    text = "បើកផែនទី",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }
              }
            }

            // Body Details
            Column(modifier = Modifier.padding(16.dp)) {
              Text(
                text = "ទីតាំងហាង បន្លែខ្មែរសុវត្ថិភាព",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B)
              )

              Text(
                text = "Safe Khmer Vegetable Store & Pick-Up Point",
                fontSize = 13.sp,
                color = Color(0xFF64748B),
                fontWeight = FontWeight.Medium
              )

              Spacer(modifier = Modifier.height(10.dp))

              // Clickable URL Row
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFFF8FAFC))
                  .clickable { launchGoogleMapsLocation(context, GOOGLE_MAPS_LOCATION_URL) }
                  .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.OpenInNew,
                  contentDescription = null,
                  tint = Color(0xFF0F9D58),
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "share.google/43DpF12qzBpgf3U7K",
                  fontSize = 13.sp,
                  color = Color(0xFF0F9D58),
                  fontWeight = FontWeight.SemiBold,
                  textDecoration = TextDecoration.Underline,
                  modifier = Modifier.weight(1f)
                )
              }

              Spacer(modifier = Modifier.height(14.dp))
              HorizontalDivider(color = Color(0xFFF1F5F9))
              Spacer(modifier = Modifier.height(12.dp))

              // Action Buttons Row
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                // Primary: Open in Google Maps
                Button(
                  onClick = { launchGoogleMapsLocation(context, GOOGLE_MAPS_LOCATION_URL) },
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F9D58)),
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .weight(1.5f)
                    .height(44.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Open Maps",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "មើលលើផែនទី",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                }

                // Secondary: Copy Link
                OutlinedButton(
                  onClick = {
                    clipboardManager.setText(AnnotatedString(GOOGLE_MAPS_LOCATION_URL))
                    copiedItem = "Maps"
                    Toast.makeText(context, "បានចម្លងតំណភ្ជាប់ទីតាំង!", Toast.LENGTH_SHORT).show()
                  },
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                ) {
                  Icon(
                    imageVector = if (copiedItem == "Maps") Icons.Default.Check else Icons.Default.ContentCopy,
                    contentDescription = "Copy",
                    tint = if (copiedItem == "Maps") Color(0xFF2E7D32) else Color(0xFF64748B),
                    modifier = Modifier.size(15.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = if (copiedItem == "Maps") "បានចម្លង" else "ចម្លង",
                    fontSize = 12.sp,
                    color = if (copiedItem == "Maps") Color(0xFF2E7D32) else Color(0xFF64748B)
                  )
                }

                // Share Button
                IconButton(
                  onClick = {
                    shareText(
                      context = context,
                      title = "ទីតាំងហាង បន្លែខ្មែរសុវត្ថិភាព",
                      text = "ទីតាំងហាង បន្លែខ្មែរសុវត្ថិភាព (Safe Khmer Vegetable): $GOOGLE_MAPS_LOCATION_URL"
                    )
                  },
                  modifier = Modifier.size(44.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share",
                    tint = Color(0xFF64748B)
                  )
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(28.dp))

      // Footer
      Text(
        text = "បន្លែខ្មែរសុវត្ថិភាព • Safe Khmer Vegetable\nគាំទ្រកសិផលធម្មជាតិខ្មែរ ដើម្បីសុខភាពគ្រួសារអ្នក",
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = Color(0xFF64748B),
        textAlign = TextAlign.Center,
        lineHeight = 18.sp,
        modifier = Modifier.padding(bottom = 32.dp, start = 16.dp, end = 16.dp)
      )
    }
  }
}

/**
 * Interactive Social Media Card with deep-link app opener, clickable hyperlink, and copy/share.
 */
@Composable
fun SocialLinkCard(
  platformName: String,
  platformAccountKh: String,
  platformAccountEn: String,
  urlDisplay: String,
  themeColor: Color,
  headerBgGradient: Brush,
  onOpenInApp: () -> Unit,
  onCopyLink: () -> Unit,
  onShareLink: () -> Unit,
  isCopied: Boolean,
  testTag: String
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag(testTag),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Header Ribbon
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(headerBgGradient)
          .padding(horizontal = 16.dp, vertical = 12.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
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
                Icon(
                  imageVector = Icons.Default.Language,
                  contentDescription = platformName,
                  tint = themeColor,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = platformName,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
              Text(
                text = "Open directly in $platformName App",
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.85f)
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White.copy(alpha = 0.25f)
          ) {
            Text(
              text = "ភ្ជាប់ផ្ទាល់",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
          }
        }
      }

      // Body Details
      Column(modifier = Modifier.padding(16.dp)) {
        Text(
          text = platformAccountKh,
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )

        Text(
          text = platformAccountEn,
          fontSize = 13.sp,
          color = Color(0xFF64748B),
          fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Clickable URL Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFF8FAFC))
            .clickable { onOpenInApp() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.OpenInNew,
            contentDescription = null,
            tint = themeColor,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = urlDisplay,
            fontSize = 13.sp,
            color = themeColor,
            fontWeight = FontWeight.SemiBold,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.weight(1f)
          )
        }

        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = Color(0xFFF1F5F9))
        Spacer(modifier = Modifier.height(12.dp))

        // Action Buttons Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Primary: Open in App
          Button(
            onClick = onOpenInApp,
            colors = ButtonDefaults.buttonColors(containerColor = themeColor),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .weight(1.5f)
              .height(44.dp)
          ) {
            Icon(
              imageVector = Icons.Default.OpenInNew,
              contentDescription = "Open App",
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "បើកក្នុង App",
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }

          // Secondary: Copy Link
          OutlinedButton(
            onClick = onCopyLink,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
          ) {
            Icon(
              imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
              contentDescription = "Copy",
              tint = if (isCopied) Color(0xFF2E7D32) else Color(0xFF64748B),
              modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isCopied) "បានចម្លង" else "ចម្លង",
              fontSize = 12.sp,
              color = if (isCopied) Color(0xFF2E7D32) else Color(0xFF64748B)
            )
          }

          // Share Button
          IconButton(
            onClick = onShareLink,
            modifier = Modifier.size(44.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Share,
              contentDescription = "Share",
              tint = Color(0xFF64748B)
            )
          }
        }
      }
    }
  }
}

/**
 * Launch Facebook Page directly in the Facebook or Facebook Lite app,
 * falling back to browser if not installed.
 */
private fun launchFacebookPage(
  context: Context,
  pageWebUrl: String,
  pageIdOrName: String
) {
  // Try 1: Explicit Facebook Katana app package with fb://facewebmodal
  try {
    val fbIntent = Intent(Intent.ACTION_VIEW, Uri.parse("fb://facewebmodal/f?href=$pageWebUrl")).apply {
      setPackage("com.facebook.katana")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(fbIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Try 2: Explicit Facebook Katana with fb://page
  try {
    val fbPageIntent = Intent(Intent.ACTION_VIEW, Uri.parse("fb://page/$pageIdOrName")).apply {
      setPackage("com.facebook.katana")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(fbPageIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Try 3: Facebook Lite package
  try {
    val fbLiteIntent = Intent(Intent.ACTION_VIEW, Uri.parse(pageWebUrl)).apply {
      setPackage("com.facebook.lite")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(fbLiteIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Try 4: Generic fb:// scheme without package pinning
  try {
    val genericFbIntent = Intent(Intent.ACTION_VIEW, Uri.parse("fb://facewebmodal/f?href=$pageWebUrl")).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(genericFbIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Fallback: Open in web browser
  try {
    val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(pageWebUrl)).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(webIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "មិនអាចបើក Facebook បានទេ", Toast.LENGTH_SHORT).show()
  }
}

/**
 * Launch Instagram Profile directly in the Instagram app,
 * falling back to browser if not installed.
 */
private fun launchInstagramProfile(
  context: Context,
  profileWebUrl: String,
  username: String
) {
  // Try 1: Explicit Instagram Android package with profile web URL
  try {
    val instaAppIntent = Intent(Intent.ACTION_VIEW, Uri.parse(profileWebUrl)).apply {
      setPackage("com.instagram.android")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(instaAppIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Try 2: Explicit Instagram with instagram://user URI scheme
  try {
    val instaSchemeIntent = Intent(Intent.ACTION_VIEW, Uri.parse("instagram://user?username=$username")).apply {
      setPackage("com.instagram.android")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(instaSchemeIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Try 3: Generic instagram:// scheme without package pinning
  try {
    val genericSchemeIntent = Intent(Intent.ACTION_VIEW, Uri.parse("instagram://user?username=$username")).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(genericSchemeIntent)
    return
  } catch (_: Exception) {
    // Continue
  }

  // Fallback: Open in web browser
  try {
    val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(profileWebUrl)).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(webIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "មិនអាចបើក Instagram បានទេ", Toast.LENGTH_SHORT).show()
  }
}

/**
 * Share text via standard Android share sheet
 */
private fun shareText(context: Context, title: String, text: String) {
  try {
    val sendIntent: Intent = Intent().apply {
      action = Intent.ACTION_SEND
      putExtra(Intent.EXTRA_TEXT, text)
      putExtra(Intent.EXTRA_TITLE, title)
      type = "text/plain"
    }
    val shareIntent = Intent.createChooser(sendIntent, title)
    context.startActivity(shareIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "មិនអាចចែករំលែកបានទេ", Toast.LENGTH_SHORT).show()
  }
}

/**
 * Launch Google Maps or browser with the store location link
 */
private fun launchGoogleMapsLocation(context: Context, locationUrl: String) {
  try {
    val mapIntent = Intent(Intent.ACTION_VIEW, Uri.parse(locationUrl)).apply {
      setPackage("com.google.android.apps.maps")
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(mapIntent)
    return
  } catch (_: Exception) {
    // Continue if Maps app is not installed
  }

  try {
    val genericIntent = Intent(Intent.ACTION_VIEW, Uri.parse(locationUrl)).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(genericIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "មិនអាចបើកផែនទីបានទេ", Toast.LENGTH_SHORT).show()
  }
}
