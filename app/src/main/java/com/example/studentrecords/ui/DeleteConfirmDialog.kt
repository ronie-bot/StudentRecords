package com.example.studentrecords.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.studentrecords.ui.theme.StudentRecordsTheme

/**
 * Confirmation dialog shown before deleting a student record.
 * onConfirm deletes the record, onDismiss cancels and closes the dialog.
 */
@Composable
fun DeleteConfirmDialog(
    studentName: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete student?") },
        text = { Text("Are you sure you want to delete $studentName? This cannot be undone.") },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Delete", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DeleteConfirmDialogPreview() {
    StudentRecordsTheme {
        DeleteConfirmDialog(
            studentName = "Juan Dela Cruz",
            onConfirm = {},
            onDismiss = {}
        )
    }
}