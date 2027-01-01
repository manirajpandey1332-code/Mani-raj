package com.example.data

import com.example.R

object SeedData {
    val students = listOf(
        StudentEntity("S01", "RNS/2020/0942", "Aarav Sharma", "Class 9", "A", 1, "Ganga", "B+", "R-04", "Sector 15 Metro Gate", "Mr. Rohit Sharma", "+91 98104 22190", "14 Aug 2012", isChildOfDemoParent = true),
        StudentEntity("S02", "RNS/2022/0518", "Ananya Sharma", "Class 5", "B", 6, "Sutlej", "O+", "R-04", "Sector 15 Metro Gate", "Mr. Rohit Sharma", "+91 98104 22190", "03 Feb 2016", isChildOfDemoParent = true),
        StudentEntity("S03", "RNS/2020/0943", "Diya Nair", "Class 9", "A", 2, "Yamuna", "A+", "R-02", "Green Park Extension", "Mrs. Lakshmi Nair", "+91 98112 74512", "22 Nov 2012"),
        StudentEntity("S04", "RNS/2020/0944", "Kabir Malhotra", "Class 9", "A", 3, "Chenab", "AB+", "R-01", "Vasant Kunj Sector C", "Mr. Vivek Malhotra", "+91 98990 11234", "09 May 2012"),
        StudentEntity("S05", "RNS/2020/0945", "Meera Patel", "Class 9", "A", 4, "Ganga", "O+", "R-03", "Dwarka Sector 10", "Mr. Suresh Patel", "+91 98711 33409", "18 Sep 2012"),
        StudentEntity("S06", "RNS/2020/0946", "Rohan Verma", "Class 9", "A", 5, "Sutlej", "B-", "R-02", "Hauz Khas Enclave", "Mr. Manoj Verma", "+91 98100 99812", "27 Jan 2012"),
        StudentEntity("S07", "RNS/2020/0947", "Saanvi Gupta", "Class 9", "A", 6, "Yamuna", "A+", "R-04", "Model Town Phase 2", "Dr. Neha Gupta", "+91 99102 65431", "11 Mar 2012"),
        StudentEntity("S08", "RNS/2020/0948", "Vivaan Joshi", "Class 9", "A", 7, "Chenab", "O-", "R-01", "Saket Block J", "Mr. Sanjay Joshi", "+91 98188 77621", "30 Jul 2012"),
        StudentEntity("S09", "RNS/2020/0949", "Ishita Chatterjee", "Class 9", "A", 8, "Ganga", "B+", "R-03", "Mayur Vihar Phase 1", "Mr. Subhash Chatterjee", "+91 98731 44500", "04 Dec 2012"),
        StudentEntity("S10", "RNS/2020/0950", "Arjun Reddy", "Class 9", "A", 9, "Sutlej", "A-", "R-02", "Defence Colony", "Mrs. Kavya Reddy", "+91 99990 12345", "19 Oct 2012"),
        StudentEntity("S11", "RNS/2020/0951", "Priya Kulkarni", "Class 9", "A", 10, "Yamuna", "AB-", "R-04", "Civil Lines", "Mr. Amit Kulkarni", "+91 98111 88770", "08 Jun 2012"),
        StudentEntity("S12", "RNS/2018/0104", "Aditya Singh", "Class 12", "A", 1, "Chenab", "O+", "R-01", "Greater Kailash II", "Col. R.P. Singh", "+91 98109 66543", "15 Apr 2009"),
        StudentEntity("S13", "RNS/2019/0312", "Neha Deshmukh", "Class 10", "B", 4, "Ganga", "A+", "R-03", "Rohini Sector 8", "Mr. Prakash Deshmukh", "+91 98715 90876", "26 Feb 2011"),
        StudentEntity("S14", "RNS/2024/0089", "Reyansh Kapoor", "Class 1", "A", 3, "Yamuna", "B+", "R-04", "Ashok Vihar", "Mrs. Pooja Kapoor", "+91 99105 33221", "12 Aug 2020")
    )

    val teachers = listOf(
        TeacherEntity("T01", "EMP-1042", "Mrs. Sunita Verma", "PGT Mathematics", "Mathematics", "Class 9-A", "+91 98101 10042", "Mon–Fri, 2:00–3:00 PM"),
        TeacherEntity("T02", "EMP-1018", "Dr. Rajesh Kulkarni", "HOD Science", "Science", "Class 10-A", "+91 98101 10018", "Mon–Thu, 1:30–2:30 PM"),
        TeacherEntity("T03", "EMP-1055", "Ms. Meera Nair", "TGT English", "English", "Class 9-B", "+91 98101 10055", "Tue–Fri, 2:15–3:00 PM"),
        TeacherEntity("T04", "EMP-1063", "Mr. Vikramaditya Rao", "PGT Social Science", "Social Science", "Class 11-A", "+91 98101 10063", "Mon–Wed, 2:00–2:45 PM"),
        TeacherEntity("T05", "EMP-1071", "Smt. Kavita Joshi", "TGT Hindi & Sanskrit", "Hindi", "Class 8-A", "+91 98101 10071", "Tue–Sat, 1:45–2:30 PM"),
        TeacherEntity("T06", "EMP-1088", "Mr. Arjun Menon", "HOD Computer Science", "IT / AI", "Class 12-A", "+91 98101 10088", "Mon–Fri, 2:30–3:15 PM"),
        TeacherEntity("T07", "EMP-1094", "Mr. Harpreet Singh", "Director Physical Education", "Sports", "-", "+91 98101 10094", "Mon–Sat, 3:00–4:00 PM", statusToday = "On Duty (Meet)")
    )

    val homework = listOf(
        HomeworkEntity(1, "Class 9-A", "Mathematics", "Quadratic Equations Practice Set", "Solve Exercise 4.3 Q1 to Q8 from NCERT textbook showing complete factorization steps.", "Mrs. Sunita Verma", "02 Jan 2027", "Ch4_Factorization_Notes.pdf", "Pending"),
        HomeworkEntity(2, "Class 9-A", "Science", "Newton's Laws Lab Observation", "Complete observation table for Force & Momentum experiment performed in Physics Lab 2.", "Dr. Rajesh Kulkarni", "03 Jan 2027", "Physics_Lab_Worksheet.pdf", "Submitted"),
        HomeworkEntity(3, "Class 9-A", "English", "Analytical Paragraph Writing", "Write a 150-word analytical paragraph on India's renewable energy adoption chart.", "Ms. Meera Nair", "04 Jan 2027", "Energy_Chart_Ref.png", "Pending"),
        HomeworkEntity(4, "Class 9-A", "Social Science", "French Revolution Timeline", "Prepare an illustrated timeline chart highlighting key milestones from 1789 to 1799.", "Mr. Vikramaditya Rao", "05 Jan 2027", "History_Map_Guide.pdf", "Checked"),
        HomeworkEntity(5, "Class 9-A", "Hindi", "Kshitij Chapter 5 Summary", "Write central theme and answers for questions 1–5 from Premchand's Do Bailon Ki Katha.", "Smt. Kavita Joshi", "04 Jan 2027", "Hindi_QA_Sheet.pdf", "Pending"),
        HomeworkEntity(6, "Class 9-A", "Sanskrit", "Dhatu Roop Conjugation", "Practice and memorize 'Path' and 'Gam' Dhatu in Lat, Lrit, and Lang Lakar.", "Smt. Kavita Joshi", "06 Jan 2027", "Sanskrit_Grammar.pdf", "Submitted"),
        HomeworkEntity(7, "Class 9-A", "IT / AI", "Python Lists & Loops Mini Task", "Write a Python program to calculate student average marks and print CBSE grade.", "Mr. Arjun Menon", "05 Jan 2027", "python_grading_starter.py", "Checked"),
        HomeworkEntity(8, "Class 9-A", "Mathematics", "Surface Areas & Volumes Quiz Prep", "Revise formulas for cone, sphere, and hemisphere before Monday's surprise test.", "Mrs. Sunita Verma", "06 Jan 2027", "Mensuration_Formula_Sheet.pdf", "Pending"),
        HomeworkEntity(9, "Class 9-A", "Science", "Structure of Atom Diagram", "Draw neatly labelled Rutherford and Bohr atomic models in your chemistry notebook.", "Dr. Rajesh Kulkarni", "07 Jan 2027", "Atom_Models_Ref.png", "Checked"),
        HomeworkEntity(10, "Class 9-A", "Social Science", "Drainage Map Work (India)", "Locate major Himalayan and Peninsular rivers on a blank outline map of India.", "Mr. Vikramaditya Rao", "08 Jan 2027", "India_River_Map.pdf", "Pending"),
        HomeworkEntity(11, "Class 5-B", "Mathematics", "Fractions Word Problems", "Solve workbook page 42 problems on adding and comparing unlike fractions.", "Mrs. Sunita Verma", "03 Jan 2027", "Fractions_WB_42.pdf", "Pending"),
        HomeworkEntity(12, "Class 5-B", "English", "Story Book Review", "Write 8 lines describing your favourite character from the library reading book.", "Ms. Meera Nair", "05 Jan 2027", "Book_Review_Template.pdf", "Submitted")
    )

    fun generateAttendanceRecords(): List<AttendanceRecordEntity> {
        val list = mutableListOf<AttendanceRecordEntity>()
        val holidays = setOf(
            "2026-10-20",
            "2026-11-08",
            "2026-11-09",
            "2026-12-25"
        )
        val targetStudents = students.take(11)
        val dates = DateUtils.isoDateRangeExcludingSundays(2026, 12, 31, 85)
        dates.forEachIndexed { dayIndex, iso ->
            for (stu in targetStudents) {
                val status = when {
                    iso in holidays -> "HOLIDAY"
                    stu.id == "S01" && dayIndex in setOf(14, 38, 62) -> "ABSENT"
                    stu.id == "S01" && dayIndex in setOf(23, 51) -> "LATE"
                    stu.id == "S01" && dayIndex == 45 -> "HALF_DAY"
                    stu.id == "S02" && dayIndex in setOf(9, 27, 44, 59, 68, 72) -> "ABSENT"
                    stu.id == "S02" && dayIndex in setOf(16, 33, 55) -> "LATE"
                    stu.id == "S04" && (dayIndex % 4 == 0) -> "ABSENT"
                    stu.id == "S06" && (dayIndex % 9 == 0) -> "LATE"
                    stu.id == "S08" && (dayIndex % 7 == 0) -> "ABSENT"
                    else -> "PRESENT"
                }
                list.add(AttendanceRecordEntity("${stu.id}_$iso", stu.id, iso, status))
            }
        }
        return list
    }

    val leaveRequests = listOf(
        LeaveRequestEntity(1, "S01", "Aarav Sharma", "Class 9-A", "18 Dec 2026", "19 Dec 2026", "Attending cousin's wedding in Jaipur.", "", "APPROVED", "12 Dec 2026"),
        LeaveRequestEntity(2, "S01", "Aarav Sharma", "Class 9-A", "04 Jan 2027", "05 Jan 2027", "Dental check-up and follow-up visit.", "dental_note.pdf", "PENDING", "30 Dec 2026"),
        LeaveRequestEntity(3, "S04", "Kabir Malhotra", "Class 9-A", "02 Jan 2027", "03 Jan 2027", "Viral fever; doctor advised 2 days rest.", "medical_cert.jpg", "PENDING", "31 Dec 2026"),
        LeaveRequestEntity(4, "S02", "Ananya Sharma", "Class 5-B", "10 Nov 2026", "11 Nov 2026", "Family function out of station.", "", "APPROVED", "06 Nov 2026")
    )

    val examMarks = listOf(
        // Aarav Sharma - Term 1
        ExamMarkEntity("S01_T1_Math", "S01", "Term 1 (Half-Yearly)", "Mathematics", 74, 80, 19, 20, "Excellent analytical precision."),
        ExamMarkEntity("S01_T1_Sci", "S01", "Term 1 (Half-Yearly)", "Science", 71, 80, 18, 20, "Strong lab skills and concepts."),
        ExamMarkEntity("S01_T1_Eng", "S01", "Term 1 (Half-Yearly)", "English", 69, 80, 19, 20, "Creative writing stands out."),
        ExamMarkEntity("S01_T1_SST", "S01", "Term 1 (Half-Yearly)", "Social Science", 66, 80, 18, 20, "Good map accuracy; revise dates."),
        ExamMarkEntity("S01_T1_Hin", "S01", "Term 1 (Half-Yearly)", "Hindi", 68, 80, 17, 20, "Steady improvement in grammar."),
        ExamMarkEntity("S01_T1_IT", "S01", "Term 1 (Half-Yearly)", "IT / AI", 77, 80, 20, 20, "Top scorer in Python practicals!"),
        // Aarav Sharma - Term 2
        ExamMarkEntity("S01_T2_Math", "S01", "Term 2 (Periodic Test)", "Mathematics", 76, 80, 20, 20, "Consistent excellence."),
        ExamMarkEntity("S01_T2_Sci", "S01", "Term 2 (Periodic Test)", "Science", 74, 80, 19, 20, "Clear improvement in Physics."),
        ExamMarkEntity("S01_T2_Eng", "S01", "Term 2 (Periodic Test)", "English", 72, 80, 19, 20, "Confident articulation."),
        ExamMarkEntity("S01_T2_SST", "S01", "Term 2 (Periodic Test)", "Social Science", 70, 80, 19, 20, "Well-structured answers."),
        ExamMarkEntity("S01_T2_Hin", "S01", "Term 2 (Periodic Test)", "Hindi", 71, 80, 18, 20, "Neat presentation."),
        ExamMarkEntity("S01_T2_IT", "S01", "Term 2 (Periodic Test)", "IT / AI", 79, 80, 20, 20, "Outstanding logic & AI project."),
        // Ananya Sharma - Term 1
        ExamMarkEntity("S02_T1_Math", "S02", "Term 1 (Half-Yearly)", "Mathematics", 70, 80, 18, 20, "Bright problem solver."),
        ExamMarkEntity("S02_T1_Eng", "S02", "Term 1 (Half-Yearly)", "English", 73, 80, 19, 20, "Avid reader and speaker."),
        ExamMarkEntity("S02_T1_EVS", "S02", "Term 1 (Half-Yearly)", "Science / EVS", 75, 80, 19, 20, "Curious and observant."),
        ExamMarkEntity("S02_T1_Hin", "S02", "Term 1 (Half-Yearly)", "Hindi", 67, 80, 18, 20, "Very good handwriting.")
    )

    val feeInvoices = listOf(
        FeeInvoiceEntity("INV-2627-Q1", "S01", "Quarter 1 (Apr–Jun 2026)", 18500, 3200, 4800, 6500, "15 Apr 2026", "PAID", "RNS/REC/260412", "UPI202604128891", "12 Apr 2026", "UPI"),
        FeeInvoiceEntity("INV-2627-Q2", "S01", "Quarter 2 (Jul–Sep 2026)", 18500, 3200, 4800, 0, "15 Jul 2026", "PAID", "RNS/REC/260711", "HDFC202607114402", "11 Jul 2026", "Net Banking"),
        FeeInvoiceEntity("INV-2627-Q3", "S01", "Quarter 3 (Oct–Dec 2026)", 18500, 3200, 4800, 0, "15 Dec 2026", "OVERDUE"),
        FeeInvoiceEntity("INV-2627-Q4", "S01", "Quarter 4 (Jan–Mar 2027)", 18500, 3200, 4800, 0, "20 Jan 2027", "UPCOMING"),
        FeeInvoiceEntity("INV-S02-Q3", "S02", "Quarter 3 (Oct–Dec 2026)", 14200, 2200, 4800, 0, "15 Dec 2026", "PAID", "RNS/REC/261209", "CARD202612091123", "09 Dec 2026", "Credit Card"),
        FeeInvoiceEntity("INV-S02-Q4", "S02", "Quarter 4 (Jan–Mar 2027)", 14200, 2200, 4800, 0, "20 Jan 2027", "UPCOMING")
    )

    val circulars = listOf(
        CircularEntity(1, "Winter Timings & Uniform Advisory", "Urgent", "Due to prevailing cold wave conditions, school timings from 04 Jan 2027 will be 8:30 AM to 2:20 PM. All students must wear full winter uniform including emerald blazer and tie.", "31 Dec 2026", "Office of the Principal", isUrgent = true, isBookmarked = true),
        CircularEntity(2, "Annual Sports Meet 2027 Trials", "Sports", "Selection trials for Inter-House Athletics, Cricket, Basketball, and Relay races begin on 09 Jan 2027 at the RNS DPS Sports Pavilion.", "29 Dec 2026", "Mr. Harpreet Singh", isUrgent = false),
        CircularEntity(3, "Periodic Test-3 & Pre-Board Date Sheet", "Exam", "The official schedule for Classes 9–12 Periodic Test-3 and Pre-Board examinations is now published under the Exams module. Syllabus closes on 10 Jan.", "27 Dec 2026", "Examination Controller", isUrgent = true),
        CircularEntity(4, "Republic Day Cultural Practice", "Holiday", "Students selected for choir, parade, and classical dance will attend rehearsals during 7th & 8th periods starting Monday. School remains closed on 26 Jan after flag hoisting.", "24 Dec 2026", "Cultural Committee"),
        CircularEntity(5, "Science & AI Exhibition Registrations", "Academic", "Teams of 2–3 students from Classes 6–12 may register working prototypes for 'Innovate for Bharat 2027' with Dr. Rajesh Kulkarni before 12 Jan 2027.", "22 Dec 2026", "HOD Science & Robotics"),
        CircularEntity(6, "Parent-Teacher Meeting (PTM) Slot Booking", "Academic", "The Term 2 PTM will be held on Saturday, 16 Jan 2027 (9:00 AM – 1:00 PM). Parents are requested to reserve a 10-minute slot through the Connect tab.", "20 Dec 2026", "Academic Coordinator", isRead = true)
    )

    val chatMessages = listOf(
        ChatMessageEntity(1, "T01", "Mrs. Sunita Verma", "Teacher", "Good afternoon Mr. Sharma! Aarav scored 96/100 in the Quadratic Equations worksheet. Please remind him to submit the mensuration quiz sheet by Friday.", "10:15 AM", isFromParent = false),
        ChatMessageEntity(2, "T01", "Mr. Rohit Sharma", "Parent", "Thank you ma'am for the update! We will make sure he revises all surface area formulas tonight.", "10:42 AM", isFromParent = true),
        ChatMessageEntity(3, "T01", "Mrs. Sunita Verma", "Teacher", "Wonderful. Also looking forward to meeting you at the upcoming PTM on 16 January.", "11:05 AM", isFromParent = false),
        ChatMessageEntity(4, "T02", "Dr. Rajesh Kulkarni", "Teacher", "Hello! Aarav's team has been shortlisted for the Science & AI Exhibition regional showcase.", "Yesterday", isFromParent = false)
    )

    val ptmSlots = listOf(
        PtmSlotEntity("PTM-1", "Mrs. Sunita Verma", "Mathematics (Class Teacher)", "16 Jan 2027", "09:00 AM – 09:10 AM", true, "Mrs. Lakshmi Nair", "Discuss geometry accuracy"),
        PtmSlotEntity("PTM-2", "Mrs. Sunita Verma", "Mathematics (Class Teacher)", "16 Jan 2027", "09:20 AM – 09:30 AM", false),
        PtmSlotEntity("PTM-3", "Mrs. Sunita Verma", "Mathematics (Class Teacher)", "16 Jan 2027", "09:40 AM – 09:50 AM", false),
        PtmSlotEntity("PTM-4", "Dr. Rajesh Kulkarni", "Science", "16 Jan 2027", "10:00 AM – 10:10 AM", false),
        PtmSlotEntity("PTM-5", "Dr. Rajesh Kulkarni", "Science", "16 Jan 2027", "10:15 AM – 10:25 AM", true, "Dr. Neha Gupta", "Lab project feedback"),
        PtmSlotEntity("PTM-6", "Ms. Meera Nair", "English", "16 Jan 2027", "10:30 AM – 10:40 AM", false),
        PtmSlotEntity("PTM-7", "Mr. Vikramaditya Rao", "Social Science", "16 Jan 2027", "11:00 AM – 11:10 AM", false),
        PtmSlotEntity("PTM-8", "Mr. Arjun Menon", "IT / AI", "16 Jan 2027", "11:20 AM – 11:30 AM", false)
    )

    val housePoints = listOf(
        HousePointEntity("Ganga", "Flowing Towards Excellence", "Aarav Sharma (9-A)", 420, 385, 310, 295),
        HousePointEntity("Yamuna", "Perseverance & Grace", "Diya Nair (9-A)", 395, 360, 330, 310),
        HousePointEntity("Sutlej", "Strength in Unity", "Arjun Reddy (9-A)", 380, 415, 290, 275),
        HousePointEntity("Chenab", "Courage & Honour", "Aditya Singh (12-A)", 365, 340, 305, 325)
    )

    val admissionInquiries = listOf(
        AdmissionInquiryEntity(1, "Kavyansh Mehta", "14 May 2021", "Nursery", "Mr. Siddharth Mehta", "+91 98110 22334", "siddharth.m@email.com", "Playway Stepping Stones", "NEW", "31 Dec 2026"),
        AdmissionInquiryEntity(2, "Riya Banerjee", "08 Aug 2015", "Class 6", "Mrs. Anjali Banerjee", "+91 98711 55667", "anjali.b@email.com", "St. Xavier's Academy", "REVIEWING", "29 Dec 2026"),
        AdmissionInquiryEntity(3, "Devansh Tiwari", "21 Jan 2010", "Class 11 (Science)", "Mr. Rajesh Tiwari", "+91 99100 88990", "r.tiwari@email.com", "Modern Public School", "SCHEDULED", "27 Dec 2026"),
        AdmissionInquiryEntity(4, "Aanya Saxena", "03 Mar 2018", "Class 3", "Mrs. Kriti Saxena", "+91 98991 33442", "kriti.s@email.com", "Kendriya Vidyalaya", "ENROLLED", "21 Dec 2026")
    )

    val timetableByDay: Map<String, List<TimetablePeriod>> = mapOf(
        "Mon" to listOf(
            TimetablePeriod(1, "08:30 – 09:10", "Mathematics", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(2, "09:10 – 09:50", "Science (Physics)", "Dr. Rajesh Kulkarni", "Lab 2"),
            TimetablePeriod(3, "09:50 – 10:30", "English", "Ms. Meera Nair", "Room 204"),
            TimetablePeriod(4, "10:50 – 11:30", "Social Science", "Mr. Vikramaditya Rao", "Room 204"),
            TimetablePeriod(5, "11:30 – 12:10", "IT / AI Lab", "Mr. Arjun Menon", "Comp Lab 1", isSubstitution = false),
            TimetablePeriod(6, "12:10 – 12:50", "Hindi", "Smt. Kavita Joshi", "Room 204"),
            TimetablePeriod(7, "12:50 – 01:30", "Sports / PT", "Mr. Harpreet Singh", "Ground A", isSubstitution = true, substitutionNote = "Covered by Mr. R. Nair (Library) due to Meet trials")
        ),
        "Tue" to listOf(
            TimetablePeriod(1, "08:30 – 09:10", "Science (Chemistry)", "Dr. Rajesh Kulkarni", "Chem Lab"),
            TimetablePeriod(2, "09:10 – 09:50", "Mathematics", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(3, "09:50 – 10:30", "Sanskrit", "Smt. Kavita Joshi", "Room 204"),
            TimetablePeriod(4, "10:50 – 11:30", "English", "Ms. Meera Nair", "Room 204"),
            TimetablePeriod(5, "11:30 – 12:10", "Social Science", "Mr. Vikramaditya Rao", "Room 204"),
            TimetablePeriod(6, "12:10 – 12:50", "Library", "Ms. Meera Nair", "Central Library"),
            TimetablePeriod(7, "12:50 – 01:30", "Music / Art", "Ms. Pooja Sen", "Auditorium")
        ),
        "Wed" to listOf(
            TimetablePeriod(1, "08:30 – 09:10", "English", "Ms. Meera Nair", "Room 204"),
            TimetablePeriod(2, "09:10 – 09:50", "Mathematics", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(3, "09:50 – 10:30", "Science (Biology)", "Dr. Rajesh Kulkarni", "Bio Lab"),
            TimetablePeriod(4, "10:50 – 11:30", "Hindi", "Smt. Kavita Joshi", "Room 204"),
            TimetablePeriod(5, "11:30 – 12:10", "Social Science", "Mr. Vikramaditya Rao", "Room 204"),
            TimetablePeriod(6, "12:10 – 12:50", "IT / AI Theory", "Mr. Arjun Menon", "Room 204"),
            TimetablePeriod(7, "12:50 – 01:30", "House Activity", "House Mentors", "Courtyard")
        ),
        "Thu" to listOf(
            TimetablePeriod(1, "08:30 – 09:10", "Mathematics", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(2, "09:10 – 09:50", "Social Science", "Mr. Vikramaditya Rao", "Room 204", isSubstitution = true, substitutionNote = "Swap: Mrs. Verma taking Maths revision"),
            TimetablePeriod(3, "09:50 – 10:30", "Science", "Dr. Rajesh Kulkarni", "Lab 2"),
            TimetablePeriod(4, "10:50 – 11:30", "English", "Ms. Meera Nair", "Room 204"),
            TimetablePeriod(5, "11:30 – 12:10", "Sanskrit", "Smt. Kavita Joshi", "Room 204"),
            TimetablePeriod(6, "12:10 – 12:50", "Robotics Club", "Mr. Arjun Menon", "ATL Lab"),
            TimetablePeriod(7, "12:50 – 01:30", "Sports / Cricket", "Mr. Harpreet Singh", "Cricket Oval")
        ),
        "Fri" to listOf(
            TimetablePeriod(1, "08:30 – 09:10", "Hindi", "Smt. Kavita Joshi", "Room 204"),
            TimetablePeriod(2, "09:10 – 09:50", "Mathematics", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(3, "09:50 – 10:30", "IT / AI Lab", "Mr. Arjun Menon", "Comp Lab 1"),
            TimetablePeriod(4, "10:50 – 11:30", "Science", "Dr. Rajesh Kulkarni", "Room 204"),
            TimetablePeriod(5, "11:30 – 12:10", "English", "Ms. Meera Nair", "Room 204"),
            TimetablePeriod(6, "12:10 – 12:50", "Social Science", "Mr. Vikramaditya Rao", "Room 204"),
            TimetablePeriod(7, "12:50 – 01:30", "Value Education", "Mrs. Sunita Verma", "Room 204")
        ),
        "Sat" to listOf(
            TimetablePeriod(1, "08:30 – 09:15", "Assembly & Quiz", "Principal / Houses", "Main Lawn"),
            TimetablePeriod(2, "09:15 – 10:00", "Mathematics Workshop", "Mrs. Sunita Verma", "Room 204"),
            TimetablePeriod(3, "10:00 – 10:45", "Science Olympiad Prep", "Dr. Rajesh Kulkarni", "Lab 2"),
            TimetablePeriod(4, "11:00 – 11:45", "Coding & AI Sprint", "Mr. Arjun Menon", "Comp Lab 1")
        )
    )

    val studyMaterials = listOf(
        StudyMaterial(1, "Class 9", "Mathematics", "NCERT Ch.4: Quadratic Equations Notes", "NCERT Notes", "2.4 MB PDF", "22 Dec 2026"),
        StudyMaterial(2, "Class 9", "Science", "Motion & Force Numericals Bank (50 Qs)", "Sample Paper", "1.8 MB PDF", "20 Dec 2026"),
        StudyMaterial(3, "Class 9", "Social Science", "Complete History Map Pointing Guide", "NCERT Notes", "3.1 MB PDF", "18 Dec 2026"),
        StudyMaterial(4, "Class 9", "English", "CBSE Writing Formats & Exemplars", "Sample Paper", "1.2 MB PDF", "15 Dec 2026"),
        StudyMaterial(5, "Class 9", "IT / AI", "Python Loops Interactive Walkthrough", "Video", "18 min Lecture", "12 Dec 2026"),
        StudyMaterial(6, "Class 9", "Hindi", "Winter Holiday Reading & Essay Pack", "Holiday HW", "950 KB PDF", "28 Dec 2026"),
        StudyMaterial(7, "Class 10", "Mathematics", "Board Pre-Mock Question Paper 2026–27", "Sample Paper", "2.9 MB PDF", "26 Dec 2026")
    )

    val examDateSheet = listOf(
        ExamDateEntry("18 Jan 2027", "Mon", "Periodic Test-3", "Class 9-A", "Mathematics", "08:45 AM – 11:45 AM", "Ch 4, 7, 11"),
        ExamDateEntry("20 Jan 2027", "Wed", "Periodic Test-3", "Class 9-A", "Science", "08:45 AM – 11:45 AM", "Ch 3, 4, 9, 10"),
        ExamDateEntry("22 Jan 2027", "Fri", "Periodic Test-3", "Class 9-A", "English", "08:45 AM – 11:45 AM", "Beehive 5–8 + Grammar"),
        ExamDateEntry("25 Jan 2027", "Mon", "Periodic Test-3", "Class 9-A", "Social Science", "08:45 AM – 11:45 AM", "History 2–3, Geo 3"),
        ExamDateEntry("28 Jan 2027", "Thu", "Periodic Test-3", "Class 9-A", "Hindi / Sanskrit", "08:45 AM – 11:45 AM", "Full Term 2 Prose"),
        ExamDateEntry("30 Jan 2027", "Sat", "Periodic Test-3", "Class 9-A", "IT / AI Practical", "09:00 AM – 12:00 PM", "Python & Data Ethics")
    )

    val busRoutes = listOf(
        BusRoute(
            routeNo = "R-04",
            busNumber = "DL-1PC-4404",
            driverName = "Mr. Rajesh Kumar",
            driverPhone = "+91 98112 44004",
            conductorName = "Mr. Sunil Yadav",
            conductorPhone = "+91 98112 44005",
            currentStatus = "Approaching Sector 15 Metro Gate",
            etaMinutes = 6,
            stops = listOf(
                BusStop("Model Town Phase 2", "07:10 AM", isCompleted = true),
                BusStop("Civil Lines Crossing", "07:22 AM", isCompleted = true),
                BusStop("Ashok Vihar Water Tank", "07:35 AM", isCompleted = true, isCurrent = true),
                BusStop("Sector 15 Metro Gate", "07:45 AM", isCompleted = false, isStudentStop = true),
                BusStop("Pitampura Hub", "07:58 AM", isCompleted = false),
                BusStop("RNS DPS Campus Gate 2", "08:15 AM", isCompleted = false)
            )
        ),
        BusRoute(
            routeNo = "R-01",
            busNumber = "DL-1PC-4101",
            driverName = "Mr. Mahesh Pal",
            driverPhone = "+91 98112 41001",
            conductorName = "Mr. Deepak Rawat",
            conductorPhone = "+91 98112 41002",
            currentStatus = "Departed Saket Block J",
            etaMinutes = 11,
            stops = listOf(
                BusStop("Greater Kailash II", "07:05 AM", isCompleted = true),
                BusStop("Saket Block J", "07:20 AM", isCompleted = true, isCurrent = true),
                BusStop("Vasant Kunj Sector C", "07:40 AM", isCompleted = false),
                BusStop("RNS DPS Campus Gate 1", "08:10 AM", isCompleted = false)
            )
        ),
        BusRoute(
            routeNo = "R-02",
            busNumber = "DL-1PC-4202",
            driverName = "Mr. Satish Sharma",
            driverPhone = "+91 98112 42002",
            conductorName = "Mr. Pankaj Tiwari",
            conductorPhone = "+91 98112 42003",
            currentStatus = "On Time at Hauz Khas",
            etaMinutes = 14,
            stops = listOf(
                BusStop("Defence Colony", "07:12 AM", isCompleted = true),
                BusStop("Green Park Extension", "07:24 AM", isCompleted = true),
                BusStop("Hauz Khas Enclave", "07:36 AM", isCompleted = false, isCurrent = true),
                BusStop("RNS DPS Campus Gate 1", "08:12 AM", isCompleted = false)
            )
        ),
        BusRoute(
            routeNo = "R-03",
            busNumber = "DL-1PC-4303",
            driverName = "Mr. Harish Negi",
            driverPhone = "+91 98112 43003",
            conductorName = "Mr. Manoj Bisht",
            conductorPhone = "+91 98112 43004",
            currentStatus = "At Mayur Vihar Phase 1",
            etaMinutes = 18,
            stops = listOf(
                BusStop("Mayur Vihar Phase 1", "07:08 AM", isCompleted = true, isCurrent = true),
                BusStop("Dwarka Sector 10", "07:32 AM", isCompleted = false),
                BusStop("Rohini Sector 8", "07:50 AM", isCompleted = false),
                BusStop("RNS DPS Campus Gate 2", "08:15 AM", isCompleted = false)
            )
        )
    )

    val schoolEvents = listOf(
        SchoolEvent(1, "Annual Athletics & Sports Meet", "09 Jan", "January 2027", "Sports", "RNS DPS Sports Complex", "Inter-house track & field finals, march past, and prize distribution."),
        SchoolEvent(2, "Innovate for Bharat — Science Expo", "14 Jan", "January 2027", "Academic", "Science & ATL Block", "Working robotics, AI, and sustainable energy models by Classes 6–12."),
        SchoolEvent(3, "Term 2 Parent-Teacher Meeting", "16 Jan", "January 2027", "Academic", "Respective Classrooms", "Individual progress discussions; book 10-min slots in Connect tab."),
        SchoolEvent(4, "78th Republic Day Celebration", "26 Jan", "January 2027", "Holiday", "Main Assembly Lawn", "Flag hoisting at 8:00 AM followed by patriotic choir and parade."),
        SchoolEvent(5, "National Mathematics Olympiad", "06 Feb", "February 2027", "Olympiad", "Examination Hall A", "Level-2 national qualifier round for selected Classes 4–12 scholars."),
        SchoolEvent(6, "Annual Day — 'Rhythm & Heritage'", "20 Feb", "February 2027", "Cultural", "RNS DPS Auditorium", "Grand classical dance, theatre, and achievers felicitation evening.")
    )

    val galleryItems = listOf(
        GalleryItem(1, "Main Heritage Courtyard", "Campus", "Our iconic ivory-and-emerald campus facade bathed in morning light.", R.drawable.img_campus_hero),
        GalleryItem(2, "Innovation & Science Lab", "Labs", "Equipped with brass microscopes, robotics kits, and interactive smartboards.", R.drawable.img_science_lab),
        GalleryItem(3, "Central Scholar Library", "Library", "Over 28,000 curated titles, journals, and sunlit silent reading zones.", R.drawable.img_library),
        GalleryItem(4, "Cricket Oval & Track Complex", "Sports", "International-grade turf pitch, 400m clay running track, and pavilion.", R.drawable.img_sports_ground)
    )

    val achievements = listOf(
        Achievement(1, "All India Rank 14 — CBSE Class 12", "Aditya Singh", "Class 12 (2026)", "Board Topper", "Scored 99.4% aggregate in PCM with Computer Science.", "2026"),
        Achievement(2, "Gold Medal — International Math Olympiad", "Aarav Sharma", "Class 9-A", "Olympiad", "Ranked Zonal #1 and International Top 25 in IMO Stage 2.", "2026"),
        Achievement(3, "National Junior Robotics Champions", "RNS ATL Squad", "Classes 8–10", "Academic", "Won First Prize among 320 schools for Smart Agri-Drone.", "2026"),
        Achievement(4, "CBSE North Zone Cricket Winners", "RNS DPS U-16 XI", "Sports Team", "Sports", "Undefeated tournament champions led by Captain Rohan Verma.", "2026")
    )

    val facilities = listOf(
        FacilityInfo("Smart Classrooms", "72 Digital Rooms", "Interactive 4K panels, acoustic design, and climate-controlled learning spaces.", R.drawable.img_campus_hero),
        FacilityInfo("Science & Robotics Labs", "Physics, Chem, Bio & ATL", "Hands-on CBSE labs alongside an Atal Tinkering Lab for AI & robotics.", R.drawable.img_science_lab),
        FacilityInfo("Central Knowledge Library", "28,000+ Books & E-Journal", "Quiet scholarly zones, CBSE archives, and digital research terminals.", R.drawable.img_library),
        FacilityInfo("Sports & Athletics Complex", "6-Acre Grounds", "Cricket oval, 400m running track, basketball courts, and certified coaches.", R.drawable.img_sports_ground),
        FacilityInfo("GPS Transport & CCTV", "Safety First", "GPS-tracked buses with female attendants and 24x7 campus CCTV monitoring.", null)
    )
}
