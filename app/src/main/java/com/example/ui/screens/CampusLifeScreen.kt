package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.data.HousePointEntity
import com.example.data.SeedData
import com.example.data.UserRole
import com.example.ui.components.LocalPhotoImage
import com.example.ui.components.StatusBadge
import com.example.ui.components.houseColor
import com.example.ui.theme.AcademicGold

@Composable
fun CampusLifeScreen(
    role: UserRole,
    housePoints: List<HousePointEntity>,
    onAwardPoints: (String, String, Int) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var galleryFilter by remember { mutableStateOf("All") }
    var showAwardDialog by remember { mutableStateOf(false) }

    val sortedHouses = remember(housePoints) { housePoints.sortedByDescending { it.total } }
    val maxPts = sortedHouses.maxOfOrNull { it.total }?.coerceAtLeast(1) ?: 1500

    Column {
        PrimaryTabRow(selectedTabIndex = selectedTab) {
            listOf("Houses", "Events", "Gallery", "Toppers").forEachIndexed { idx, label ->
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
                                onClick = { showAwardDialog = true },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Award House Championship Points")
                            }
                        }
                    }

                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = AcademicGold, modifier = Modifier.size(40.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("Inter-House Championship 2026–27", style = MaterialTheme.typography.titleMedium, color = Color.White)
                                    val leader = sortedHouses.firstOrNull()
                                    Text(
                                        "Current Leader: ${leader?.houseName ?: "Ganga"} House (${leader?.total ?: 0} pts)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = AcademicGold
                                    )
                                }
                            }
                        }
                    }

                    items(sortedHouses.indices.toList()) { rankIdx ->
                        val h = sortedHouses[rankIdx]
                        val hColor = houseColor(h.houseName)
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, hColor.copy(alpha = 0.45f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(color = hColor, shape = RoundedCornerShape(10.dp)) {
                                            Text(
                                                "#${rankIdx + 1}",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text("${h.houseName} House", style = MaterialTheme.typography.titleMedium)
                                            Text("Captain: ${h.captainName}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Text("${h.total} pts", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = hColor)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                LinearProgressIndicator(
                                    progress = { h.total.toFloat() / maxPts },
                                    color = hColor,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Acad: ${h.academics}", style = MaterialTheme.typography.labelSmall)
                                    Text("Sports: ${h.sports}", style = MaterialTheme.typography.labelSmall)
                                    Text("Disc: ${h.discipline}", style = MaterialTheme.typography.labelSmall)
                                    Text("Cult: ${h.cultural}", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            1 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(SeedData.schoolEvents, key = { it.id }) { ev ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(10.dp)) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(ev.date.substringBefore(" "), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                        Text(ev.date.substringAfter(" "), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text(ev.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                        StatusBadge(ev.category)
                                    }
                                    Text(ev.venue, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text(ev.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            2 -> {
                val cats = listOf("All", "Campus", "Labs", "Library", "Sports")
                val photos = SeedData.galleryItems.filter { galleryFilter == "All" || it.category == galleryFilter }
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(cats) { cat ->
                                FilterChip(selected = galleryFilter == cat, onClick = { galleryFilter = cat }, label = { Text(cat) })
                            }
                        }
                    }
                    items(photos, key = { it.id }) { item ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column {
                                LocalPhotoImage(
                                    resId = item.imageRes,
                                    contentDescription = item.title,
                                    modifier = Modifier.fillMaxWidth().aspectRatio(16f / 10f)
                                )
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                                        StatusBadge(item.category)
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(item.caption, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }

            3 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text("Hall of Fame & Olympiad Achievers", style = MaterialTheme.typography.titleMedium)
                    }
                    items(SeedData.achievements, key = { it.id }) { ach ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, AcademicGold.copy(alpha = 0.5f))
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(AcademicGold.copy(alpha = 0.2f))
                                ) {
                                    Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = Color(0xFF9C7E1A))
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(ach.title, style = MaterialTheme.typography.titleSmall)
                                    Text("${ach.studentName} • ${ach.className}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    Text(ach.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }
    }

    if (showAwardDialog) {
        var house by remember { mutableStateOf("Ganga") }
        var category by remember { mutableStateOf("Academics") }
        var ptsText by remember { mutableStateOf("25") }
        AlertDialog(
            onDismissRequest = { showAwardDialog = false },
            title = { Text("Award House Points") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Ganga", "Yamuna", "Sutlej", "Chenab")) { h ->
                            FilterChip(selected = house == h, onClick = { house = h }, label = { Text(h) })
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Academics", "Sports", "Discipline", "Cultural")) { c ->
                            FilterChip(selected = category == c, onClick = { category = c }, label = { Text(c) })
                        }
                    }
                    OutlinedTextField(value = ptsText, onValueChange = { ptsText = it }, label = { Text("Points to award") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    val pts = ptsText.toIntOrNull()?.coerceIn(1, 500) ?: 10
                    onAwardPoints(house, category, pts)
                    showAwardDialog = false
                }) { Text("Award") }
            },
            dismissButton = {
                TextButton(onClick = { showAwardDialog = false }) { Text("Cancel") }
            }
        )
    }
}
