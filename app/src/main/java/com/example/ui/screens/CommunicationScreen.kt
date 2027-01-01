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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ChatMessageEntity
import com.example.data.CircularEntity
import com.example.data.PtmSlotEntity
import com.example.data.TeacherEntity
import com.example.data.UserRole
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.StatusPresentGreen

@Composable
fun CommunicationScreen(
    role: UserRole,
    circulars: List<CircularEntity>,
    teachers: List<TeacherEntity>,
    messages: List<ChatMessageEntity>,
    ptmSlots: List<PtmSlotEntity>,
    onPostCircular: (String, String, String, Boolean) -> Unit,
    onToggleBookmark: (CircularEntity) -> Unit,
    onMarkRead: (CircularEntity) -> Unit,
    onSendMessage: (String, String) -> Unit,
    onBookPtm: (PtmSlotEntity, String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var showPostDialog by remember { mutableStateOf(false) }
    var activeTeacherId by remember { mutableStateOf("T01") }
    var bookingSlot by remember { mutableStateOf<PtmSlotEntity?>(null) }

    val categories = listOf("All", "Urgent", "Academic", "Exam", "Holiday", "Sports")
    val filteredCirculars = remember(circulars, searchQuery, selectedCategory) {
        circulars.filter { c ->
            (selectedCategory == "All" || c.category.equals(selectedCategory, true)) &&
                (searchQuery.isBlank() || c.title.contains(searchQuery, true) || c.body.contains(searchQuery, true))
        }
    }

    Column {
        PrimaryTabRow(selectedTabIndex = selectedTab) {
            listOf("Circulars", "Messages", "PTM Booking").forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1) }
                )
            }
        }

        when (selectedTab) {
            0 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (role == UserRole.ADMIN || role == UserRole.TEACHER) {
                        item {
                            Button(
                                onClick = { showPostDialog = true },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Post Official Circular")
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search circulars & notices...") },
                            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat) }
                                )
                            }
                        }
                    }

                    items(filteredCirculars, key = { it.id }) { c ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                1.dp,
                                if (c.isUrgent) MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier.clickable { onMarkRead(c) }
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                        StatusBadge(if (c.isUrgent) "URGENT" else c.category)
                                        if (c.isRead) {
                                            Icon(Icons.Filled.DoneAll, contentDescription = "Read", modifier = Modifier.size(16.dp), tint = StatusPresentGreen)
                                        }
                                    }
                                    IconButton(onClick = { onToggleBookmark(c) }) {
                                        Icon(
                                            imageVector = if (c.isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                            contentDescription = "Bookmark notice",
                                            tint = if (c.isBookmarked) AcademicGold else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Text(c.title, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(c.body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("${c.author} • ${c.date}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            1 -> {
                val activeTeacher = teachers.find { it.id == activeTeacherId } ?: teachers.firstOrNull()
                val threadMessages = messages.filter { it.threadId == activeTeacherId }
                var draftText by remember { mutableStateOf("") }

                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(teachers.take(4)) { t ->
                            FilterChip(
                                selected = t.id == activeTeacherId,
                                onClick = { activeTeacherId = t.id },
                                label = { Text(t.fullName.substringBeforeLast(" ")) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    if (activeTeacher != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Schedule, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "${activeTeacher.subject} • Office Hours: ${activeTeacher.officeHours}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(threadMessages, key = { it.id }) { m ->
                            val isMine = if (role == UserRole.TEACHER || role == UserRole.ADMIN) !m.isFromParent else m.isFromParent
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = if (isMine) Alignment.CenterEnd else Alignment.CenterStart
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (isMine) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.fillMaxWidth(0.84f)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            m.senderName,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isMine) AcademicGold else MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            m.text,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isMine) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            m.timestamp,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isMine) Color.White.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 72.dp)) {
                        OutlinedTextField(
                            value = draftText,
                            onValueChange = { draftText = it },
                            placeholder = { Text("Write a message...") },
                            singleLine = true,
                            shape = RoundedCornerShape(999.dp),
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .clickable {
                                    if (draftText.isNotBlank()) {
                                        onSendMessage(activeTeacherId, draftText)
                                        draftText = ""
                                    }
                                }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send message", tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }

            2 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text("Term 2 PTM • Saturday, 16 Jan 2027", style = MaterialTheme.typography.titleMedium)
                        Text("Select an available 10-minute slot. Booked slots are locked to prevent double-booking.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    items(ptmSlots, key = { it.id }) { slot ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(slot.teacherName, style = MaterialTheme.typography.titleSmall)
                                    Text(slot.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(slot.timeSlot, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    if (slot.isBooked) {
                                        Text("Booked: ${slot.bookedBy}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                if (slot.isBooked) {
                                    StatusBadge("BOOKED")
                                } else {
                                    Button(
                                        onClick = { bookingSlot = slot },
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Text("Reserve")
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }
    }

    if (showPostDialog) {
        var title by remember { mutableStateOf("") }
        var category by remember { mutableStateOf("Academic") }
        var body by remember { mutableStateOf("") }
        var urgent by remember { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { showPostDialog = false },
            title = { Text("Publish Circular") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true)
                    OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category (Academic/Exam/Holiday/Sports)") }, singleLine = true)
                    OutlinedTextField(value = body, onValueChange = { body = it }, label = { Text("Details") }, minLines = 3)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = urgent, onCheckedChange = { urgent = it })
                        Text("Mark as Urgent Ticker Alert", style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (title.isNotBlank() && body.isNotBlank()) {
                        onPostCircular(title, category, body, urgent)
                        showPostDialog = false
                    }
                }) { Text("Publish") }
            },
            dismissButton = {
                TextButton(onClick = { showPostDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (bookingSlot != null) {
        val slot = bookingSlot!!
        var purpose by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { bookingSlot = null },
            title = { Text("Confirm PTM Slot") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("${slot.teacherName} • ${slot.timeSlot}", style = MaterialTheme.typography.titleSmall)
                    OutlinedTextField(value = purpose, onValueChange = { purpose = it }, label = { Text("Discussion topic (optional)") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    onBookPtm(slot, purpose)
                    bookingSlot = null
                }) { Text("Confirm Booking") }
            },
            dismissButton = {
                TextButton(onClick = { bookingSlot = null }) { Text("Cancel") }
            }
        )
    }
}
