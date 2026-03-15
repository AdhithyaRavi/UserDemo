package com.android.userdemo.data.mapper

import com.android.userdemo.data.model.CreateUserRequestDto
import com.android.userdemo.data.model.CreateUserResponseDto
import com.android.userdemo.data.model.UserDto
import com.android.userdemo.data.model.UserResponse
import com.android.userdemo.domain.model.CreateUserRequest
import com.android.userdemo.domain.model.PagedUsers
import com.android.userdemo.domain.model.User

fun UserDto.toDomain(): User = User(
    id          = id,
    firstName   = firstName,
    lastName    = lastName,
    email       = email,
    phone       = phone,
    image       = image,
    companyName = company?.name,
)

fun UserResponse.toDomain(currentPage: Int, pageSize: Int): PagedUsers = PagedUsers(
    users       = users.map { it.toDomain() },
    currentPage = currentPage,
    totalPages  = Math.ceil(total / pageSize.toDouble()).toInt(),
)

fun CreateUserResponseDto.toDomain(): User = User(
    id        = id,
    firstName = firstName,
    lastName  = lastName,
    email     = email,
)

fun CreateUserRequest.toDto(): CreateUserRequestDto = CreateUserRequestDto(
    firstName = firstName,
    lastName  = lastName,
    email     = email,
)