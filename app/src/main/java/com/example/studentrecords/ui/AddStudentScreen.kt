package com.example.studentrecords.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardType
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@Composable
fun AddStudentScreen(viewModel: StudentViewModel, onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Add Student", fontSize = 24.sp)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth(),
            isError = error != null && name.trim().isNotEmpty(),
            keyboardOptions = KeyboardOptions.Default
        )

        OutlinedTextField(
            value = course,
            onValueChange = { course = it },
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth(),
            isError = error != null && course.trim().isNotEmpty(),
            keyboardOptions = KeyboardOptions.Default
        )

        OutlinedTextField(
            value = yearText,
            onValueChange = { yearText = it.filter { it.isDigit() } },
            label = { Text("Year Level (1–5)") },
            modifier = Modifier.fillMaxWidth(),
            isError = error != null && yearText.isNotEmpty(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        error?.let {
            Text(text = it, color = androidx.compose.material3.MaterialTheme.colorScheme.error, fontSize = 14.sp)
        }

        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val validationError = validateStudent(name, course, yearText)
                    if (validationError != null) {
                        error = validationError
                    } else {
                        error = null
                        val student = Student(
                            name = name.trim(),
                            course = course.trim(),
                            yearLevel = yearText.toInt()
                        )
                        viewModel.addStudent(student)
                        onDone()
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save")
            }
            Button(
                onClick = { onDone() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancel")
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun AddStudentScreenPreview() {
    com.example.studentrecords.ui.theme.StudentRecordsTheme {
        AddStudentScreen(
            viewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
            onDone = {}
        )
    }
}
