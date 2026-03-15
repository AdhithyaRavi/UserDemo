package com.android.userdemo.data.remote

import com.android.userdemo.data.model.CreateUserRequestDto
import com.android.userdemo.data.model.CreateUserResponseDto
import com.android.userdemo.data.model.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface UserApiService {

    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int,
        @Query("skip")  skip: Int,
    ): Response<UserResponse>

    @POST("users/add")
    suspend fun createUser(
        @Body request: CreateUserRequestDto
    ): Response<CreateUserResponseDto>
}