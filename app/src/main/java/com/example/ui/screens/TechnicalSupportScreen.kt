package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.components.SproutInHandBadge
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardAmberBg
import com.example.ui.theme.CardAmberBorder
import com.example.ui.theme.CardBlueBg
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.ui.theme.CardBlueBorder
import com.example.ui.theme.CardGreenBg
import com.example.ui.theme.CardGreenBorder

@Composable
fun TechnicalSupportScreen(
  onBackClick: () -> Unit,
  onSelectBusinessProjects: () -> Unit,
  onSelectTechDocs: () -> Unit,
  onSelectPestAndDisease: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  val scrollState = rememberScrollState()

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "ជំនួយបច្ចេកទេសកសិកម្ម",
        titleEnglish = "Agri Technical Support",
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

      // Header Circle Emblem matching Screenshot 4
      Box(
        modifier = Modifier
          .size(90.dp)
          .clip(CircleShape)
          .background(Color(0xFFE8F5E9)),
        contentAlignment = Alignment.Center
      ) {
        Box(
          modifier = Modifier
            .size(62.dp)
            .clip(CircleShape)
            .background(ArdbGreenPrimary),
          contentAlignment = Alignment.Center
        ) {
          SproutInHandBadge(
            tintColor = Color.White,
            badgeSize = 38
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Title & Subtitle matching Screenshot 4
      Text(
        text = if (lang.isKhmer) "ជំនួយបច្ចេកទេសកសិកម្ម" else "Agri Technical Support",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1E293B),
        textAlign = TextAlign.Center
      )

      Text(
        text = if (lang.isKhmer) "AGRICULTURAL TECHNICAL\nSUPPORT" else "KNOWLEDGE & EXTENSION SERVICES",
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF64748B),
        letterSpacing = 1.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(top = 2.dp)
      )

      Spacer(modifier = Modifier.height(28.dp))

      // 3 Categories matching Screenshot 4
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Card 1: គម្រោងអាជីវកម្ម (Business Projects) - Pastel Green background
        SupportCategoryCard(
          titleKhmer = "គម្រោងអាជីវកម្ម",
          titleEnglish = "Agri-Business Plans & Models",
          backgroundColor = Color(0xFFDFF0E4),
          borderColor = Color(0xFFC3E6CB),
          iconContent = {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFF2E7D32),
              modifier = Modifier.size(42.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.Assignment,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(24.dp)
                )
              }
            }
          },
          onClick = onSelectBusinessProjects,
          testTag = "support_card_business_projects"
        )

        // Card 2: ឯកសារបច្ចេកទេសកសិកម្ម (Technical Docs) - Pastel Blue background
        SupportCategoryCard(
          titleKhmer = "ឯកសារបច្ចេកទេសកសិកម្ម",
          titleEnglish = "Technical Farming Manuals",
          backgroundColor = Color(0xFFDEF0FD),
          borderColor = Color(0xFFCCE6FA),
          iconContent = {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFF1976D2),
              modifier = Modifier.size(42.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.MenuBook,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(24.dp)
                )
              }
            }
          },
          onClick = onSelectTechDocs,
          testTag = "support_card_tech_docs"
        )

        // Card 3: ជំងឺ-កត្តាចង្រៃ និងវិធីព្យាបាល (Pests, Diseases & Treatment) - Pastel Soft Yellow/Peach background
        SupportCategoryCard(
          titleKhmer = "ជំងឺ-កត្តាចង្រៃ និងវិធី\nព្យាបាល",
          titleEnglish = "Pests, Diseases & Remedies",
          backgroundColor = Color(0xFFFEF3D6),
          borderColor = Color(0xFFFDE4A9),
          iconContent = {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFFD97706),
              modifier = Modifier.size(42.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.MedicalServices,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(24.dp)
                )
              }
            }
          },
          onClick = onSelectPestAndDisease,
          testTag = "support_card_pest_disease"
        )
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Illustrated Farming Guidance Card
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shadowElevation = 1.dp
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Image(
            painter = painterResource(id = R.drawable.img_crop_care_1788347647063),
            contentDescription = "Crop Care Assistance",
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .fillMaxWidth()
              .height(130.dp)
              .clip(RoundedCornerShape(12.dp))
          )
          Spacer(modifier = Modifier.height(10.dp))
          Text(
            text = "សេវាកម្មប្រឹក្សាផ្ទាល់ជាមួយអ្នកជំនាញកសិកម្ម ARDB",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
          Text(
            text = "លោកអ្នកអាចទំនាក់ទំនងមន្ត្រីឥណទាន និងអ្នកជំនាញបច្ចេកទេសកសិកម្មតាមគ្រប់សាខា ARDB ទូទាំង ២៥ រាជធានី-ខេត្ត។",
            fontSize = 12.sp,
            color = Color(0xFF64748B),
            modifier = Modifier.padding(top = 4.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(32.dp))
    }
  }
}

@Composable
fun SupportCategoryCard(
  titleKhmer: String,
  titleEnglish: String,
  backgroundColor: Color,
  borderColor: Color,
  iconContent: @Composable () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = ""
) {
  val lang = LocalAppLanguage.current
  val mainTitle = if (lang.isKhmer) titleKhmer else titleEnglish
  val subTitle = if (lang.isKhmer) titleEnglish else titleKhmer

  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .border(1.dp, borderColor, RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag(testTag),
    color = backgroundColor
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 18.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier.size(46.dp),
        contentAlignment = Alignment.Center
      ) {
        iconContent()
      }

      Spacer(modifier = Modifier.width(16.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = mainTitle,
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B),
          lineHeight = 24.sp
        )
        Text(
          text = subTitle,
          fontSize = 12.sp,
          fontWeight = FontWeight.Medium,
          color = Color(0xFF475569)
        )
      }
    }
  }
}
