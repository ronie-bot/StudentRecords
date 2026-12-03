package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentScreen(viewModel: StudentViewModel, studentId: Int, onDone: () -> Unit) {
    var student by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Load the saved student once and prefill the fields
    LaunchedEffect(studentId) {
        val loaded = viewModel.getStudent(studentId)
        if (loaded == null) {
            onDone()
        } else {
            student = loaded
            name = loaded.name
            course = loaded.course
            yearText = loaded.yearLevel.toString()
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Edit Student") }) }
    ) { padding ->
        val current = student
        if (current == null) {
            Box(Modifier.padding(padding).padding(16.dp)) { Text("Loading...") }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = course,
                    onValueChange = { course = it },
                    label = { Text("Course") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = yearText,
                    onValueChange = { yearText = it },
                    label = { Text("Year level (1-5)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }

                // Validate the fields before saving
                Button(
                    onClick = {
                        val message = validateStudent(name, course, yearText)
                        val year = yearText.trim().toIntOrNull()
                        if (message != null) {
                            error = message
                        } else if (year == null) {
                            error = "Year level must be a number"
                        } else {
                            viewModel.updateStudent(
                                current.copy(
                                    name = name.trim(),
                                    course = course.trim(),
                                    yearLevel = year
                                )
                            )
                            onDone()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Save") }

                // Opens the delete confirmation dialog
                Button(
                    onClick = { showDeleteDialog = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Delete") }

                // Return to the list without saving
                OutlinedButton(
                    onClick = onDone,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Cancel") }
            }

            if (showDeleteDialog) {
                DeleteConfirmDialog(
                    studentName = current.name,
                    onConfirm = {
                        viewModel.deleteStudent(current)
                        showDeleteDialog = false
                        onDone()
                    },
                    onDismiss = { showDeleteDialog = false }
                )
            }
        }
    }
}