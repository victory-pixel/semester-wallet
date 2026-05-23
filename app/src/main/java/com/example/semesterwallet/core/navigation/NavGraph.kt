package com.example.semesterwallet.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.semesterwallet.feature.expense.presentation.AddExpenseScreen
import com.example.semesterwallet.feature.home.presentation.HomeScreen
import com.example.semesterwallet.feature.income.presentation.AddIncomeScreen
import com.example.semesterwallet.feature.semester.presentation.SemesterSetupScreen

object Routes {
    const val HOME = "home"
    const val SEMESTER_SETUP = "semester_setup"
    const val ADD_INCOME = "add_income"
    const val ADD_EXPENSE = "add_expense"
}

@Composable
fun SemesterWalletNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onSetupSemester = { navController.navigate(Routes.SEMESTER_SETUP) },
                onAddIncome = { navController.navigate(Routes.ADD_INCOME) },
                onAddExpense = { navController.navigate(Routes.ADD_EXPENSE) }
            )
        }
        composable(Routes.SEMESTER_SETUP) {
            SemesterSetupScreen(
                onSaved = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.ADD_INCOME) {
            AddIncomeScreen()
        }
        composable(Routes.ADD_EXPENSE) {
            AddExpenseScreen()
        }
    }
}