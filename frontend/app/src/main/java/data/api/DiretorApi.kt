package data.api

import model.Diretor
import retrofit2.http.GET

interface DiretorApi {
    @GET("diretor.json")
    suspend fun getDiretor(): List<Diretor>
}