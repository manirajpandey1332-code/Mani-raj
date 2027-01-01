package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.AppScreen
import com.example.data.UserRole
import com.example.ui.components.RnsCrestImage
import com.example.ui.components.ToastBanner
import com.example.ui.screens.AcademicsScreen
import com.example.ui.screens.AdminDirectoryScreen
import com.example.ui.screens.AdmissionsAndInfoScreen
import com.example.ui.screens.AttendanceScreen
import com.example.ui.screens.CampusLifeScreen
import com.example.ui.screens.CommunicationScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DigitalIdCardScreen
import com.example.ui.screens.ExamsScreen
import com.example.ui.screens.FeesScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.SmartAssistantSheet
import com.example.ui.screens.TransportScreen
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.DpsEmerald
import com.example.ui.theme.DpsEmeraldDark
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class NavEntry(val screen: AppScreen, val label: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppShell(viewModel: MainViewModel) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()
    val role by viewModel.currentRole.collectAsStateWithLifecycle()
    val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val selectedChildId by viewModel.selectedChildId.collectAsStateWithLifecycle()
    val students by viewModel.students.collectAsStateWithLifecycle()
    val teachers by viewModel.teachers.collectAsStateWithLifecycle()
    val homework by viewModel.homework.collectAsStateWithLifecycle()
    val attendance by viewModel.attendance.collectAsStateWithLifecycle()
    val leaves by viewModel.leaves.collectAsStateWithLifecycle()
    val examMarks by viewModel.examMarks.collectAsStateWithLifecycle()
    val feeInvoices by viewModel.feeInvoices.collectAsStateWithLifecycle()
    val circulars by viewModel.circulars.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val ptmSlots by viewModel.ptmSlots.collectAsStateWithLifecycle()
    val housePoints by viewModel.housePoints.collectAsStateWithLifecycle()
    val admissions by viewModel.admissions.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    val assistantVisible by viewModel.assistantVisible.collectAsStateWithLifecycle()
    val assistantMessages by viewModel.assistantMessages.collectAsStateWithLifecycle()
    val assistantLoading by viewModel.assistantLoading.collectAsStateWithLifecycle()

    LaunchedEffect(toastMessage) {
        if (toastMessage != null) {
            delay(3200)
            viewModel.clearToast()
        }
    }

    if (!isLoggedIn) {
        Box(modifier = Modifier.fillMaxSize()) {
            LoginScreen(onLoginSuccess = { viewModel.loginAs(it) })
            ToastBanner(
                message = toastMessage,
                onDismiss = { viewModel.clearToast() },
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 42.dp)
            )
        }
        return
    }

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val demoChildren = students.filter { it.isChildOfDemoParent }
    val activeStudent = if (role == UserRole.PARENT) {
        students.find { it.id == selectedChildId } ?: demoChildren.firstOrNull() ?: students.firstOrNull()
    } else {
        students.find { it.id == "S01" } ?: students.firstOrNull()
    }

    BackHandler(enabled = currentScreen != AppScreen.DASHBOARD || drawerState.isOpen) {
        if (drawerState.isOpen) {
            scope.launch { drawerState.close() }
        } else {
            viewModel.navigateTo(AppScreen.DASHBOARD)
        }
    }

    val bottomNavItems = if (role == UserRole.GUEST) {
        listOf(
            NavEntry(AppScreen.ADMISSIONS, "Info", Icons.Filled.EventNote),
            NavEntry(AppScreen.CAMPUS_LIFE, "Campus", Icons.Filled.EmojiEvents),
            NavEntry(AppScreen.TRANSPORT, "Transport", Icons.Filled.DirectionsBus),
            NavEntry(AppScreen.COMMUNICATION, "Notices", Icons.Filled.Campaign)
        )
    } else {
        listOf(
            NavEntry(AppScreen.DASHBOARD, "Home", Icons.Filled.Home),
            NavEntry(AppScreen.ACADEMICS, "Academics", Icons.Filled.MenuBook),
            NavEntry(AppScreen.ATTENDANCE, "Attendance", Icons.Filled.EventAvailable),
            NavEntry(AppScreen.EXAMS, "Exams", Icons.Filled.School),
            NavEntry(AppScreen.FEES, "Fees", Icons.Filled.AccountBalanceWallet)
        )
    }

    val drawerItems = buildList {
        add(NavEntry(AppScreen.DASHBOARD, "Dashboard Home", Icons.Filled.Home))
        if (role != UserRole.GUEST) {
            add(NavEntry(AppScreen.ID_CARD, "Digital School ID Card", Icons.Filled.Badge))
            add(NavEntry(AppScreen.ACADEMICS, "Academics & Study Hub", Icons.Filled.MenuBook))
            add(NavEntry(AppScreen.ATTENDANCE, "Attendance & Leave", Icons.Filled.EventAvailable))
            add(NavEntry(AppScreen.EXAMS, "Exams & Report Cards", Icons.Filled.School))
            add(NavEntry(AppScreen.FEES, "Fee Management (₹)", Icons.Filled.AccountBalanceWallet))
            add(NavEntry(AppScreen.COMMUNICATION, "Circulars, Chat & PTM", Icons.Filled.Forum))
        }
        add(NavEntry(AppScreen.TRANSPORT, "Transport & Bus Tracker", Icons.Filled.DirectionsBus))
        add(NavEntry(AppScreen.CAMPUS_LIFE, "Houses, Events & Gallery", Icons.Filled.EmojiEvents))
        if (role == UserRole.ADMIN || role == UserRole.TEACHER) {
            add(NavEntry(AppScreen.DIRECTORY, "Directory & Admissions Pipeline", Icons.Filled.AdminPanelSettings))
        }
        add(NavEntry(AppScreen.ADMISSIONS, "About RNS DPS & Admissions", Icons.Filled.EventNote))
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.width(300.dp)
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    // Brand Header
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(DpsEmeraldDark)
                            .padding(horizontal = 20.dp, vertical = 22.dp)
                    ) {
                        RnsCrestImage(size = 54.dp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("RNS Delhi Public School", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Text(role.subtitle, style = MaterialTheme.typography.bodySmall, color = AcademicGold)
                    }

                    // Quick Role Switcher in Drawer
                    Text(
                        "Switch Demo Role",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 16.dp, top = 14.dp, bottom = 6.dp)
                    )
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        UserRole.entries.forEach { r ->
                            val selected = r == role
                            Surface(
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clickable {
                                        viewModel.loginAs(r)
                                        scope.launch { drawerState.close() }
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        r.shortLabel.take(4),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(6.dp))

                    drawerItems.forEach { entry ->
                        NavigationDrawerItem(
                            icon = { Icon(entry.icon, contentDescription = null) },
                            label = { Text(entry.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentScreen == entry.screen,
                            onClick = {
                                viewModel.navigateTo(entry.screen)
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    NavigationDrawerItem(
                        icon = { Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null) },
                        label = { Text("Sign Out to Login Screen") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            viewModel.logout()
                        },
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 700.dp

            Scaffold(
                contentWindowInsets = WindowInsets.navigationBars,
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = DpsEmerald,
                            titleContentColor = Color.White,
                            navigationIconContentColor = Color.White,
                            actionIconContentColor = Color.White
                        ),
                        navigationIcon = {
                            IconButton(
                                onClick = { scope.launch { drawerState.open() } },
                                modifier = Modifier.testTag("open_drawer_button")
                            ) {
                                Icon(Icons.Filled.Menu, contentDescription = "Open menu")
                            }
                        },
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RnsCrestImage(size = 30.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = if (currentScreen == AppScreen.DASHBOARD) "RNS DPS" else currentScreen.label,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White,
                                        maxLines = 1
                                    )
                                    Text(
                                        text = "${role.shortLabel} Portal",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = AcademicGold
                                    )
                                }
                            }
                        },
                        actions = {
                            IconButton(onClick = { viewModel.navigateTo(AppScreen.COMMUNICATION) }) {
                                Icon(Icons.Filled.Notifications, contentDescription = "Notifications & Circulars")
                            }
                            IconButton(
                                onClick = { viewModel.toggleDarkMode() },
                                modifier = Modifier.testTag("dark_mode_toggle")
                            ) {
                                Icon(
                                    imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                    contentDescription = "Toggle dark mode"
                                )
                            }
                        }
                    )
                },
                bottomBar = {
                    if (!useNavRail) {
                        NavigationBar(windowInsets = WindowInsets.navigationBars) {
                            bottomNavItems.forEach { entry ->
                                NavigationBarItem(
                                    selected = currentScreen == entry.screen,
                                    onClick = { viewModel.navigateTo(entry.screen) },
                                    icon = { Icon(entry.icon, contentDescription = entry.label) },
                                    label = { Text(entry.label, maxLines = 1) }
                                )
                            }
                        }
                    }
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = { viewModel.setAssistantVisible(true) },
                        containerColor = DpsEmerald,
                        contentColor = AcademicGold,
                        modifier = Modifier.testTag("smart_assistant_fab")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = "Open RNS DPS Smart Assistant")
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavRail) {
                        NavigationRail {
                            bottomNavItems.forEach { entry ->
                                NavigationRailItem(
                                    selected = currentScreen == entry.screen,
                                    onClick = { viewModel.navigateTo(entry.screen) },
                                    icon = { Icon(entry.icon, contentDescription = entry.label) },
                                    label = { Text(entry.label, maxLines = 1) }
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 900.dp)
                        ) {
                            when (currentScreen) {
                                AppScreen.DASHBOARD -> DashboardScreen(
                                    role = role,
                                    activeStudent = activeStudent,
                                    children = demoChildren,
                                    teachers = teachers,
                                    allStudents = students,
                                    homework = homework,
                                    attendance = attendance,
                                    leaves = leaves,
                                    feeInvoices = feeInvoices,
                                    circulars = circulars,
                                    housePoints = housePoints,
                                    admissions = admissions,
                                    onSelectChild = viewModel::selectChild,
                                    onNavigate = viewModel::navigateTo
                                )
                                AppScreen.ID_CARD -> DigitalIdCardScreen(role = role, student = activeStudent)
                                AppScreen.ACADEMICS -> AcademicsScreen(
                                    role = role,
                                    homework = homework,
                                    onCycleHomeworkStatus = viewModel::cycleHomeworkStatus,
                                    onAddHomework = viewModel::addHomework,
                                    onShowToast = viewModel::showToast
                                )
                                AppScreen.ATTENDANCE -> AttendanceScreen(
                                    role = role,
                                    activeStudent = activeStudent,
                                    allStudents = students,
                                    attendance = attendance,
                                    leaves = leaves,
                                    onSubmitRollCall = viewModel::submitRollCall,
                                    onSubmitLeave = viewModel::submitLeave,
                                    onUpdateLeaveStatus = viewModel::updateLeaveStatus
                                )
                                AppScreen.EXAMS -> ExamsScreen(
                                    role = role,
                                    activeStudent = activeStudent,
                                    examMarks = examMarks,
                                    onSaveMarks = viewModel::saveGradebookMarks
                                )
                                AppScreen.FEES -> FeesScreen(
                                    activeStudent = activeStudent,
                                    invoices = feeInvoices,
                                    onPayInvoice = viewModel::payInvoice
                                )
                                AppScreen.COMMUNICATION -> CommunicationScreen(
                                    role = role,
                                    circulars = circulars,
                                    teachers = teachers,
                                    messages = chatMessages,
                                    ptmSlots = ptmSlots,
                                    onPostCircular = viewModel::postCircular,
                                    onToggleBookmark = viewModel::toggleBookmark,
                                    onMarkRead = viewModel::markCircularRead,
                                    onSendMessage = viewModel::sendChatMessage,
                                    onBookPtm = viewModel::bookPtmSlot
                                )
                                AppScreen.TRANSPORT -> TransportScreen()
                                AppScreen.CAMPUS_LIFE -> CampusLifeScreen(
                                    role = role,
                                    housePoints = housePoints,
                                    onAwardPoints = viewModel::awardHousePoints
                                )
                                AppScreen.DIRECTORY -> AdminDirectoryScreen(
                                    students = students,
                                    teachers = teachers,
                                    admissions = admissions,
                                    onUpdateAdmissionStatus = viewModel::updateAdmissionStatus
                                )
                                AppScreen.ADMISSIONS -> AdmissionsAndInfoScreen(
                                    onSubmitInquiry = viewModel::submitAdmissionInquiry
                                )
                            }

                            ToastBanner(
                                message = toastMessage,
                                onDismiss = { viewModel.clearToast() },
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                        }
                    }
                }
            }
        }
    }

    if (assistantVisible) {
        SmartAssistantSheet(
            messages = assistantMessages,
            isLoading = assistantLoading,
            onSendPrompt = viewModel::sendAssistantPrompt,
            onDismiss = { viewModel.setAssistantVisible(false) }
        )
    }
}
