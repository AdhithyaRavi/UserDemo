package com.android.userdemo.domain.model

data class CreateUserRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
)