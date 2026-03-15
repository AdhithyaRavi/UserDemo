package com.android.userdemo.domain.usecase

import com.android.userdemo.domain.model.CreateUserRequest
import com.android.userdemo.domain.model.User
import com.android.userdemo.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(private val repository: UserRepository) {

    fun execute(request: CreateUserRequest): Flow<User> = repository.createUser(request)

}