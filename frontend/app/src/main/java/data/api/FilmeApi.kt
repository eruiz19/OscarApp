package data.api

import model.Filme
import retrofit2.http.GET

interface FilmeApi {
    @GET("filme.json")
    suspend fun getFilme(): List<Filme>
}