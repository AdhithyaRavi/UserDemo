package com.android.userdemo.domain.usecase

import com.android.userdemo.domain.model.PagedUsers
import com.android.userdemo.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val repository: UserRepository) {

    fun execute(page: Int): Flow<PagedUsers> = repository.getUsers(page)

}