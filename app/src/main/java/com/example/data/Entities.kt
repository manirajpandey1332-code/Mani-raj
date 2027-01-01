package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey val id: String,
    val admissionNo: String,
    val fullName: String,
    val className: String,
    val section: String,
    val rollNo: Int,
    val houseName: String,
    val bloodGroup: String,
    val busRoute: String,
    val busStop: String,
    val parentName: String,
    val emergencyContact: String,
    val dob: String,
    val validTill: String = "31 Mar 2027",
    val isChildOfDemoParent: Boolean = false
)

@Entity(tableName = "teachers")
data class TeacherEntity(
    @PrimaryKey val id: String,
    val employeeId: String,
    val fullName: String,
    val designation: String,
    val subject: String,
    val classTeacherOf: String,
    val phone: String,
    val officeHours: String,
    val statusToday: String = "Present"
)

@Entity(tableName = "homework")
data class HomeworkEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val classSection: String,
    val subject: String,
    val title: String,
    val description: String,
    val teacherName: String,
    val dueDate: String,
    val attachmentName: String,
    val status: String // Pending, Submitted, Checked
)

@Entity(tableName = "attendance_records")
data class AttendanceRecordEntity(
    @PrimaryKey val key: String, // "${studentId}_${dateIso}"
    val studentId: String,
    val dateIso: String, // YYYY-MM-DD
    val status: String // PRESENT, ABSENT, LATE, HOLIDAY, HALF_DAY
)

@Entity(tableName = "leave_requests")
data class LeaveRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val studentId: String,
    val studentName: String,
    val classSection: String,
    val startDate: String,
    val endDate: String,
    val reason: String,
    val attachmentName: String,
    val status: String, // PENDING, APPROVED, REJECTED
    val appliedOn: String
)

@Entity(tableName = "exam_marks")
data class ExamMarkEntity(
    @PrimaryKey val key: String, // "${studentId}_${term}_${subject}"
    val studentId: String,
    val term: String, // "Term 1 (Half-Yearly)" or "Term 2 (Periodic Test)"
    val subject: String,
    val theoryMarks: Int,
    val maxTheory: Int = 80,
    val internalMarks: Int,
    val maxInternal: Int = 20,
    val remarks: String
)

@Entity(tableName = "fee_invoices")
data class FeeInvoiceEntity(
    @PrimaryKey val id: String,
    val studentId: String,
    val termName: String,
    val tuitionFee: Int,
    val labSmartFee: Int,
    val transportFee: Int,
    val annualCharges: Int,
    val dueDate: String,
    val status: String, // PAID, UPCOMING, OVERDUE
    val receiptNo: String = "",
    val transactionId: String = "",
    val paidOn: String = "",
    val paymentMethod: String = ""
) {
    val totalAmount: Int
        get() = tuitionFee + labSmartFee + transportFee + annualCharges
}

@Entity(tableName = "circulars")
data class CircularEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // Academic, Exam, Holiday, Sports, Urgent
    val body: String,
    val date: String,
    val author: String,
    val isUrgent: Boolean = false,
    val isBookmarked: Boolean = false,
    val isRead: Boolean = false
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val threadId: String, // teacher employeeId
    val senderName: String,
    val senderRole: String,
    val text: String,
    val timestamp: String,
    val isFromParent: Boolean
)

@Entity(tableName = "ptm_slots")
data class PtmSlotEntity(
    @PrimaryKey val id: String,
    val teacherName: String,
    val subject: String,
    val dateLabel: String,
    val timeSlot: String,
    val isBooked: Boolean,
    val bookedBy: String = "",
    val purpose: String = ""
)

@Entity(tableName = "house_points")
data class HousePointEntity(
    @PrimaryKey val houseName: String, // Ganga, Yamuna, Sutlej, Chenab
    val motto: String,
    val captainName: String,
    val academics: Int,
    val sports: Int,
    val discipline: Int,
    val cultural: Int
) {
    val total: Int
        get() = academics + sports + discipline + cultural
}

@Entity(tableName = "admission_inquiries")
data class AdmissionInquiryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val studentName: String,
    val dob: String,
    val targetClass: String,
    val parentName: String,
    val phone: String,
    val email: String,
    val previousSchool: String,
    val status: String, // NEW, REVIEWING, SCHEDULED, ENROLLED
    val submittedOn: String
)
