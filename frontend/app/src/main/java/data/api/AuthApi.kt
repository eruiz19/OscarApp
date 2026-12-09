package data.api

import model.LoginRequestDTO
import model.LoginResponseDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDTO): Response<LoginResponseDTO>

    @GET("auth/validar/{token}")
    suspend fun validarToken( @Path("token") token: Int): Boolean

    @POST("auth/logout/{token}")
    suspend fun logout( @Path("token") token: Int): Boolean
}