package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AdmissionInquiryEntity
import com.example.data.AppDatabase
import com.example.data.AppScreen
import com.example.data.AssistantRepository
import com.example.data.AttendanceRecordEntity
import com.example.data.ChatMessageEntity
import com.example.data.ChatUiMessage
import com.example.data.CircularEntity
import com.example.data.DateUtils
import com.example.data.ExamMarkEntity
import com.example.data.FeeInvoiceEntity
import com.example.data.HomeworkEntity
import com.example.data.HousePointEntity
import com.example.data.LeaveRequestEntity
import com.example.data.PtmSlotEntity
import com.example.data.SchoolRepository
import com.example.data.SeedData
import com.example.data.StudentEntity
import com.example.data.TeacherEntity
import com.example.data.UserRole
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "MainViewModel"

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).appDao()
    private val repository = SchoolRepository(application, dao)
    private val assistantRepository = AssistantRepository()

    val isDarkMode: StateFlow<Boolean> = repository.isDarkMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val isLoggedIn: StateFlow<Boolean> = repository.isLoggedIn
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val currentRole: StateFlow<UserRole> = repository.currentRole
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserRole.STUDENT)
    val selectedChildId: StateFlow<String> = repository.selectedChildId
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "S01")

    val students: StateFlow<List<StudentEntity>> = repository.students
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val teachers: StateFlow<List<TeacherEntity>> = repository.teachers
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val homework: StateFlow<List<HomeworkEntity>> = repository.homework
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val attendance: StateFlow<List<AttendanceRecordEntity>> = repository.attendance
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val leaves: StateFlow<List<LeaveRequestEntity>> = repository.leaves
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val examMarks: StateFlow<List<ExamMarkEntity>> = repository.examMarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val feeInvoices: StateFlow<List<FeeInvoiceEntity>> = repository.feeInvoices
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val circulars: StateFlow<List<CircularEntity>> = repository.circulars
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val chatMessages: StateFlow<List<ChatMessageEntity>> = repository.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val ptmSlots: StateFlow<List<PtmSlotEntity>> = repository.ptmSlots
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val housePoints: StateFlow<List<HousePointEntity>> = repository.housePoints
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val admissions: StateFlow<List<AdmissionInquiryEntity>> = repository.admissions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _currentScreen = MutableStateFlow(AppScreen.DASHBOARD)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private val _assistantVisible = MutableStateFlow(false)
    val assistantVisible: StateFlow<Boolean> = _assistantVisible.asStateFlow()

    private val _assistantLoading = MutableStateFlow(false)
    val assistantLoading: StateFlow<Boolean> = _assistantLoading.asStateFlow()

    private val _assistantMessages = MutableStateFlow(
        listOf(
            ChatUiMessage(
                id = "welcome",
                isUser = false,
                text = "Namaste! I'm the RNS DPS Smart Assistant. Ask me about school timings, uniform schedule, holidays, exam dates, fee dues, pending homework, bus routes, or house standings."
            )
        )
    )
    val assistantMessages: StateFlow<List<ChatUiMessage>> = _assistantMessages.asStateFlow()
    private val geminiHistory = mutableListOf<Content>()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun showToast(message: String) {
        _toastMessage.value = message
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun toggleDarkMode() {
        viewModelScope.launch {
            repository.setDarkMode(!isDarkMode.value)
        }
    }

    fun loginAs(role: UserRole, showWelcomeToast: Boolean = true) {
        viewModelScope.launch {
            repository.setSession(loggedIn = true, role = role)
            _currentScreen.value = if (role == UserRole.GUEST) AppScreen.ADMISSIONS else AppScreen.DASHBOARD
            if (showWelcomeToast) {
                showToast("Switched to ${role.displayName} Portal")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.setSession(loggedIn = false, role = currentRole.value)
            _currentScreen.value = AppScreen.DASHBOARD
        }
    }

    fun selectChild(studentId: String) {
        viewModelScope.launch {
            repository.setSelectedChild(studentId)
            val name = students.value.find { it.id == studentId }?.fullName ?: "student"
            showToast("Viewing profile for $name")
        }
    }

    fun activeStudent(): StudentEntity? {
        val list = students.value
        if (list.isEmpty()) return null
        return if (currentRole.value == UserRole.PARENT) {
            list.find { it.id == selectedChildId.value } ?: list.first()
        } else {
            list.find { it.id == "S01" } ?: list.first()
        }
    }

    // Homework actions
    fun addHomework(
        classSection: String,
        subject: String,
        title: String,
        description: String,
        dueDate: String,
        attachmentName: String
    ) {
        viewModelScope.launch {
            repository.addHomework(
                HomeworkEntity(
                    classSection = classSection,
                    subject = subject,
                    title = title,
                    description = description,
                    teacherName = "Mrs. Sunita Verma",
                    dueDate = dueDate,
                    attachmentName = attachmentName.ifBlank { "Worksheet.pdf" },
                    status = "Pending"
                )
            )
            showToast("Homework assigned to $classSection")
        }
    }

    fun cycleHomeworkStatus(item: HomeworkEntity) {
        val next = when (item.status) {
            "Pending" -> "Submitted"
            "Submitted" -> if (currentRole.value == UserRole.TEACHER || currentRole.value == UserRole.ADMIN) "Checked" else "Pending"
            else -> "Checked"
        }
        viewModelScope.launch {
            repository.updateHomeworkStatus(item.id, next)
            showToast("Marked '${item.title}' as $next")
        }
    }

    // Attendance actions
    fun submitRollCall(dateIso: String, statuses: Map<String, String>) {
        viewModelScope.launch {
            val records = statuses.map { (stuId, status) ->
                AttendanceRecordEntity("${stuId}_$dateIso", stuId, dateIso, status)
            }
            repository.submitAttendance(records)
            val presentCount = statuses.values.count { it == "PRESENT" }
            showToast("Attendance saved: $presentCount/${statuses.size} Present")
        }
    }

    fun submitLeave(startDate: String, endDate: String, reason: String, attachment: String) {
        val stu = activeStudent() ?: return
        viewModelScope.launch {
            val today = DateUtils.formatTodayDdMmmYyyy()
            repository.submitLeave(
                LeaveRequestEntity(
                    studentId = stu.id,
                    studentName = stu.fullName,
                    classSection = "${stu.className}-${stu.section}",
                    startDate = startDate,
                    endDate = endDate,
                    reason = reason,
                    attachmentName = attachment,
                    status = "PENDING",
                    appliedOn = today
                )
            )
            showToast("Leave request submitted for approval")
        }
    }

    fun updateLeaveStatus(id: Int, status: String) {
        viewModelScope.launch {
            repository.updateLeaveStatus(id, status)
            showToast("Leave request marked $status")
        }
    }

    // Exam marks
    fun saveGradebookMarks(marks: List<ExamMarkEntity>) {
        viewModelScope.launch {
            repository.saveExamMarks(marks)
            showToast("Gradebook marks updated & grades recalculated")
        }
    }

    // Fees
    fun payInvoice(invoice: FeeInvoiceEntity, method: String, onPaid: (receiptNo: String, txId: String) -> Unit) {
        viewModelScope.launch {
            val (receiptNo, txId) = repository.payFeeInvoice(invoice.id, method)
            showToast("Payment successful via $method! Receipt: $receiptNo")
            onPaid(receiptNo, txId)
        }
    }

    // Circulars
    fun postCircular(title: String, category: String, body: String, isUrgent: Boolean) {
        val author = if (currentRole.value == UserRole.ADMIN) "Office of the Principal" else "Mrs. Sunita Verma"
        val today = DateUtils.formatTodayDdMmmYyyy()
        viewModelScope.launch {
            repository.addCircular(
                CircularEntity(
                    title = title,
                    category = category,
                    body = body,
                    date = today,
                    author = author,
                    isUrgent = isUrgent
                )
            )
            showToast("Circular published to campus notice board")
        }
    }

    fun toggleBookmark(circular: CircularEntity) {
        viewModelScope.launch {
            repository.toggleCircularBookmark(circular.id, !circular.isBookmarked)
        }
    }

    fun markCircularRead(circular: CircularEntity) {
        if (!circular.isRead) {
            viewModelScope.launch { repository.markCircularRead(circular.id) }
        }
    }

    // Chat & PTM
    fun sendChatMessage(teacherId: String, text: String) {
        val isParent = currentRole.value == UserRole.PARENT || currentRole.value == UserRole.STUDENT
        val sender = when (currentRole.value) {
            UserRole.PARENT -> "Mr. Rohit Sharma"
            UserRole.STUDENT -> "Aarav Sharma"
            UserRole.TEACHER -> "Mrs. Sunita Verma"
            UserRole.ADMIN -> "Principal Office"
            UserRole.GUEST -> "Guest"
        }
        val time = DateUtils.formatCurrentTimeHhMmA()
        viewModelScope.launch {
            repository.sendChatMessage(
                ChatMessageEntity(
                    threadId = teacherId,
                    senderName = sender,
                    senderRole = currentRole.value.displayName,
                    text = text.trim(),
                    timestamp = time,
                    isFromParent = isParent
                )
            )
        }
    }

    fun bookPtmSlot(slot: PtmSlotEntity, purpose: String) {
        val bookedBy = if (currentRole.value == UserRole.PARENT) "Mr. Rohit Sharma (Aarav 9-A)" else "Aarav Sharma (9-A)"
        viewModelScope.launch {
            val ok = repository.bookPtmSlot(slot.id, bookedBy, purpose.ifBlank { "Term 2 progress discussion" })
            if (ok) {
                showToast("PTM slot confirmed: ${slot.timeSlot}")
            } else {
                showToast("Sorry, that slot was just booked")
            }
        }
    }

    // House points
    fun awardHousePoints(houseName: String, category: String, points: Int) {
        viewModelScope.launch {
            repository.awardHousePoints(
                houseName = houseName,
                academics = if (category == "Academics") points else 0,
                sports = if (category == "Sports") points else 0,
                discipline = if (category == "Discipline") points else 0,
                cultural = if (category == "Cultural") points else 0
            )
            showToast("Awarded +$points pts to $houseName House ($category)")
        }
    }

    // Admissions
    fun submitAdmissionInquiry(
        studentName: String,
        dob: String,
        targetClass: String,
        parentName: String,
        phone: String,
        email: String,
        previousSchool: String
    ) {
        val today = DateUtils.formatTodayDdMmmYyyy()
        viewModelScope.launch {
            repository.submitAdmission(
                AdmissionInquiryEntity(
                    studentName = studentName,
                    dob = dob,
                    targetClass = targetClass,
                    parentName = parentName,
                    phone = phone,
                    email = email,
                    previousSchool = previousSchool,
                    status = "NEW",
                    submittedOn = today
                )
            )
            showToast("Admission inquiry received for $studentName!")
        }
    }

    fun updateAdmissionStatus(id: Int, status: String) {
        viewModelScope.launch {
            repository.updateAdmissionStatus(id, status)
            showToast("Inquiry status updated to $status")
        }
    }

    // Assistant controls
    fun setAssistantVisible(visible: Boolean) {
        _assistantVisible.value = visible
    }

    fun sendAssistantPrompt(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty() || _assistantLoading.value) return

        val userMsgId = UUID.randomUUID().toString()
        val botMsgId = UUID.randomUUID().toString()
        _assistantMessages.value = _assistantMessages.value + ChatUiMessage(userMsgId, true, trimmed)
        _assistantLoading.value = true

        val schoolContext = buildSchoolContextPrompt()

        viewModelScope.launch {
            try {
                var addedBotBubble = false
                val reply = assistantRepository.streamReply(
                    userMessage = trimmed,
                    history = geminiHistory.toList(),
                    schoolContextPrompt = schoolContext,
                    onChunk = { partial ->
                        if (!addedBotBubble) {
                            addedBotBubble = true
                            _assistantMessages.value = _assistantMessages.value + ChatUiMessage(
                                id = botMsgId,
                                isUser = false,
                                text = partial,
                                isStreaming = true
                            )
                        } else {
                            _assistantMessages.value = _assistantMessages.value.map {
                                if (it.id == botMsgId) it.copy(text = partial, isStreaming = true) else it
                            }
                        }
                    }
                )
                if (reply.isNotBlank()) {
                    _assistantMessages.value = _assistantMessages.value.map {
                        if (it.id == botMsgId) it.copy(text = reply, isStreaming = false) else it
                    }
                    geminiHistory.add(content("user") { text(trimmed) })
                    geminiHistory.add(content("model") { text(reply) })
                } else {
                    _assistantMessages.value = _assistantMessages.value + ChatUiMessage(
                        id = botMsgId,
                        isUser = false,
                        text = "Received an empty response. Please try asking again.",
                        isError = true
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Assistant request timed out", e)
                _assistantMessages.value = _assistantMessages.value.filterNot { it.id == botMsgId } +
                    ChatUiMessage(
                        id = botMsgId,
                        isUser = false,
                        text = "The assistant timed out while responding. Please check your connection and try again.",
                        isError = true
                    )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Assistant inference failed", e)
                _assistantMessages.value = _assistantMessages.value.filterNot { it.id == botMsgId } +
                    ChatUiMessage(
                        id = botMsgId,
                        isUser = false,
                        text = e.localizedMessage ?: "Unable to reach the RNS DPS Smart Assistant right now.",
                        isError = true
                    )
            } finally {
                _assistantLoading.value = false
            }
        }
    }

    private fun buildSchoolContextPrompt(): String {
        val stu = activeStudent()
        val pendingHw = homework.value.filter { it.status == "Pending" }.take(6)
            .joinToString("; ") { "${it.subject}: ${it.title} (due ${it.dueDate})" }
        val dues = feeInvoices.value.filter { it.status != "PAID" }
            .joinToString("; ") { "${it.termName}: ₹${it.totalAmount} (${it.status}, due ${it.dueDate})" }
        val exams = SeedData.examDateSheet.joinToString("; ") { "${it.date} ${it.subject} (${it.syllabusTag})" }
        val notices = circulars.value.take(4).joinToString("; ") { "[${it.category}] ${it.title} (${it.date})" }
        val houses = housePoints.value.sortedByDescending { it.total }
            .joinToString("; ") { "${it.houseName}: ${it.total} pts" }

        return """
            You are the official RNS Delhi Public School (RNS DPS) Smart Assistant.
            Motto: "Service Before Self — Empowering Excellence". Curriculum: CBSE (Nursery to Class 12), Session 2026–27 (April–March).
            Active User Role: ${currentRole.value.displayName}. Active Student Profile: ${stu?.fullName ?: "Aarav Sharma"} (${stu?.className ?: "Class 9"}-${stu?.section ?: "A"}, House: ${stu?.houseName ?: "Ganga"}, Bus Route: ${stu?.busRoute ?: "R-04"}).

            KEY SCHOOL DATA:
            - School Timings: Regular 8:00 AM–2:00 PM; Winter Timings (from 04 Jan 2027) 8:30 AM–2:20 PM. Office hours 8:30 AM–3:30 PM.
            - Uniform Schedule: Mon/Tue/Thu/Fri — White shirt, emerald-grey trousers/skirt, emerald blazer (winter), striped DPS tie. Wed & Sat — House T-shirt, white track pants, white canvas shoes.
            - Upcoming Holidays: Republic Day (26 Jan 2027), Maha Shivratri (06 Mar 2027), Holi (24 Mar 2027).
            - Pending Homework: ${pendingHw.ifBlank { "None" }}.
            - Fee Dues: ${dues.ifBlank { "All fees paid" }}.
            - Upcoming Exams (Periodic Test-3): $exams.
            - Recent Circulars: $notices.
            - Inter-House Standings: $houses.
            - Bus Route R-04: DL-1PC-4404, Driver Mr. Rajesh Kumar (+91 98112 44004), ETA 6 mins to Sector 15 Metro Gate.
            - Term 2 PTM: Saturday, 16 Jan 2027 (9:00 AM–1:00 PM).

            Keep responses concise, polite, accurate, and grounded strictly in the RNS DPS data above. Use short bullet points when listing dates or items.
        """.trimIndent()
    }
}
