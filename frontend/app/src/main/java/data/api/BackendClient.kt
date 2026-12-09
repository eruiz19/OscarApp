
package data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object BackendClient {

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.15.6:8080/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }
}
