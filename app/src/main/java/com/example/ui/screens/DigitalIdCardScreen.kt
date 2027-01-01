package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.StudentEntity
import com.example.data.UserRole
import com.example.ui.components.RnsCrestImage
import com.example.ui.components.houseColor
import com.example.ui.components.shareTextDocument
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.DpsEmerald
import com.example.ui.theme.DpsEmeraldDark
import kotlin.math.abs

@Composable
fun DigitalIdCardScreen(
    role: UserRole,
    student: StudentEntity?
) {
    var flipped by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 240f),
        label = "idCardFlip"
    )
    val context = LocalContext.current

    val isStaff = role == UserRole.TEACHER || role == UserRole.ADMIN
    val fullName = when (role) {
        UserRole.TEACHER -> "Mrs. Sunita Verma"
        UserRole.ADMIN -> "Dr. Anand Prakash"
        else -> student?.fullName ?: "Aarav Sharma"
    }
    val idNumber = when (role) {
        UserRole.TEACHER -> "EMP-1042"
        UserRole.ADMIN -> "ADM-0001"
        else -> student?.admissionNo ?: "RNS/2020/0942"
    }
    val secondaryLabel = when (role) {
        UserRole.TEACHER -> "PGT Mathematics • Class Teacher 9-A"
        UserRole.ADMIN -> "Principal • RNS Delhi Public School"
        else -> "${student?.className ?: "Class 9"} - Section ${student?.section ?: "A"} • Roll No. ${student?.rollNo ?: 1}"
    }
    val houseName = student?.houseName ?: "Ganga"
    val bloodGroup = if (isStaff) "O+" else (student?.bloodGroup ?: "B+")
    val busRoute = if (isStaff) "Staff Shuttle / Self" else "${student?.busRoute ?: "R-04"} (${student?.busStop ?: "Sector 15"})"
    val emergency = if (isStaff) "+91 98101 10001" else (student?.emergencyContact ?: "+91 98104 22190")

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Digital Campus Identity Card",
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = "Tap the card to flip for Gate QR & emergency details",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Box(
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
                    .height(420.dp)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 14f * density
                    }
                    .clickable { flipped = !flipped }
                    .testTag("digital_id_card"),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    // FRONT SIDE
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(2.dp, AcademicGold),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            // Top Emerald Header
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Brush.horizontalGradient(listOf(DpsEmeraldDark, DpsEmerald)))
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RnsCrestImage(size = 46.dp)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = "RNS DELHI PUBLIC SCHOOL",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Service Before Self • Session 2026–27",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = AcademicGold
                                        )
                                    }
                                }
                            }

                            // Card Body
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.surface)
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(92.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primaryContainer)
                                        .padding(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Person,
                                        contentDescription = "Profile photo placeholder",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(54.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = fullName,
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = secondaryLabel,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(10.dp))

                                if (!isStaff) {
                                    Surface(
                                        color = houseColor(houseName),
                                        shape = RoundedCornerShape(999.dp)
                                    ) {
                                        Text(
                                            text = "$houseName HOUSE",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                        )
                                    }
                                } else {
                                    Surface(
                                        color = AcademicGold,
                                        shape = RoundedCornerShape(999.dp)
                                    ) {
                                        Text(
                                            text = "FACULTY & STAFF",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DpsEmeraldDark,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))
                                HorizontalDivider()
                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    IdField(if (isStaff) "Employee ID" else "Admission No.", idNumber)
                                    IdField("Blood Group", bloodGroup)
                                    IdField("Valid Till", "31 Mar 2027")
                                }
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "Authorised Signature • Principal, RNS DPS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    // BACK SIDE (mirrored back upright)
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(2.dp, AcademicGold),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    Icons.Filled.QrCode2,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Gate & Library Verification",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))

                            // Deterministic QR Pattern Canvas
                            Surface(
                                color = Color.White,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                QrMatrixCanvas(
                                    seed = idNumber,
                                    modifier = Modifier
                                        .size(144.dp)
                                        .padding(12.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))

                            // Linear Barcode Canvas
                            BarcodeCanvas(
                                seed = idNumber,
                                modifier = Modifier
                                    .fillMaxWidth(0.8f)
                                    .height(34.dp)
                            )
                            Text(
                                text = idNumber,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(12.dp))

                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Transport:", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(busRoute, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Emergency:", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.Phone, contentDescription = null, modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.primary)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(emergency, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                                if (!isStaff) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Guardian:", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(student?.parentName ?: "Mr. Rohit Sharma", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = "If found, please return to RNS DPS Campus, Sector 12, New Delhi • +91 11 4500 2200",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = { flipped = !flipped },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Filled.Flip, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (flipped) "Show Front" else "Flip Card")
                }
                Button(
                    onClick = {
                        val summary = """
                            RNS DELHI PUBLIC SCHOOL — DIGITAL ID CARD
                            Name: $fullName
                            ID: $idNumber
                            Details: $secondaryLabel
                            House: $houseName | Blood Group: $bloodGroup
                            Transport: $busRoute
                            Emergency Contact: $emergency
                            Valid Till: 31 Mar 2027
                        """.trimIndent()
                        shareTextDocument(context, "RNS DPS Digital ID Card - $fullName", summary)
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share / Print")
                }
            }
        }
        item { Spacer(modifier = Modifier.height(72.dp)) }
    }
}

@Composable
private fun IdField(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun QrMatrixCanvas(seed: String, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val grid = 15
        val cell = size.width / grid
        val hashBase = seed.hashCode()

        fun drawFinder(col: Int, row: Int) {
            drawRect(Color.Black, Offset(col * cell, row * cell), Size(5 * cell, 5 * cell))
            drawRect(Color.White, Offset((col + 1) * cell, (row + 1) * cell), Size(3 * cell, 3 * cell))
            drawRect(DpsEmerald, Offset((col + 2) * cell, (row + 2) * cell), Size(cell, cell))
        }

        drawFinder(0, 0)
        drawFinder(grid - 5, 0)
        drawFinder(0, grid - 5)

        for (r in 0 until grid) {
            for (c in 0 until grid) {
                val inFinder = (r < 6 && c < 6) || (r < 6 && c >= grid - 6) || (r >= grid - 6 && c < 6)
                if (!inFinder) {
                    val v = abs((hashBase * 31 + r * 17 + c * 13) % 7)
                    if (v % 2 == 0) {
                        drawRect(Color(0xFF10211B), Offset(c * cell, r * cell), Size(cell * 0.92f, cell * 0.92f))
                    }
                }
            }
        }
    }
}

@Composable
private fun BarcodeCanvas(seed: String, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val bars = 42
        val step = size.width / bars
        val hashBase = seed.hashCode()
        for (i in 0 until bars) {
            val thin = abs((hashBase + i * 29) % 3) != 0
            val w = if (thin) step * 0.45f else step * 0.78f
            drawRect(
                color = Color(0xFF10211B),
                topLeft = Offset(i * step, 0f),
                size = Size(w, size.height)
            )
        }
    }
}
