package org.example.schoolmanagement.model

data class StaffData(
    val name: String,
    val subject: String,
    val classes: List<String>,
    val mobile: String,
    val email: String
)