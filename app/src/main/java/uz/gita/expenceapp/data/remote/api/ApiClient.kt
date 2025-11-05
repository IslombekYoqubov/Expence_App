package uz.gita.expenceapp.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    val retrofit: Retrofit = Retrofit.Builder()
        //https://adda2eac0ec1.ngrok-free.app/
        //http://173.212.232.116:8088
        .baseUrl("https://b0fab2092c06.ngrok-free.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}