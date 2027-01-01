package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // Students & Teachers
    @Query("SELECT * FROM students ORDER BY className, rollNo")
    fun getAllStudents(): Flow<List<StudentEntity>>

    @Query("SELECT COUNT(*) FROM students")
    suspend fun getStudentCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudents(items: List<StudentEntity>)

    @Query("SELECT * FROM teachers ORDER BY fullName")
    fun getAllTeachers(): Flow<List<TeacherEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTeachers(items: List<TeacherEntity>)

    // Homework
    @Query("SELECT * FROM homework ORDER BY id DESC")
    fun getAllHomework(): Flow<List<HomeworkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHomework(item: HomeworkEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHomeworkList(items: List<HomeworkEntity>)

    @Query("UPDATE homework SET status = :status WHERE id = :id")
    suspend fun updateHomeworkStatus(id: Int, status: String)

    // Attendance
    @Query("SELECT * FROM attendance_records ORDER BY dateIso DESC")
    fun getAllAttendance(): Flow<List<AttendanceRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAttendance(items: List<AttendanceRecordEntity>)

    // Leaves
    @Query("SELECT * FROM leave_requests ORDER BY id DESC")
    fun getAllLeaves(): Flow<List<LeaveRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeave(item: LeaveRequestEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaves(items: List<LeaveRequestEntity>)

    @Query("UPDATE leave_requests SET status = :status WHERE id = :id")
    suspend fun updateLeaveStatus(id: Int, status: String)

    // Exam Marks
    @Query("SELECT * FROM exam_marks ORDER BY term, subject")
    fun getAllExamMarks(): Flow<List<ExamMarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertExamMarks(items: List<ExamMarkEntity>)

    // Fee Invoices
    @Query("SELECT * FROM fee_invoices ORDER BY id")
    fun getAllFeeInvoices(): Flow<List<FeeInvoiceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeeInvoices(items: List<FeeInvoiceEntity>)

    @Query(
        "UPDATE fee_invoices SET status = 'PAID', receiptNo = :receiptNo, " +
            "transactionId = :txId, paidOn = :paidOn, paymentMethod = :method WHERE id = :id"
    )
    suspend fun markFeePaid(id: String, receiptNo: String, txId: String, paidOn: String, method: String)

    // Circulars
    @Query("SELECT * FROM circulars ORDER BY isUrgent DESC, id DESC")
    fun getAllCirculars(): Flow<List<CircularEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCircular(item: CircularEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCirculars(items: List<CircularEntity>)

    @Query("UPDATE circulars SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setCircularBookmarked(id: Int, bookmarked: Boolean)

    @Query("UPDATE circulars SET isRead = 1 WHERE id = :id")
    suspend fun markCircularRead(id: Int)

    // Chat Messages
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun getAllChatMessages(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(item: ChatMessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessages(items: List<ChatMessageEntity>)

    // PTM Slots
    @Query("SELECT * FROM ptm_slots ORDER BY teacherName, id")
    fun getAllPtmSlots(): Flow<List<PtmSlotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPtmSlots(items: List<PtmSlotEntity>)

    @Query("UPDATE ptm_slots SET isBooked = 1, bookedBy = :bookedBy, purpose = :purpose WHERE id = :id AND isBooked = 0")
    suspend fun bookPtmSlot(id: String, bookedBy: String, purpose: String): Int

    // House Points
    @Query("SELECT * FROM house_points")
    fun getAllHousePoints(): Flow<List<HousePointEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHousePoints(items: List<HousePointEntity>)

    @Query(
        "UPDATE house_points SET " +
            "academics = academics + :academics, " +
            "sports = sports + :sports, " +
            "discipline = discipline + :discipline, " +
            "cultural = cultural + :cultural " +
            "WHERE houseName = :houseName"
    )
    suspend fun addHousePoints(houseName: String, academics: Int, sports: Int, discipline: Int, cultural: Int)

    // Admissions
    @Query("SELECT * FROM admission_inquiries ORDER BY id DESC")
    fun getAllAdmissions(): Flow<List<AdmissionInquiryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAdmission(item: AdmissionInquiryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAdmissions(items: List<AdmissionInquiryEntity>)

    @Query("UPDATE admission_inquiries SET status = :status WHERE id = :id")
    suspend fun updateAdmissionStatus(id: Int, status: String)
}
