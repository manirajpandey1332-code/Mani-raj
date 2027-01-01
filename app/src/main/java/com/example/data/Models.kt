package com.example.data

import androidx.annotation.DrawableRes

enum class UserRole(
    val displayName: String,
    val shortLabel: String,
    val subtitle: String,
    val demoId: String
) {
    STUDENT(
        displayName = "Student",
        shortLabel = "Student",
        subtitle = "Class 9-A • Aarav Sharma",
        demoId = "RNS/2020/0942"
    ),
    PARENT(
        displayName = "Parent",
        shortLabel = "Parent",
        subtitle = "Mr. Rohit Sharma (2 Wards)",
        demoId = "PAR-2020-0942"
    ),
    TEACHER(
        displayName = "Teacher",
        shortLabel = "Teacher",
        subtitle = "Mrs. Sunita Verma • PGT Maths",
        demoId = "EMP-1042"
    ),
    ADMIN(
        displayName = "Principal / Admin",
        shortLabel = "Admin",
        subtitle = "Dr. Anand Prakash • Principal",
        demoId = "ADM-0001"
    ),
    GUEST(
        displayName = "Public / Guest",
        shortLabel = "Guest",
        subtitle = "Admissions & Campus Info",
        demoId = "GUEST"
    )
}

enum class AppScreen(val route: String, val label: String) {
    DASHBOARD("dashboard", "Home"),
    ACADEMICS("academics", "Academics"),
    ATTENDANCE("attendance", "Attendance"),
    EXAMS("exams", "Exams"),
    FEES("fees", "Fees"),
    COMMUNICATION("communication", "Connect"),
    TRANSPORT("transport", "Transport"),
    CAMPUS_LIFE("campus_life", "Campus"),
    ID_CARD("id_card", "ID Card"),
    DIRECTORY("directory", "Directory"),
    ADMISSIONS("admissions", "Admissions")
}

data class TimetablePeriod(
    val periodNo: Int,
    val timeSlot: String,
    val subject: String,
    val teacher: String,
    val room: String,
    val isSubstitution: Boolean = false,
    val substitutionNote: String = ""
)

data class StudyMaterial(
    val id: Int,
    val className: String,
    val subject: String,
    val title: String,
    val type: String, // NCERT Notes, Sample Paper, Holiday HW, Video
    val sizeOrDuration: String,
    val uploadedOn: String
)

data class ExamDateEntry(
    val date: String,
    val day: String,
    val examName: String,
    val className: String,
    val subject: String,
    val time: String,
    val syllabusTag: String
)

data class BusStop(
    val name: String,
    val scheduledTime: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean = false,
    val isStudentStop: Boolean = false
)

data class BusRoute(
    val routeNo: String,
    val busNumber: String,
    val driverName: String,
    val driverPhone: String,
    val conductorName: String,
    val conductorPhone: String,
    val currentStatus: String,
    val etaMinutes: Int,
    val stops: List<BusStop>
)

data class SchoolEvent(
    val id: Int,
    val title: String,
    val date: String,
    val month: String,
    val category: String,
    val venue: String,
    val description: String
)

data class GalleryItem(
    val id: Int,
    val title: String,
    val category: String,
    val caption: String,
    @DrawableRes val imageRes: Int
)

data class Achievement(
    val id: Int,
    val title: String,
    val studentName: String,
    val className: String,
    val category: String,
    val detail: String,
    val year: String
)

data class FacilityInfo(
    val title: String,
    val subtitle: String,
    val detail: String,
    @DrawableRes val imageRes: Int? = null
)

data class ChatUiMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val isError: Boolean = false,
    val isStreaming: Boolean = false
)

fun computeCbseGrade(percentage: Double): String = when {
    percentage >= 91.0 -> "A1"
    percentage >= 81.0 -> "A2"
    percentage >= 71.0 -> "B1"
    percentage >= 61.0 -> "B2"
    percentage >= 51.0 -> "C1"
    percentage >= 41.0 -> "C2"
    percentage >= 33.0 -> "D"
    else -> "E"
}

fun formatInr(amount: Int): String {
    val str = amount.toString()
    if (str.length <= 3) return "₹$str"
    val lastThree = str.takeLast(3)
    var remaining = str.dropLast(3)
    val groups = mutableListOf<String>()
    while (remaining.length > 2) {
        groups.add(0, remaining.takeLast(2))
        remaining = remaining.dropLast(2)
    }
    if (remaining.isNotEmpty()) {
        groups.add(0, remaining)
    }
    return "₹${groups.joinToString(",")},$lastThree"
}
