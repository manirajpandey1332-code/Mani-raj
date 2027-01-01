package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FeeInvoiceEntity
import com.example.data.StudentEntity
import com.example.data.formatInr
import com.example.ui.components.RnsCrestImage
import com.example.ui.components.StatusBadge
import com.example.ui.components.shareTextDocument
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.StatusPresentGreen

@Composable
fun FeesScreen(
    activeStudent: StudentEntity?,
    invoices: List<FeeInvoiceEntity>,
    onPayInvoice: (FeeInvoiceEntity, String, (String, String) -> Unit) -> Unit
) {
    val stuId = activeStudent?.id ?: "S01"
    val stuInvoices = remember(invoices, stuId) {
        invoices.filter { it.studentId == stuId }.ifEmpty { invoices.filter { it.studentId == "S01" } }
    }
    val totalPayable = stuInvoices.filter { it.status != "PAID" }.sumOf { it.totalAmount }
    val totalPaid = stuInvoices.filter { it.status == "PAID" }.sumOf { it.totalAmount }

    var payingInvoice by remember { mutableStateOf<FeeInvoiceEntity?>(null) }
    var receiptInvoice by remember { mutableStateOf<FeeInvoiceEntity?>(null) }
    var selectedMethod by remember { mutableStateOf("UPI (GPay / PhonePe)") }
    var paymentSuccessInfo by remember { mutableStateOf<Triple<String, String, String>?>(null) }
    val context = LocalContext.current

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Summary Card
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        "Fee Summary • ${activeStudent?.fullName ?: "Aarav Sharma"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = AcademicGold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        formatInr(totalPayable),
                        style = MaterialTheme.typography.displayMedium,
                        color = Color.White
                    )
                    Text(
                        "Total Payable Balance  •  Paid this session: ${formatInr(totalPaid)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }

        items(stuInvoices, key = { it.id }) { inv ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(inv.termName, style = MaterialTheme.typography.titleMedium)
                            Text("Due: ${inv.dueDate}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        StatusBadge(inv.status)
                    }
                    HorizontalDivider()
                    FeeRow("Tuition Fee", inv.tuitionFee)
                    FeeRow("Smart Class & Lab Fee", inv.labSmartFee)
                    FeeRow("Transport Fee", inv.transportFee)
                    if (inv.annualCharges > 0) FeeRow("Annual Charges", inv.annualCharges)
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Total Amount", style = MaterialTheme.typography.titleSmall)
                        Text(formatInr(inv.totalAmount), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    if (inv.status == "PAID") {
                        OutlinedButton(
                            onClick = { receiptInvoice = inv },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Icon(Icons.Filled.ReceiptLong, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("View Receipt (${inv.receiptNo})")
                        }
                    } else {
                        Button(
                            onClick = { payingInvoice = inv },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("pay_fee_${inv.id}")
                        ) {
                            Text("Pay ${formatInr(inv.totalAmount)} Now")
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(72.dp)) }
    }

    // Payment Method Modal
    if (payingInvoice != null) {
        val inv = payingInvoice!!
        AlertDialog(
            onDismissRequest = { payingInvoice = null },
            title = { Text("Complete Fee Payment") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("${inv.termName} • ${formatInr(inv.totalAmount)}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                    Text("Choose Payment Mode (Demo Checkout):", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    listOf(
                        Triple("UPI (GPay / PhonePe)", Icons.Filled.QrCode, "Instant zero-fee settlement"),
                        Triple("Debit / Credit Card", Icons.Filled.CreditCard, "Visa, Mastercard, RuPay"),
                        Triple("Net Banking", Icons.Filled.AccountBalance, "HDFC, ICICI, SBI, Axis")
                    ).forEach { (label, icon, sub) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(
                                1.dp,
                                if (selectedMethod == label) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedMethod = label }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            ) {
                                RadioButton(selected = selectedMethod == label, onClick = { selectedMethod = label })
                                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(label, style = MaterialTheme.typography.labelMedium)
                                    Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    val target = inv
                    payingInvoice = null
                    onPayInvoice(target, selectedMethod) { receiptNo, txId ->
                        paymentSuccessInfo = Triple(receiptNo, txId, formatInr(target.totalAmount))
                    }
                }) { Text("Confirm & Pay") }
            },
            dismissButton = {
                TextButton(onClick = { payingInvoice = null }) { Text("Cancel") }
            }
        )
    }

    // Instant Confirmation Modal
    if (paymentSuccessInfo != null) {
        val (rec, tx, amt) = paymentSuccessInfo!!
        AlertDialog(
            onDismissRequest = { paymentSuccessInfo = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusPresentGreen, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Payment Confirmed!")
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Amount Paid: $amt", style = MaterialTheme.typography.titleMedium)
                    Text("Receipt No.: $rec", style = MaterialTheme.typography.bodySmall)
                    Text("Transaction ID: $tx", style = MaterialTheme.typography.bodySmall)
                    Text("Mode: $selectedMethod", style = MaterialTheme.typography.bodySmall)
                    Text("Verified & stamped by RNS DPS Accounts Office.", style = MaterialTheme.typography.labelSmall, color = StatusPresentGreen)
                }
            },
            confirmButton = {
                Button(onClick = { paymentSuccessInfo = null }) { Text("Done") }
            }
        )
    }

    // Receipt Preview Modal
    if (receiptInvoice != null) {
        val inv = receiptInvoice!!
        AlertDialog(
            onDismissRequest = { receiptInvoice = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RnsCrestImage(size = 38.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("RNS Delhi Public School", style = MaterialTheme.typography.titleMedium)
                        Text("Official Fee Receipt", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Receipt No.: ${inv.receiptNo}", style = MaterialTheme.typography.labelMedium)
                    Text("Student: ${activeStudent?.fullName ?: "Aarav Sharma"} (${activeStudent?.admissionNo ?: "RNS/2020/0942"})", style = MaterialTheme.typography.bodySmall)
                    Text("Term: ${inv.termName}", style = MaterialTheme.typography.bodySmall)
                    Text("Paid On: ${inv.paidOn} • Mode: ${inv.paymentMethod}", style = MaterialTheme.typography.bodySmall)
                    Text("Txn ID: ${inv.transactionId}", style = MaterialTheme.typography.bodySmall)
                    HorizontalDivider()
                    FeeRow("Tuition Fee", inv.tuitionFee)
                    FeeRow("Smart Class & Lab", inv.labSmartFee)
                    FeeRow("Transport Fee", inv.transportFee)
                    if (inv.annualCharges > 0) FeeRow("Annual Charges", inv.annualCharges)
                    HorizontalDivider()
                    Text("TOTAL PAID: ${formatInr(inv.totalAmount)}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = StatusPresentGreen)
                    Text("STAMP: VERIFIED — ACCOUNTS OFFICE, RNS DPS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            },
            confirmButton = {
                Button(onClick = {
                    val receiptText = """
                        RNS DELHI PUBLIC SCHOOL — OFFICIAL FEE RECEIPT
                        Receipt No.: ${inv.receiptNo}
                        Student: ${activeStudent?.fullName ?: "Aarav Sharma"} (${activeStudent?.admissionNo ?: "RNS/2020/0942"})
                        Term: ${inv.termName}
                        Amount Paid: ${formatInr(inv.totalAmount)}
                        Paid On: ${inv.paidOn} via ${inv.paymentMethod}
                        Transaction ID: ${inv.transactionId}
                        Status: PAID & VERIFIED
                    """.trimIndent()
                    shareTextDocument(context, "RNS DPS Fee Receipt ${inv.receiptNo}", receiptText)
                }) {
                    Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share / Print")
                }
            },
            dismissButton = {
                TextButton(onClick = { receiptInvoice = null }) { Text("Close") }
            }
        )
    }
}

@Composable
private fun FeeRow(label: String, amount: Int) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(formatInr(amount), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}
