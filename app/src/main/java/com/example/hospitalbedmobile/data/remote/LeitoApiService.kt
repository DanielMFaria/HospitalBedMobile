package com.example.hospitalbedmobile.data.remote

import retrofit2.http.GET

data class LeitoResponse(
    val id: Long,
    val codigo: String,
    val status: String,
    val pacienteAtual: String?
)

interface LeitoApiService {
    @GET("api/leitos")
    suspend fun getLeitos(): List<LeitoResponse>
}