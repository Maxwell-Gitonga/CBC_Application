package com.example.cbc_point_deduction.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.cbc_point_deduction.CbcApplication
import com.example.cbc_point_deduction.viewmodel.CbcViewModelFactory
import com.example.cbc_point_deduction.viewmodel.StudentLoginViewModel

@Composable
fun StudentLoginScreen(
    navController: NavController,
    viewModel: StudentLoginViewModel = defaultStudentLoginViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var idText by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Student Login", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = idText,
                onValueChange = { idText = it },
                label = { Text("Student ID") },
                keyboardOptions = KeyboardOptions.Default, // safer for mixed IDs
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            if (uiState.isLoading) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = { viewModel.login(idText, password) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login")
                }
            }

            uiState.error?.let { err ->
                Spacer(Modifier.height(8.dp))
                Text(err, color = MaterialTheme.colorScheme.error)
            }
        }
    }

    // ✅ Navigate once when login succeeds
    LaunchedEffect(uiState.loggedInStudent) {
        uiState.loggedInStudent?.let { student ->
            val studentId = student.studentId // ensure correct property name
            navController.navigate("student_dashboard/$studentId") {
                popUpTo("student_login") { inclusive = true }
                launchSingleTop = true
            }
            viewModel.clearLoginState() // optional to avoid re-navigation
        }
    }
}

/**
 * Provides a default StudentLoginViewModel instance with injected repository.
 */
@Composable
private fun defaultStudentLoginViewModel(): StudentLoginViewModel {
    val context = LocalContext.current
    val application = (context.applicationContext as? CbcApplication)
        ?: throw IllegalStateException("CbcApplication not found")
    val factory = CbcViewModelFactory(application.repository)
    return viewModel(factory = factory)
}
