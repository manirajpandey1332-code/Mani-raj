package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "rns_dps_prefs")

class SchoolRepository(private val context: Context, private val dao: AppDao) {
    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val CURRENT_ROLE = stringPreferencesKey("current_role")
        val SELECTED_CHILD_ID = stringPreferencesKey("selected_child_id")
    }

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { it[Keys.DARK_MODE] ?: false }
    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { it[Keys.IS_LOGGED_IN] ?: false }
    val currentRole: Flow<UserRole> = context.dataStore.data.map { prefs ->
        val raw = prefs[Keys.CURRENT_ROLE] ?: UserRole.STUDENT.name
        runCatching { UserRole.valueOf(raw) }.getOrDefault(UserRole.STUDENT)
    }
    val selectedChildId: Flow<String> = context.dataStore.data.map { it[Keys.SELECTED_CHILD_ID] ?: "S01" }

    val students: Flow<List<StudentEntity>> = dao.getAllStudents()
    val teachers: Flow<List<TeacherEntity>> = dao.getAllTeachers()
    val homework: Flow<List<HomeworkEntity>> = dao.getAllHomework()
    val attendance: Flow<List<AttendanceRecordEntity>> = dao.getAllAttendance()
    val leaves: Flow<List<LeaveRequestEntity>> = dao.getAllLeaves()
    val examMarks: Flow<List<ExamMarkEntity>> = dao.getAllExamMarks()
    val feeInvoices: Flow<List<FeeInvoiceEntity>> = dao.getAllFeeInvoices()
    val circulars: Flow<List<CircularEntity>> = dao.getAllCirculars()
    val chatMessages: Flow<List<ChatMessageEntity>> = dao.getAllChatMessages()
    val ptmSlots: Flow<List<PtmSlotEntity>> = dao.getAllPtmSlots()
    val housePoints: Flow<List<HousePointEntity>> = dao.getAllHousePoints()
    val admissions: Flow<List<AdmissionInquiryEntity>> = dao.getAllAdmissions()

    suspend fun ensureSeeded() {
        if (dao.getStudentCount() == 0) {
            dao.insertStudents(SeedData.students)
            dao.insertTeachers(SeedData.teachers)
            dao.insertHomeworkList(SeedData.homework)
            dao.upsertAttendance(SeedData.generateAttendanceRecords())
            dao.insertLeaves(SeedData.leaveRequests)
            dao.upsertExamMarks(SeedData.examMarks)
            dao.insertFeeInvoices(SeedData.feeInvoices)
            dao.insertCirculars(SeedData.circulars)
            dao.insertChatMessages(SeedData.chatMessages)
            dao.insertPtmSlots(SeedData.ptmSlots)
            dao.insertHousePoints(SeedData.housePoints)
            dao.insertAdmissions(SeedData.admissionInquiries)
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun setSession(loggedIn: Boolean, role: UserRole) {
        context.dataStore.edit {
            it[Keys.IS_LOGGED_IN] = loggedIn
            it[Keys.CURRENT_ROLE] = role.name
        }
    }

    suspend fun setSelectedChild(studentId: String) {
        context.dataStore.edit { it[Keys.SELECTED_CHILD_ID] = studentId }
    }

    suspend fun addHomework(item: HomeworkEntity) = dao.insertHomework(item)
    suspend fun updateHomeworkStatus(id: Int, status: String) = dao.updateHomeworkStatus(id, status)

    suspend fun submitAttendance(records: List<AttendanceRecordEntity>) = dao.upsertAttendance(records)

    suspend fun submitLeave(request: LeaveRequestEntity) = dao.insertLeave(request)
    suspend fun updateLeaveStatus(id: Int, status: String) = dao.updateLeaveStatus(id, status)

    suspend fun saveExamMarks(items: List<ExamMarkEntity>) = dao.upsertExamMarks(items)

    suspend fun payFeeInvoice(id: String, method: String): Pair<String, String> {
        val today = DateUtils.formatTodayDdMmmYyyy()
        val suffix = (1000..9999).random()
        val receiptNo = "RNS/REC/$suffix"
        val prefix = when {
            method.contains("UPI", ignoreCase = true) -> "UPI"
            method.contains("Card", ignoreCase = true) -> "CRD"
            else -> "NBK"
        }
        val txId = "${prefix}${System.currentTimeMillis().toString().takeLast(8)}"
        dao.markFeePaid(id, receiptNo, txId, today, method)
        return receiptNo to txId
    }

    suspend fun addCircular(circular: CircularEntity) = dao.insertCircular(circular)
    suspend fun toggleCircularBookmark(id: Int, bookmarked: Boolean) = dao.setCircularBookmarked(id, bookmarked)
    suspend fun markCircularRead(id: Int) = dao.markCircularRead(id)

    suspend fun sendChatMessage(message: ChatMessageEntity) = dao.insertChatMessage(message)

    suspend fun bookPtmSlot(slotId: String, bookedBy: String, purpose: String): Boolean {
        return dao.bookPtmSlot(slotId, bookedBy, purpose) > 0
    }

    suspend fun awardHousePoints(houseName: String, academics: Int, sports: Int, discipline: Int, cultural: Int) {
        dao.addHousePoints(houseName, academics, sports, discipline, cultural)
    }

    suspend fun submitAdmission(inquiry: AdmissionInquiryEntity) = dao.insertAdmission(inquiry)
    suspend fun updateAdmissionStatus(id: Int, status: String) = dao.updateAdmissionStatus(id, status)
}
