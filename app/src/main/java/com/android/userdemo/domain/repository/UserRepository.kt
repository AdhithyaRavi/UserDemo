package com.android.userdemo.domain.repository

import com.android.userdemo.domain.model.CreateUserRequest
import com.android.userdemo.domain.model.PagedUsers
import com.android.userdemo.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(page: Int): Flow<PagedUsers>
    fun createUser(request: CreateUserRequest): Flow<User>
}