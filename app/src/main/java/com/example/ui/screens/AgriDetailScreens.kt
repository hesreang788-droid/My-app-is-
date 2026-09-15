package com.example.ui.screens

import android.widget.Toast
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.MedicalInformation
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ArdbData
import com.example.model.AgriBusinessProject
import com.example.model.AgriTechnicalDoc
import com.example.model.AppLanguage
import com.example.model.LocalAppLanguage
import com.example.model.PestDiseaseItem
import com.example.ui.components.ArdbSubScreenTopBar
import com.example.ui.theme.ArdbGreenContainer
import com.example.ui.theme.ArdbGreenDark
import com.example.ui.theme.ArdbGreenPrimary
import com.example.ui.theme.CardAmberBg
import com.example.ui.theme.CardBlueBg

// Screen 1: Business Projects List & Detail
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgriBusinessProjectsScreen(
  onBackClick: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  var selectedProject by remember { mutableStateOf<AgriBusinessProject?>(null) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "គម្រោងអាជីវកម្មកសិកម្ម",
        titleEnglish = "Agri-Business Projects",
        onBackClick = onBackClick,
        onLanguageToggle = onLanguageToggle
      )
    },
    containerColor = Color(0xFFFBFDFB),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text(
          text = "គំរូវិនិយោគកសិកម្មមានសក្តានុពលខ្ពស់",
          fontSize = 15.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )
        Text(
          text = "សិក្សាគម្រោងអាជីវកម្មគំរូ និងការប៉ាន់ប្រមាណចំណូល-ចំណាយ",
          fontSize = 12.sp,
          color = Color(0xFF64748B)
        )
        Spacer(modifier = Modifier.height(4.dp))
      }

      items(
        items = ArdbData.agriProjects,
        key = { it.id },
        contentType = { "AgriProject" }
      ) { project ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .clickable { selectedProject = project }
            .testTag("project_item_${project.id}"),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
          shape = RoundedCornerShape(16.dp),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = project.titleKhmer,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenPrimary,
                modifier = Modifier.weight(1f)
              )
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFEFF6FF)
              ) {
                Text(
                  text = "ROI: ${project.expectedProfit}",
                  color = Color(0xFF1D4ED8),
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                )
              }
            }

            Text(
              text = project.titleEnglish,
              fontSize = 12.sp,
              color = Color(0xFF64748B),
              modifier = Modifier.padding(top = 2.dp)
            )

            Text(
              text = project.shortDesc,
              fontSize = 13.sp,
              color = Color(0xFF334155),
              modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Default.Paid,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "ដើមទុន: ${project.initialInvestment}",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = Color(0xFF1E293B)
                )
              }

              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "មើលលម្អិត",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = ArdbGreenPrimary
                )
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                  contentDescription = null,
                  tint = ArdbGreenPrimary,
                  modifier = Modifier.size(14.dp)
                )
              }
            }
          }
        }
      }
    }

    selectedProject?.let { project ->
      ModalBottomSheet(
        onDismissRequest = { selectedProject = null },
        sheetState = sheetState
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
          Text(
            text = project.titleKhmer,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
          )
          Text(
            text = project.titleEnglish,
            fontSize = 13.sp,
            color = Color(0xFF64748B)
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Stats
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              modifier = Modifier.weight(1f),
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFFF1F5F9)
            ) {
              Column(modifier = Modifier.padding(10.dp)) {
                Text("ទុនវិនិយោគដំបូង", fontSize = 10.sp, color = Color(0xFF64748B))
                Text(project.initialInvestment, fontSize = 13.sp, fontWeight = FontWeight.Bold)
              }
            }
            Surface(
              modifier = Modifier.weight(1f),
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFFF1F5F9)
            ) {
              Column(modifier = Modifier.padding(10.dp)) {
                Text("រយៈពេលរួចដើម", fontSize = 10.sp, color = Color(0xFF64748B))
                Text(project.paybackPeriod, fontSize = 13.sp, fontWeight = FontWeight.Bold)
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          Text(
            text = "តម្រូវការបច្ចេកទេសសំខាន់ៗ",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenPrimary
          )
          project.keyRequirements.forEach { req ->
            Row(modifier = Modifier.padding(vertical = 3.dp)) {
              Text("• ", color = ArdbGreenPrimary, fontWeight = FontWeight.Bold)
              Text(req, fontSize = 12.sp, color = Color(0xFF334155))
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          Text(
            text = "ដំណាក់កាលអនុវត្ត",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ArdbGreenPrimary
          )
          project.steps.forEach { step ->
            Row(modifier = Modifier.padding(vertical = 3.dp)) {
              Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = ArdbGreenPrimary, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(step, fontSize = 12.sp, color = Color(0xFF334155))
            }
          }

          Spacer(modifier = Modifier.height(24.dp))
        }
      }
    }
  }
}

// Screen 2: Technical Documents Reader
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgriTechDocsScreen(
  onBackClick: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  var selectedDoc by remember { mutableStateOf<AgriTechnicalDoc?>(null) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  val context = LocalContext.current

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "ឯកសារបច្ចេកទេសកសិកម្ម",
        titleEnglish = "Agri Technical Docs",
        onBackClick = onBackClick,
        onLanguageToggle = onLanguageToggle
      )
    },
    containerColor = Color(0xFFFBFDFB),
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text(
          text = "សៀវភៅណែនាំ និងបច្ចេកទេសដាំដុះ-ចិញ្ចឹម",
          fontSize = 15.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B)
        )
        Text(
          text = "បណ្តុំឯកសារចងក្រងដោយអ្នកជំនាញកសិកម្មនៃធនាគារ ARDB",
          fontSize = 12.sp,
          color = Color(0xFF64748B)
        )
        Spacer(modifier = Modifier.height(4.dp))
      }

      items(
        items = ArdbData.technicalDocs,
        key = { it.id },
        contentType = { "TechDoc" }
      ) { doc ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .clickable { selectedDoc = doc }
            .testTag("doc_item_${doc.id}"),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = ArdbGreenContainer
              ) {
                Text(
                  text = doc.categoryKhmer,
                  color = ArdbGreenDark,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }

              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Timer, contentDescription = null, tint = Color(0xFF94A3B8), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(3.dp))
                Text(text = doc.readTime, fontSize = 11.sp, color = Color(0xFF64748B))
              }
            }

            Text(
              text = doc.titleKhmer,
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B),
              modifier = Modifier.padding(top = 8.dp)
            )

            Text(
              text = doc.summary,
              fontSize = 12.sp,
              color = Color(0xFF475569),
              modifier = Modifier.padding(top = 6.dp),
              maxLines = 2
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "កាលបរិច្ឆេទ: ${doc.publishDate}",
                fontSize = 11.sp,
                color = Color(0xFF94A3B8)
              )
              Text(
                text = "អានឯកសារពេញ →",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = ArdbGreenPrimary
              )
            }
          }
        }
      }
    }

    selectedDoc?.let { doc ->
      ModalBottomSheet(
        onDismissRequest = { selectedDoc = null },
        sheetState = sheetState
      ) {
        LazyColumn(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
          item {
            Text(
              text = doc.titleKhmer,
              fontSize = 18.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            )
            Text(
              text = doc.titleEnglish,
              fontSize = 12.sp,
              color = Color(0xFF64748B),
              modifier = Modifier.padding(top = 2.dp)
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
          }

          items(doc.contentSections) { (sectionTitle, sectionBody) ->
            Text(
              text = sectionTitle,
              fontSize = 14.sp,
              fontWeight = FontWeight.Bold,
              color = ArdbGreenPrimary,
              modifier = Modifier.padding(top = 8.dp)
            )
            Text(
              text = sectionBody,
              fontSize = 13.sp,
              color = Color(0xFF334155),
              lineHeight = 20.sp,
              modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
          }

          item {
            Spacer(modifier = Modifier.height(12.dp))
            Button(
              onClick = {
                Toast.makeText(context, "បានរក្សាទុកឯកសារជោគជ័យ!", Toast.LENGTH_SHORT).show()
              },
              modifier = Modifier.fillMaxWidth(),
              colors = ButtonDefaults.buttonColors(containerColor = ArdbGreenPrimary),
              shape = RoundedCornerShape(10.dp)
            ) {
              Icon(imageVector = Icons.Default.Download, contentDescription = null)
              Spacer(modifier = Modifier.width(8.dp))
              Text("ទាញយកឯកសារ PDF")
            }
            Spacer(modifier = Modifier.height(28.dp))
          }
        }
      }
    }
  }
}

// Screen 3: Pest & Disease Diagnostic Guide
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PestDiseaseScreen(
  onBackClick: () -> Unit,
  onLanguageToggle: ((AppLanguage) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val lang = LocalAppLanguage.current
  var searchQuery by remember { mutableStateOf("") }
  var selectedPest by remember { mutableStateOf<PestDiseaseItem?>(null) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  val filteredPests = remember(searchQuery) {
    ArdbData.pestDiseases.filter {
      searchQuery.isBlank() ||
        it.nameKhmer.contains(searchQuery, ignoreCase = true) ||
        it.targetCropOrAnimal.contains(searchQuery, ignoreCase = true) ||
        it.symptomsKhmer.contains(searchQuery, ignoreCase = true)
    }
  }

  Scaffold(
    topBar = {
      ArdbSubScreenTopBar(
        titleKhmer = "ជំងឺ-កត្តាចង្រៃ និងវិធីព្យាបាល",
        titleEnglish = "Pests, Diseases & Remedies",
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
    ) {
      // Search Box
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = { Text("ស្វែងរកតាមឈ្មោះជំងឺ ឬដំណាំ/សត្វ...") },
        leadingIcon = {
          Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = ArdbGreenPrimary)
        },
        singleLine = true,
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 10.dp)
          .testTag("pest_search_field"),
        shape = RoundedCornerShape(12.dp)
      )

      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        items(
          items = filteredPests,
          key = { it.id },
          contentType = { "PestItem" }
        ) { pest ->
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { selectedPest = pest }
              .testTag("pest_item_${pest.id}"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFED7AA)),
            shape = RoundedCornerShape(16.dp)
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
              ) {
                Text(
                  text = pest.nameKhmer,
                  fontSize = 15.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF9A3412),
                  modifier = Modifier.weight(1f)
                )
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = Color(0xFFFFF7ED)
                ) {
                  Text(
                    text = pest.targetCropOrAnimal,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFC2410C),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                  )
                }
              }

              Text(
                text = "រោគសញ្ញា៖ ${pest.symptomsKhmer}",
                fontSize = 12.sp,
                color = Color(0xFF475569),
                modifier = Modifier.padding(top = 8.dp),
                maxLines = 2
              )

              Spacer(modifier = Modifier.height(10.dp))

              Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFF0FDF4),
                modifier = Modifier.fillMaxWidth()
              ) {
                Row(
                  modifier = Modifier.padding(8.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(imageVector = Icons.Default.Eco, contentDescription = null, tint = ArdbGreenPrimary, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "ដំណោះស្រាយធម្មជាតិ: ${pest.organicSolution}",
                    fontSize = 11.sp,
                    color = Color(0xFF166534),
                    maxLines = 1
                  )
                }
              }
            }
          }
        }
        item { Spacer(modifier = Modifier.height(24.dp)) }
      }
    }

    selectedPest?.let { pest ->
      ModalBottomSheet(
        onDismissRequest = { selectedPest = null },
        sheetState = sheetState
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
          Text(
            text = pest.nameKhmer,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF9A3412)
          )
          Text(
            text = "${pest.nameEnglish} • ${pest.targetCropOrAnimal}",
            fontSize = 12.sp,
            color = Color(0xFF64748B),
            modifier = Modifier.padding(top = 2.dp)
          )

          HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

          Text("រោគសញ្ញាសម្គាល់", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
          Text(pest.symptomsKhmer, fontSize = 12.sp, color = Color(0xFF475569), modifier = Modifier.padding(top = 2.dp, bottom = 10.dp))

          Text("វិធានការការពារ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
          Text(pest.preventionKhmer, fontSize = 12.sp, color = Color(0xFF475569), modifier = Modifier.padding(top = 2.dp, bottom = 10.dp))

          Text("វិធីសាស្ត្រព្យាបាល (បច្ចេកទេស)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
          Text(pest.treatmentKhmer, fontSize = 12.sp, color = Color(0xFF475569), modifier = Modifier.padding(top = 2.dp, bottom = 10.dp))

          Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFF0FDF4),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(10.dp)) {
              Text("ដំណោះស្រាយបែបធម្មជាតិ / ជីវសាស្ត្រ (Organic)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF166534))
              Text(pest.organicSolution, fontSize = 12.sp, color = Color(0xFF166534), modifier = Modifier.padding(top = 2.dp))
            }
          }

          Spacer(modifier = Modifier.height(24.dp))
        }
      }
    }
  }
}
