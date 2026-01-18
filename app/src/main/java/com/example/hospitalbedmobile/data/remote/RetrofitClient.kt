package com.example.hospitalbedmobile.data.remote

object RetrofitClient {
    private const val BASE_URL = "http://192.168.18.10:8080/" // COLOQUE SEU IP AQUI!

    val apiService: LeitoApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(LeitoApiService::class.java)
    }
}