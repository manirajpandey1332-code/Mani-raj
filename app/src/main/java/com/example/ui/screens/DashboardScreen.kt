package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AdmissionInquiryEntity
import com.example.data.AppScreen
import com.example.data.AttendanceRecordEntity
import com.example.data.CircularEntity
import com.example.data.FeeInvoiceEntity
import com.example.data.HomeworkEntity
import com.example.data.HousePointEntity
import com.example.data.LeaveRequestEntity
import com.example.data.SeedData
import com.example.data.StudentEntity
import com.example.data.TeacherEntity
import com.example.data.UserRole
import com.example.data.formatInr
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatCard
import com.example.ui.components.StatusBadge
import com.example.ui.components.UrgentTickerBanner
import com.example.ui.components.houseColor
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.DpsEmerald
import com.example.ui.theme.DpsEmeraldDark
import com.example.ui.theme.StatusAbsentRed
import com.example.ui.theme.StatusInfoBlue
import com.example.ui.theme.StatusPendingAmber
import com.example.ui.theme.StatusPresentGreen

@Composable
fun DashboardScreen(
    role: UserRole,
    activeStudent: StudentEntity?,
    children: List<StudentEntity>,
    teachers: List<TeacherEntity>,
    allStudents: List<StudentEntity>,
    homework: List<HomeworkEntity>,
    attendance: List<AttendanceRecordEntity>,
    leaves: List<LeaveRequestEntity>,
    feeInvoices: List<FeeInvoiceEntity>,
    circulars: List<CircularEntity>,
    housePoints: List<HousePointEntity>,
    admissions: List<AdmissionInquiryEntity>,
    onSelectChild: (String) -> Unit,
    onNavigate: (AppScreen) -> Unit
) {
    val urgentNotice = circulars.firstOrNull { it.isUrgent } ?: circulars.firstOrNull()
    val stuId = activeStudent?.id ?: "S01"
    val stuAtt = attendance.filter { it.studentId == stuId && it.status != "HOLIDAY" }
    val stuPresent = stuAtt.count { it.status == "PRESENT" || it.status == "LATE" || it.status == "HALF_DAY" }
    val attPercent = if (stuAtt.isEmpty()) 96 else (stuPresent * 100 / stuAtt.size)
    val pendingHwCount = homework.count {
        it.status == "Pending" && (activeStudent == null || it.classSection.startsWith(activeStudent.className))
    }
    val dueFees = feeInvoices.filter { it.studentId == stuId && it.status != "PAID" }.sumOf { it.totalAmount }
    val overdueExists = feeInvoices.any { it.studentId == stuId && it.status == "OVERDUE" }
    val activeHousePoints = housePoints.find { it.houseName == activeStudent?.houseName }?.total ?: 0
    val pendingLeaves = leaves.count { it.status == "PENDING" }
    val totalFeeCollected = feeInvoices.filter { it.status == "PAID" }.sumOf { it.totalAmount }
    val newInquiries = admissions.count { it.status == "NEW" }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Personalized Hero Greeting Banner
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(DpsEmeraldDark, DpsEmerald, Color(0xFF13694E))
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Thu, 31 Dec 2026 • Session 2026–27",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AcademicGold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = when (role) {
                                        UserRole.STUDENT -> "Welcome back, ${activeStudent?.fullName?.substringBefore(" ") ?: "Aarav"}!"
                                        UserRole.PARENT -> "Good Evening, Mr. Sharma"
                                        UserRole.TEACHER -> "Welcome, Mrs. Sunita Verma"
                                        UserRole.ADMIN -> "Welcome, Dr. Anand Prakash"
                                        UserRole.GUEST -> "Welcome to RNS DPS"
                                    },
                                    style = MaterialTheme.typography.displaySmall,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "\"Service Before Self — Empowering Excellence\"",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                            }
                            if (activeStudent != null && (role == UserRole.STUDENT || role == UserRole.PARENT)) {
                                Surface(
                                    color = houseColor(activeStudent.houseName),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "${activeStudent.houseName} House",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        // Parent Multi-Child Switcher
                        if (role == UserRole.PARENT && children.size > 1) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                children.forEach { child ->
                                    val selected = child.id == activeStudent?.id
                                    Surface(
                                        color = if (selected) AcademicGold else Color.White.copy(alpha = 0.14f),
                                        shape = RoundedCornerShape(999.dp),
                                        modifier = Modifier
                                            .height(48.dp)
                                            .clickable { onSelectChild(child.id) }
                                            .testTag("child_switch_${child.id}")
                                    ) {
                                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                                            Text(
                                                text = "${child.fullName.substringBefore(" ")} (${child.className}-${child.section})",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (selected) DpsEmeraldDark else Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Urgent Circular Ticker Banner
        if (urgentNotice != null) {
            item {
                UrgentTickerBanner(
                    headline = "${urgentNotice.title} — ${urgentNotice.body}",
                    onClick = { onNavigate(AppScreen.COMMUNICATION) }
                )
            }
        }

        // Role-Specific Stat Cards Grid
        item {
            when (role) {
                UserRole.STUDENT, UserRole.PARENT -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "Attendance",
                                value = "$attPercent%",
                                subtitle = if (attPercent >= 75) "CBSE OK" else "Low!",
                                icon = Icons.Filled.CheckCircle,
                                accentColor = if (attPercent >= 75) StatusPresentGreen else StatusAbsentRed,
                                onClick = { onNavigate(AppScreen.ATTENDANCE) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Next Exam",
                                value = "18 Days",
                                subtitle = "PT-3 Maths",
                                icon = Icons.Filled.CalendarMonth,
                                accentColor = StatusInfoBlue,
                                onClick = { onNavigate(AppScreen.EXAMS) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "Pending Homework",
                                value = "$pendingHwCount",
                                subtitle = "Tasks due",
                                icon = Icons.Filled.Assignment,
                                accentColor = StatusPendingAmber,
                                onClick = { onNavigate(AppScreen.ACADEMICS) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = if (overdueExists) "Fee Overdue" else "Fee Due",
                                value = formatInr(dueFees),
                                subtitle = if (overdueExists) "Pay now" else "Q4 upcoming",
                                icon = Icons.Filled.AccountBalanceWallet,
                                accentColor = if (overdueExists) StatusAbsentRed else StatusPresentGreen,
                                onClick = { onNavigate(AppScreen.FEES) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        StatCard(
                            title = "${activeStudent?.houseName ?: "Ganga"} House Championship Points",
                            value = "$activeHousePoints pts",
                            subtitle = "View Leaderboard",
                            icon = Icons.Filled.EmojiEvents,
                            accentColor = houseColor(activeStudent?.houseName ?: "Ganga"),
                            onClick = { onNavigate(AppScreen.CAMPUS_LIFE) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                UserRole.TEACHER -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "Classes Today",
                                value = "5",
                                subtitle = "Next: 9-A",
                                icon = Icons.Filled.Schedule,
                                accentColor = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigate(AppScreen.ACADEMICS) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Pending Leaves",
                                value = "$pendingLeaves",
                                subtitle = "Review now",
                                icon = Icons.Filled.HowToReg,
                                accentColor = StatusPendingAmber,
                                onClick = { onNavigate(AppScreen.ATTENDANCE) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "To Grade",
                                value = "${homework.count { it.status == "Submitted" }}",
                                subtitle = "Submissions",
                                icon = Icons.Filled.MenuBook,
                                accentColor = StatusInfoBlue,
                                onClick = { onNavigate(AppScreen.ACADEMICS) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Upcoming PTM",
                                value = "16 Jan",
                                subtitle = "9:00 AM",
                                icon = Icons.Filled.Groups,
                                accentColor = StatusPresentGreen,
                                onClick = { onNavigate(AppScreen.COMMUNICATION) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                UserRole.ADMIN -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "Total Students",
                                value = "${allStudents.size}",
                                subtitle = "Demo roster",
                                icon = Icons.Filled.Groups,
                                accentColor = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigate(AppScreen.DIRECTORY) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Staff Present",
                                value = "${teachers.count { it.statusToday.contains("Present") }}/${teachers.size}",
                                subtitle = "Today",
                                icon = Icons.Filled.Badge,
                                accentColor = StatusPresentGreen,
                                onClick = { onNavigate(AppScreen.DIRECTORY) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard(
                                title = "Fees Collected",
                                value = formatInr(totalFeeCollected),
                                subtitle = "Verified",
                                icon = Icons.Filled.AccountBalanceWallet,
                                accentColor = StatusInfoBlue,
                                onClick = { onNavigate(AppScreen.FEES) },
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "New Inquiries",
                                value = "$newInquiries",
                                subtitle = "Admissions",
                                icon = Icons.Filled.EventNote,
                                accentColor = StatusPendingAmber,
                                onClick = { onNavigate(AppScreen.DIRECTORY) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                UserRole.GUEST -> {
                    StatCard(
                        title = "Session 2027–28 Admissions Open",
                        value = "Nursery – XI",
                        subtitle = "Apply Online",
                        icon = Icons.Filled.EventNote,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = { onNavigate(AppScreen.ADMISSIONS) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Quick Action Shortcuts Grid
        item {
            SectionHeader(title = "Quick Actions")
            Spacer(modifier = Modifier.height(8.dp))
            val actions = buildList {
                if (role != UserRole.GUEST) {
                    add(QuickAction("Digital ID", Icons.Filled.Badge, AppScreen.ID_CARD, "qa_id"))
                    add(QuickAction("Homework", Icons.Filled.Assignment, AppScreen.ACADEMICS, "qa_hw"))
                    add(QuickAction("Leave", Icons.Filled.HowToReg, AppScreen.ATTENDANCE, "qa_leave"))
                    add(QuickAction("Pay Fees", Icons.Filled.AccountBalanceWallet, AppScreen.FEES, "qa_fees"))
                    add(QuickAction("Bus Tracker", Icons.Filled.DirectionsBus, AppScreen.TRANSPORT, "qa_bus"))
                    add(QuickAction("Report Card", Icons.Filled.MenuBook, AppScreen.EXAMS, "qa_exams"))
                } else {
                    add(QuickAction("Admissions", Icons.Filled.EventNote, AppScreen.ADMISSIONS, "qa_adm"))
                    add(QuickAction("Gallery", Icons.Filled.EmojiEvents, AppScreen.CAMPUS_LIFE, "qa_gallery"))
                    add(QuickAction("Transport", Icons.Filled.DirectionsBus, AppScreen.TRANSPORT, "qa_bus"))
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                actions.chunked(3).forEach { rowItems ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        rowItems.forEach { action ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onNavigate(action.screen) }
                                    .testTag(action.tag),
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 14.dp, horizontal = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer)
                                    ) {
                                        Icon(
                                            imageVector = action.icon,
                                            contentDescription = action.label,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = action.label,
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                        repeat(3 - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Today's Live Timetable Widget
        if (role != UserRole.GUEST) {
            item {
                SectionHeader(
                    title = "Today's Live Timetable (Class 9-A)",
                    actionLabel = "Full Grid",
                    onActionClick = { onNavigate(AppScreen.ACADEMICS) }
                )
                Spacer(modifier = Modifier.height(8.dp))
                val todayPeriods = SeedData.timetableByDay["Thu"].orEmpty().take(4)
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        todayPeriods.forEachIndexed { idx, p ->
                            val isLive = idx == 1
                            val isNext = idx == 2
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isLive) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                        else Color.Transparent
                                    )
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (isLive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "P${p.periodNo}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isLive) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = p.subject,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${p.teacher} • ${p.room} • ${p.timeSlot}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    if (p.isSubstitution) {
                                        Text(
                                            text = "Substitution: ${p.substitutionNote}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = StatusPendingAmber
                                        )
                                    }
                                }
                                if (isLive) StatusBadge("LIVE NOW")
                                else if (isNext) StatusBadge("NEXT")
                            }
                        }
                    }
                }
            }
        }

        // Bottom spacing for FAB
        item { Spacer(modifier = Modifier.height(72.dp)) }
    }
}

private data class QuickAction(
    val label: String,
    val icon: ImageVector,
    val screen: AppScreen,
    val tag: String
)
