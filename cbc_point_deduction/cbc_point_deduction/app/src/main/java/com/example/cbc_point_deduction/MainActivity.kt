package com.example.cbc_point_deduction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.example.cbc_point_deduction.theme.Cbc_point_deductionTheme
import com.example.cbc_point_deduction.ui.screen.StudentDashboardScreen
import com.example.cbc_point_deduction.ui.screen.StudentLoginScreen
import com.example.cbc_point_deduction.viewmodel.CbcViewModelFactory
import com.example.cbc_point_deduction.viewmodel.StudentDashboardViewModel
import com.example.cbc_point_deduction.viewmodel.StudentLoginViewModel

class MainActivity : ComponentActivity() {

    private val repository by lazy {
        (application as CbcApplication).repository
    }

    private val viewModelFactory by lazy {
        CbcViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Cbc_point_deductionTheme {
                Surface(modifier = Modifier) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "student_login") {
                        composable("student_login") {
                            // Create student login viewmodel with factory
                            val loginVm: StudentLoginViewModel = viewModel(factory = viewModelFactory)
                            StudentLoginScreen(navController = navController, viewModel = loginVm)
                        }

                        composable(
                            route = "student_dashboard/{studentId}",
                            arguments = listOf(navArgument("studentId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val studentId = backStackEntry.arguments?.getInt("studentId") ?: 0
                            // create dashboard vm and load student data
                            val dashboardVm: StudentDashboardViewModel = viewModel(factory = viewModelFactory)
                            // ensure the VM loads the student data once
                            dashboardVm.loadStudentData(studentId)

                            StudentDashboardScreen(viewModel = dashboardVm)
                        }

                        // add more composable routes (teacher dashboard etc.) as needed
                    }
                }
            }
        }
    }
}
