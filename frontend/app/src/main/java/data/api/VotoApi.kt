package data.api

import model.VotoRequestDTO
import model.VotoResponseDTO
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface VotoApi {

    @POST("votos/confirmar")
    suspend fun confirmarVoto(
        @Body voto: VotoRequestDTO
    ): Response<ResponseBody>

    @GET("votos/consultar/{token}")
    suspend fun consultarVoto(
        @Path("token") token: Int
    ): Response<VotoResponseDTO>
}