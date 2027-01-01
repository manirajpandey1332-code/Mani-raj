package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ExamMarkEntity
import com.example.data.SeedData
import com.example.data.StudentEntity
import com.example.data.UserRole
import com.example.data.computeCbseGrade
import com.example.ui.components.RnsCrestImage
import com.example.ui.components.shareTextDocument
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.DpsEmerald
import com.example.ui.theme.StatusInfoBlue
import com.example.ui.theme.StatusPresentGreen

@Composable
fun ExamsScreen(
    role: UserRole,
    activeStudent: StudentEntity?,
    examMarks: List<ExamMarkEntity>,
    onSaveMarks: (List<ExamMarkEntity>) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedTerm by remember { mutableStateOf("Term 2 (Periodic Test)") }
    var showReportCard by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val stuId = activeStudent?.id ?: "S01"
    val termMarks = remember(examMarks, stuId, selectedTerm) {
        examMarks.filter { it.studentId == stuId && it.term == selectedTerm }
            .ifEmpty { examMarks.filter { it.studentId == "S01" && it.term == selectedTerm } }
    }
    val term1Marks = examMarks.filter { it.studentId == "S01" && it.term == "Term 1 (Half-Yearly)" }
    val term2Marks = examMarks.filter { it.studentId == "S01" && it.term == "Term 2 (Periodic Test)" }

    val totalScored = termMarks.sumOf { it.theoryMarks + it.internalMarks }
    val totalMax = termMarks.sumOf { it.maxTheory + it.maxInternal }.coerceAtLeast(1)
    val overallPct = totalScored * 100.0 / totalMax
    val overallGrade = computeCbseGrade(overallPct)

    Column {
        PrimaryTabRow(selectedTabIndex = selectedTab) {
            listOf("Results", "Date Sheet", "Gradebook").forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1) }
                )
            }
        }

        when (selectedTab) {
            0 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Term 1 (Half-Yearly)", "Term 2 (Periodic Test)").forEach { t ->
                                FilterChip(
                                    selected = selectedTerm == t,
                                    onClick = { selectedTerm = t },
                                    label = { Text(t.substringBefore(" (")) }
                                )
                            }
                        }
                    }

                    // Summary Header Card
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(selectedTerm, style = MaterialTheme.typography.labelSmall, color = AcademicGold)
                                    Text(
                                        "${"%.1f".format(overallPct)}%",
                                        style = MaterialTheme.typography.displayMedium,
                                        color = Color.White
                                    )
                                    Text(
                                        "$totalScored / $totalMax marks • Rank #2 in Class",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                }
                                Surface(color = AcademicGold, shape = RoundedCornerShape(14.dp)) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                                    ) {
                                        Text("GRADE", style = MaterialTheme.typography.labelSmall, color = Color(0xFF2B2100))
                                        Text(overallGrade, style = MaterialTheme.typography.headlineLarge, color = Color(0xFF2B2100))
                                    }
                                }
                            }
                        }
                    }

                    // Subject-wise Bar Comparison Chart (Term 1 vs Term 2)
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text("Subject-wise Performance (${selectedTerm.substringBefore(" (")})", style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(10.dp))
                                Canvas(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(150.dp)
                                ) {
                                    if (termMarks.isEmpty()) return@Canvas
                                    val barSlot = size.width / termMarks.size
                                    val barW = barSlot * 0.5f
                                    termMarks.forEachIndexed { idx, m ->
                                        val pct = (m.theoryMarks + m.internalMarks).toFloat() / (m.maxTheory + m.maxInternal)
                                        val barH = pct * (size.height - 14.dp.toPx())
                                        val x = idx * barSlot + (barSlot - barW) / 2f
                                        drawRoundRect(
                                            color = DpsEmerald,
                                            topLeft = Offset(x, size.height - barH),
                                            size = Size(barW, barH),
                                            cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    termMarks.forEach { m ->
                                        Text(
                                            text = m.subject.take(4),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Term Trend Line Chart
                    if (term1Marks.isNotEmpty() && term2Marks.isNotEmpty()) {
                        item {
                            val t1Avg = term1Marks.sumOf { it.theoryMarks + it.internalMarks } * 100f / term1Marks.sumOf { it.maxTheory + it.maxInternal }
                            val t2Avg = term2Marks.sumOf { it.theoryMarks + it.internalMarks } * 100f / term2Marks.sumOf { it.maxTheory + it.maxInternal }
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("Term Progression Trend", style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        "Term 1: ${"%.1f".format(t1Avg)}% → Term 2: ${"%.1f".format(t2Avg)}% (+${"%.1f".format(t2Avg - t1Avg)}%)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = StatusPresentGreen
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Canvas(modifier = Modifier.fillMaxWidth().height(90.dp)) {
                                        val pts = listOf(84f, t1Avg, 89f, t2Avg)
                                        val stepX = size.width / (pts.size - 1)
                                        val path = Path()
                                        pts.forEachIndexed { idx, value ->
                                            val x = idx * stepX
                                            val y = size.height - ((value - 70f) / 35f).coerceIn(0f, 1f) * size.height
                                            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                                        }
                                        drawPath(path, color = AcademicGold, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
                                        pts.forEachIndexed { idx, value ->
                                            val x = idx * stepX
                                            val y = size.height - ((value - 70f) / 35f).coerceIn(0f, 1f) * size.height
                                            drawCircle(color = DpsEmerald, radius = 5.dp.toPx(), center = Offset(x, y))
                                        }
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        listOf("PT-1", "Term 1", "Mid-Rev", "Term 2").forEach {
                                            Text(it, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Subject Breakdown Table
                    items(termMarks, key = { it.key }) { m ->
                        val total = m.theoryMarks + m.internalMarks
                        val pct = total * 100.0 / (m.maxTheory + m.maxInternal)
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(m.subject, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        "Theory: ${m.theoryMarks}/${m.maxTheory} • Internal: ${m.internalMarks}/${m.maxInternal}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(m.remarks, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("$total/100", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            computeCbseGrade(pct),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Button(
                            onClick = { showReportCard = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("preview_report_card_button")
                        ) {
                            Icon(Icons.Filled.Print, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Preview & Print Official Report Card")
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            1 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text("Periodic Test-3 & Pre-Board Date Sheet", style = MaterialTheme.typography.titleMedium)
                    }
                    items(SeedData.examDateSheet) { e ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(e.date.substringBefore(" "), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                        Text(e.day, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(e.subject, style = MaterialTheme.typography.titleMedium)
                                    Text("${e.examName} • ${e.time}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("Syllabus: ${e.syllabusTag}", style = MaterialTheme.typography.labelSmall, color = StatusInfoBlue)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            2 -> {
                val editableMarks = remember(examMarks) {
                    mutableStateMapOf<String, Pair<String, String>>().apply {
                        term2Marks.forEach { put(it.key, it.theoryMarks.toString() to it.internalMarks.toString()) }
                    }
                }
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    if (role == UserRole.TEACHER || role == UserRole.ADMIN)
                                        "Teacher Gradebook • Edit Aarav Sharma (9-A)"
                                    else "Gradebook Preview (Editable in Teacher Role)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    "Automatic CBSE grade & percentage calculation on save.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                    items(term2Marks, key = { it.key }) { m ->
                        val pair = editableMarks[m.key] ?: (m.theoryMarks.toString() to m.internalMarks.toString())
                        val th = pair.first.toIntOrNull()?.coerceIn(0, m.maxTheory) ?: 0
                        val intM = pair.second.toIntOrNull()?.coerceIn(0, m.maxInternal) ?: 0
                        val tot = th + intM
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(m.subject, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1.2f))
                                OutlinedTextField(
                                    value = pair.first,
                                    onValueChange = { if (it.length <= 2) editableMarks[m.key] = it to pair.second },
                                    label = { Text("Th") },
                                    singleLine = true,
                                    modifier = Modifier.width(64.dp)
                                )
                                OutlinedTextField(
                                    value = pair.second,
                                    onValueChange = { if (it.length <= 2) editableMarks[m.key] = pair.first to it },
                                    label = { Text("Int") },
                                    singleLine = true,
                                    modifier = Modifier.width(64.dp)
                                )
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(44.dp)) {
                                    Text("$tot", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
                                    Text(computeCbseGrade(tot.toDouble()), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                    item {
                        Button(
                            onClick = {
                                val updated = term2Marks.map { m ->
                                    val pair = editableMarks[m.key] ?: (m.theoryMarks.toString() to m.internalMarks.toString())
                                    m.copy(
                                        theoryMarks = pair.first.toIntOrNull()?.coerceIn(0, m.maxTheory) ?: m.theoryMarks,
                                        internalMarks = pair.second.toIntOrNull()?.coerceIn(0, m.maxInternal) ?: m.internalMarks
                                    )
                                }
                                onSaveMarks(updated)
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Save Gradebook Marks")
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }
    }

    if (showReportCard) {
        AlertDialog(
            onDismissRequest = { showReportCard = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RnsCrestImage(size = 38.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("RNS Delhi Public School", style = MaterialTheme.typography.titleMedium)
                        Text("Official CBSE Report Card • 2026–27", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Student: ${activeStudent?.fullName ?: "Aarav Sharma"} (${activeStudent?.className ?: "Class 9"}-${activeStudent?.section ?: "A"})", style = MaterialTheme.typography.labelMedium)
                    Text("Adm No: ${activeStudent?.admissionNo ?: "RNS/2020/0942"} • House: ${activeStudent?.houseName ?: "Ganga"}", style = MaterialTheme.typography.bodySmall)
                    Text("Term: $selectedTerm", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    HorizontalDivider()
                    termMarks.forEach { m ->
                        val t = m.theoryMarks + m.internalMarks
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(m.subject, style = MaterialTheme.typography.bodySmall)
                            Text("${m.theoryMarks}+${m.internalMarks} = $t (${computeCbseGrade(t.toDouble())})", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    HorizontalDivider()
                    Text("Aggregate: $totalScored / $totalMax (${"%.1f".format(overallPct)}%) • Grade $overallGrade", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Co-Scholastic Grades:", style = MaterialTheme.typography.labelMedium)
                    Text("Work Education: A • Art Education: A • Health & PE: A+ • Discipline: A", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Class Teacher\nMrs. Sunita Verma", style = MaterialTheme.typography.labelSmall)
                        Text("Principal\nDr. Anand Prakash", style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.End)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    val text = buildString {
                        appendLine("RNS DELHI PUBLIC SCHOOL — OFFICIAL REPORT CARD (2026-27)")
                        appendLine("Student: ${activeStudent?.fullName ?: "Aarav Sharma"} | Adm: ${activeStudent?.admissionNo ?: "RNS/2020/0942"}")
                        appendLine("Term: $selectedTerm")
                        appendLine("-----------------------------------")
                        termMarks.forEach {
                            val tot = it.theoryMarks + it.internalMarks
                            appendLine("${it.subject}: ${it.theoryMarks}+${it.internalMarks} = $tot (${computeCbseGrade(tot.toDouble())})")
                        }
                        appendLine("-----------------------------------")
                        appendLine("Total: $totalScored/$totalMax (${"%.1f".format(overallPct)}%) | Overall Grade: $overallGrade")
                        appendLine("Co-Scholastic: Work Ed A | Art A | PE A+ | Discipline A")
                    }
                    shareTextDocument(context, "RNS DPS Report Card", text)
                }) { Text("Share / Print") }
            },
            dismissButton = {
                TextButton(onClick = { showReportCard = false }) { Text("Close") }
            }
        )
    }
}
