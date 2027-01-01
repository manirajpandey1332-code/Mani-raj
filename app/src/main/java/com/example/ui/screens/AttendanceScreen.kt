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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.AttendanceRecordEntity
import com.example.data.DateUtils
import com.example.data.LeaveRequestEntity
import com.example.data.StudentEntity
import com.example.data.UserRole
import com.example.ui.components.StatusBadge
import com.example.ui.theme.StatusAbsentRed
import com.example.ui.theme.StatusInfoBlue
import com.example.ui.theme.StatusPendingAmber
import com.example.ui.theme.StatusPresentGreen

@Composable
fun AttendanceScreen(
    role: UserRole,
    activeStudent: StudentEntity?,
    allStudents: List<StudentEntity>,
    attendance: List<AttendanceRecordEntity>,
    leaves: List<LeaveRequestEntity>,
    onSubmitRollCall: (String, Map<String, String>) -> Unit,
    onSubmitLeave: (String, String, String, String) -> Unit,
    onUpdateLeaveStatus: (Int, String) -> Unit
) {
    val isTeacherOrAdmin = role == UserRole.TEACHER || role == UserRole.ADMIN
    var selectedTab by remember { mutableIntStateOf(if (isTeacherOrAdmin) 2 else 0) }
    var showLeaveDialog by remember { mutableStateOf(false) }

    val stuId = activeStudent?.id ?: "S01"
    val stuRecords = attendance.filter { it.studentId == stuId }
    val counted = stuRecords.filter { it.status != "HOLIDAY" }
    val presentCount = stuRecords.count { it.status == "PRESENT" }
    val lateCount = stuRecords.count { it.status == "LATE" }
    val absentCount = stuRecords.count { it.status == "ABSENT" }
    val halfDayCount = stuRecords.count { it.status == "HALF_DAY" }
    val percent = if (counted.isEmpty()) 96f else ((presentCount + lateCount + halfDayCount) * 100f / counted.size)

    Column {
        PrimaryTabRow(selectedTabIndex = selectedTab) {
            listOf("Calendar", "Leave", "Roll Call").forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1) }
                )
            }
        }

        when (selectedTab) {
            0 -> {
                val calYear = 2026
                val calMonth = 12
                val daysInCalMonth = DateUtils.daysInMonth(calYear, calMonth)
                val firstDayOffset = DateUtils.dayOfWeekSundayZero(calYear, calMonth, 1) // Sun=0..Sat=6
                val recordMap = stuRecords.associate { it.dateIso to it.status }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Attendance Ring Summary Card
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(104.dp)) {
                                    val ringColor = if (percent >= 75f) StatusPresentGreen else StatusAbsentRed
                                    val trackColor = MaterialTheme.colorScheme.surfaceVariant
                                    Canvas(modifier = Modifier.size(100.dp)) {
                                        drawArc(
                                            color = trackColor,
                                            startAngle = 0f,
                                            sweepAngle = 360f,
                                            useCenter = false,
                                            style = Stroke(width = 11.dp.toPx(), cap = StrokeCap.Round)
                                        )
                                        drawArc(
                                            color = ringColor,
                                            startAngle = -90f,
                                            sweepAngle = (percent / 100f) * 360f,
                                            useCenter = false,
                                            style = Stroke(width = 11.dp.toPx(), cap = StrokeCap.Round)
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("${percent.toInt()}%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                                        Text("Term Total", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(activeStudent?.fullName ?: "Aarav Sharma", style = MaterialTheme.typography.titleMedium)
                                    Text("Present: $presentCount • Late: $lateCount", style = MaterialTheme.typography.bodySmall)
                                    Text("Absent: $absentCount • Half-Day: $halfDayCount", style = MaterialTheme.typography.bodySmall)
                                    if (percent < 75f) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Filled.Warning, contentDescription = null, tint = StatusAbsentRed, modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Below 75% CBSE threshold!", style = MaterialTheme.typography.labelSmall, color = StatusAbsentRed)
                                        }
                                    } else {
                                        Text("Meets CBSE 75% eligibility", style = MaterialTheme.typography.labelSmall, color = StatusPresentGreen)
                                    }
                                }
                            }
                        }
                    }

                    // Monthly Color-Coded Calendar
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text("December 2026", style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    listOf("S", "M", "T", "W", "T", "F", "S").forEach {
                                        Text(
                                            it,
                                            modifier = Modifier.weight(1f),
                                            textAlign = TextAlign.Center,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                val cells = List(firstDayOffset) { 0 } + (1..daysInCalMonth).toList()
                                cells.chunked(7).forEach { week ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 3.dp),
                                        horizontalArrangement = Arrangement.SpaceEvenly
                                    ) {
                                        week.forEach { day ->
                                            if (day == 0) {
                                                Box(modifier = Modifier.weight(1f).height(34.dp))
                                            } else {
                                                val iso = DateUtils.formatIsoDate(calYear, calMonth, day)
                                                val st = recordMap[iso]
                                                val isSun = DateUtils.dayOfWeekSundayZero(calYear, calMonth, day) == 0
                                                val bg = when {
                                                    st == "PRESENT" -> StatusPresentGreen.copy(alpha = 0.2f)
                                                    st == "ABSENT" -> StatusAbsentRed.copy(alpha = 0.22f)
                                                    st == "LATE" -> StatusPendingAmber.copy(alpha = 0.24f)
                                                    st == "HALF_DAY" -> StatusInfoBlue.copy(alpha = 0.22f)
                                                    st == "HOLIDAY" || isSun -> MaterialTheme.colorScheme.surfaceVariant
                                                    else -> Color.Transparent
                                                }
                                                val fg = when {
                                                    st == "PRESENT" -> StatusPresentGreen
                                                    st == "ABSENT" -> StatusAbsentRed
                                                    st == "LATE" -> StatusPendingAmber
                                                    st == "HALF_DAY" -> StatusInfoBlue
                                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                                }
                                                Box(
                                                    contentAlignment = Alignment.Center,
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .padding(2.dp)
                                                        .height(34.dp)
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .background(bg)
                                                ) {
                                                    Text(
                                                        "$day",
                                                        style = MaterialTheme.typography.labelMedium,
                                                        fontWeight = if (st != null) FontWeight.Bold else FontWeight.Normal,
                                                        color = fg
                                                    )
                                                }
                                            }
                                        }
                                        repeat(7 - week.size) {
                                            Box(modifier = Modifier.weight(1f).height(34.dp))
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    LegendDot("Present", StatusPresentGreen)
                                    LegendDot("Absent", StatusAbsentRed)
                                    LegendDot("Late", StatusPendingAmber)
                                    LegendDot("Half-Day", StatusInfoBlue)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            1 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Button(
                            onClick = { showLeaveDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("apply_leave_button")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Apply for Leave")
                        }
                    }
                    items(leaves, key = { it.id }) { req ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${req.studentName} (${req.classSection})", style = MaterialTheme.typography.titleSmall)
                                    StatusBadge(req.status)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("${req.startDate} to ${req.endDate}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                Text(req.reason, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (req.attachmentName.isNotBlank()) {
                                    Text("Attachment: ${req.attachmentName}", style = MaterialTheme.typography.labelSmall, color = StatusInfoBlue)
                                }
                                if (isTeacherOrAdmin && req.status == "PENDING") {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(
                                            onClick = { onUpdateLeaveStatus(req.id, "APPROVED") },
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.weight(1f).height(48.dp)
                                        ) {
                                            Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Approve")
                                        }
                                        OutlinedButton(
                                            onClick = { onUpdateLeaveStatus(req.id, "REJECTED") },
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.weight(1f).height(48.dp)
                                        ) {
                                            Icon(Icons.Filled.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Reject")
                                        }
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            2 -> {
                val roster = remember(allStudents) {
                    allStudents.filter { it.className == "Class 9" && it.section == "A" }
                }
                val todayIso = DateUtils.formatIsoDate(2026, 12, 31)
                val draftMap = remember(roster, attendance) {
                    mutableStateMapOf<String, String>().apply {
                        roster.forEach { s ->
                            val existing = attendance.find { it.studentId == s.id && it.dateIso == todayIso }?.status
                            put(s.id, existing ?: "PRESENT")
                        }
                    }
                }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Quick Roll-Call • Class 9-A", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                    val p = draftMap.values.count { it == "PRESENT" }
                                    val a = draftMap.values.count { it == "ABSENT" }
                                    val l = draftMap.values.count { it == "LATE" }
                                    Text("P: $p  •  A: $a  •  L: $l  (31 Dec 2026)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                                OutlinedButton(
                                    onClick = { roster.forEach { draftMap[it.id] = "PRESENT" } },
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Icon(Icons.Filled.DoneAll, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("All P")
                                }
                            }
                        }
                    }

                    items(roster, key = { it.id }) { s ->
                        val st = draftMap[s.id] ?: "PRESENT"
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${s.rollNo}. ${s.fullName}", style = MaterialTheme.typography.titleSmall)
                                    Text(s.admissionNo, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf("PRESENT" to "P", "ABSENT" to "A", "LATE" to "L").forEach { (code, letter) ->
                                        val selected = st == code
                                        val color = when (code) {
                                            "PRESENT" -> StatusPresentGreen
                                            "ABSENT" -> StatusAbsentRed
                                            else -> StatusPendingAmber
                                        }
                                        Surface(
                                            shape = CircleShape,
                                            color = if (selected) color else MaterialTheme.colorScheme.surfaceVariant,
                                            modifier = Modifier
                                                .size(48.dp)
                                                .clickable { draftMap[s.id] = code }
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    letter,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Button(
                            onClick = { onSubmitRollCall(todayIso, draftMap.toMap()) },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("submit_attendance_button")
                        ) {
                            Text("Submit Class 9-A Attendance")
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }
    }

    if (showLeaveDialog) {
        var start by remember { mutableStateOf("06 Jan 2027") }
        var end by remember { mutableStateOf("07 Jan 2027") }
        var reason by remember { mutableStateOf("") }
        var attachment by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showLeaveDialog = false },
            title = { Text("Apply for Leave") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = start, onValueChange = { start = it }, label = { Text("From Date") }, singleLine = true)
                    OutlinedTextField(value = end, onValueChange = { end = it }, label = { Text("To Date") }, singleLine = true)
                    OutlinedTextField(value = reason, onValueChange = { reason = it }, label = { Text("Reason") }, minLines = 2)
                    OutlinedTextField(value = attachment, onValueChange = { attachment = it }, label = { Text("Medical note (optional)") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (reason.isNotBlank()) {
                            onSubmitLeave(start, end, reason, attachment)
                            showLeaveDialog = false
                        }
                    }
                ) { Text("Submit") }
            },
            dismissButton = {
                TextButton(onClick = { showLeaveDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
        Spacer(modifier = Modifier.width(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
