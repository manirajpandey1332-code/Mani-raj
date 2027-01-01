package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SeedData
import com.example.ui.components.LocalPhotoImage
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.DpsEmerald
import com.example.ui.theme.DpsEmeraldDark
import com.example.ui.theme.StatusPresentGreen

@Composable
fun AdmissionsAndInfoScreen(
    onSubmitInquiry: (studentName: String, dob: String, targetClass: String, parentName: String, phone: String, email: String, previousSchool: String) -> Unit
) {
    var step by remember { mutableIntStateOf(1) }
    var studentName by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("15 May 2016") }
    var targetClass by remember { mutableStateOf("Class 5") }
    var parentName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var previousSchool by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // About RNS DPS Hero
        item {
            Card(shape = RoundedCornerShape(18.dp)) {
                Box {
                    LocalPhotoImage(
                        resId = R.drawable.img_campus_hero,
                        contentDescription = "RNS Delhi Public School Campus",
                        modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(Brush.verticalGradient(listOf(Color.Transparent, DpsEmeraldDark.copy(alpha = 0.92f))))
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text("About RNS Delhi Public School", style = MaterialTheme.typography.headlineLarge, color = Color.White)
                        Text("CBSE Affiliated • Nursery to Class XII • Est. 1998", style = MaterialTheme.typography.labelSmall, color = AcademicGold)
                    }
                }
            }
        }

        // Multi-Step Online Admission Inquiry Form
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, AcademicGold.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Online Admission Inquiry (2027–28)", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    Text("Submissions flow directly into the Principal / Admin Admissions Pipeline.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    if (submitted) {
                        Surface(
                            color = StatusPresentGreen.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusPresentGreen)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("Inquiry Submitted!", style = MaterialTheme.typography.titleSmall, color = StatusPresentGreen)
                                    Text("Our admissions counsellor will reach out within 24 hours.", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                        OutlinedButton(
                            onClick = {
                                submitted = false
                                step = 1
                                studentName = ""
                                parentName = ""
                                phone = ""
                                email = ""
                                previousSchool = ""
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text("Submit Another Inquiry") }
                    } else {
                        Text("Step $step of 2 • ${if (step == 1) "Student Details" else "Parent Contact & School"}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        if (step == 1) {
                            OutlinedTextField(value = studentName, onValueChange = { studentName = it }, label = { Text("Student Full Name") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("adm_student_name"))
                            OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("Date of Birth") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(value = targetClass, onValueChange = { targetClass = it }, label = { Text("Class Applying For (Nursery–XI)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            Button(
                                onClick = { if (studentName.isNotBlank()) step = 2 },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            ) { Text("Next: Parent Contact") }
                        } else {
                            OutlinedTextField(value = parentName, onValueChange = { parentName = it }, label = { Text("Parent / Guardian Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Mobile Number") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email Address") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(value = previousSchool, onValueChange = { previousSchool = it }, label = { Text("Previous School") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { step = 1 }, modifier = Modifier.weight(1f).height(48.dp)) { Text("Back") }
                                Button(
                                    onClick = {
                                        if (parentName.isNotBlank() && phone.isNotBlank()) {
                                            onSubmitInquiry(studentName, dob, targetClass, parentName, phone, email, previousSchool.ifBlank { "NA" })
                                            submitted = true
                                        }
                                    },
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("adm_submit_button")
                                ) { Text("Submit") }
                            }
                        }
                    }
                }
            }
        }

        // Facilities Showcase
        item {
            Text("World-Class Campus Facilities", style = MaterialTheme.typography.titleLarge)
        }
        items(SeedData.facilities) { fac ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column {
                    if (fac.imageRes != null) {
                        LocalPhotoImage(
                            resId = fac.imageRes,
                            contentDescription = fac.title,
                            modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                        )
                    }
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(fac.title, style = MaterialTheme.typography.titleMedium)
                        Text(fac.subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(fac.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // Contact Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DpsEmerald)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Visit RNS Delhi Public School", style = MaterialTheme.typography.titleMedium, color = AcademicGold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sector 12, Institutional Area, New Delhi — 110075", style = MaterialTheme.typography.bodySmall, color = Color.White)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Phone, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("+91 11 4500 2200 • Admissions: +91 98100 45001", style = MaterialTheme.typography.bodySmall, color = Color.White)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Email, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("admissions@rnsdps.edu.in", style = MaterialTheme.typography.bodySmall, color = Color.White)
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(72.dp)) }
    }
}
