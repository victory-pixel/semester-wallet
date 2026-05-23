package com.example.semesterwallet.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.semesterwallet.feature.expense.presentation.ExpenseViewModel
import com.example.semesterwallet.feature.income.presentation.IncomeViewModel
import com.example.semesterwallet.feature.semester.presentation.SemesterViewModel
import java.util.Calendar

@Composable
fun HomeScreen(
    onSetupSemester: () -> Unit = {},
    onAddIncome: () -> Unit = {},
    onAddExpense: () -> Unit = {},
    semesterViewModel: SemesterViewModel = viewModel(),
    incomeViewModel: IncomeViewModel = viewModel(),
    expenseViewModel: ExpenseViewModel = viewModel()
) {
    val semester by semesterViewModel.semester.collectAsState()
    val totalIncome by incomeViewModel.totalIncome.collectAsState()
    val totalExpenses by expenseViewModel.totalExpenses.collectAsState()
    val expenseList by expenseViewModel.expenseList.collectAsState()

    val balance = totalIncome - totalExpenses

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = greeting(),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Semester Wallet",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Balance card (the hero)
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "You have",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "UGX ${formatAmount(balance)}",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "left to spend",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }

        // Income vs Expense mini-row
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MiniStatCard(
                modifier = Modifier.weight(1f),
                label = "Money in 💸",
                value = "UGX ${formatAmount(totalIncome)}"
            )
            MiniStatCard(
                modifier = Modifier.weight(1f),
                label = "Money out 🛍️",
                value = "UGX ${formatAmount(totalExpenses)}"
            )
        }

        // Semester timeline card
        val sem = semester
        if (sem != null) {
            val currentWeek = semesterViewModel.currentWeek(sem)
            val totalWeeks = semesterViewModel.totalWeeks(sem)
            val weeksLeft = semesterViewModel.weeksRemaining(sem)
            val safePerWeek = if (weeksLeft > 0) balance / weeksLeft else balance

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "📅 Week $currentWeek of $totalWeeks",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "$weeksLeft weeks remaining",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "To stay steady, spend about",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "UGX ${formatAmount(safePerWeek)} / week",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            val thisWeek = expenseViewModel.spentThisWeek(expenseList)
            val lastWeek = expenseViewModel.spentLastWeek(expenseList)
            val status = when {
                thisWeek <= safePerWeek -> "on_track"
                thisWeek <= safePerWeek * 1.2 -> "close"
                else -> "over"
            }

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = when (status) {
                        "on_track" -> MaterialTheme.colorScheme.secondary
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = when (status) {
                            "on_track" -> "You're doing great 🌸"
                            "close" -> "Getting close 👀"
                            else -> "Easy does it 🫶"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = when (status) {
                            "on_track" -> MaterialTheme.colorScheme.onSecondary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    Text(
                        text = "This week you've spent UGX ${formatAmount(thisWeek)} of your UGX ${formatAmount(safePerWeek)} weekly budget.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = when (status) {
                            "on_track" -> MaterialTheme.colorScheme.onSecondary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    if (lastWeek > 0) {
                        Text(
                            text = if (thisWeek > lastWeek)
                                "That's more than last week (UGX ${formatAmount(lastWeek)})."
                            else
                                "Nicely down from last week (UGX ${formatAmount(lastWeek)}).",
                            style = MaterialTheme.typography.bodySmall,
                            color = when (status) {
                                "on_track" -> MaterialTheme.colorScheme.onSecondary
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        } else {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Set up your semester to unlock your timeline 🌱",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Actions
        Button(
            onClick = onSetupSemester,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (semester == null) "Start your semester" else "Edit semester")
        }
        OutlinedButton(
            onClick = onAddIncome,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add income 💸")
        }
        OutlinedButton(
            onClick = onAddExpense,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Log expense 🛍️")
        }
    }
}

@Composable
private fun MiniStatCard(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun formatAmount(amount: Double): String {
    return "%,.0f".format(amount)
}

private fun greeting(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 5..11 -> "Good morning 🌅"
        in 12..16 -> "Good afternoon ☀️"
        in 17..20 -> "Good evening 🌆"
        else -> "Hey night owl 🌙"
    }
}