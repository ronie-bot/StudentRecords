package com.example.studentrecords.util

// Validates student input: name, course, and year level (1-5)
fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.trim().isEmpty()) return "Name cannot be blank"
    if (course.trim().isEmpty()) return "Course cannot be blank"
    val year = yearText.toIntOrNull()
    if (year == null) return "Year level must be a number"
    if (year !in 1..5) return "Year level must be 1–5"
    return null
}
