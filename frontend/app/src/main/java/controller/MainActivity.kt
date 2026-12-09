package controller

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.oscarapp.R
import data.api.BackendClient
import data.api.FilmeApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import model.FilmesAdapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var btnGetFilmes: Button
    private lateinit var progressBar: ProgressBar

    private lateinit var recyclerViewFilmes: RecyclerView
    private lateinit var filmeApi: FilmeApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnGetFilmes = findViewById(R.id.btnGetFilmes)
        progressBar = findViewById(R.id.progressBar)
        recyclerViewFilmes = findViewById(R.id.filmesRV)
        recyclerViewFilmes.layoutManager = LinearLayoutManager(this)
        recyclerViewFilmes.setHasFixedSize(true)
        recyclerViewFilmes.addItemDecoration(
            DividerItemDecoration(
                this,
                LinearLayoutManager.VERTICAL
            )
        )

        // Configura o Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("http://200.236.3.97/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        filmeApi = retrofit.create(FilmeApi::class.java)
    }

    fun getFilmes(view: View) {

        showProgressBar()

        // Inicia uma corrotina para fazer a requisição em segundo plano
        lifecycleScope.launch {
            try {
                // Faz a requisição em segundo plano
                val filmes = withContext(Dispatchers.IO) {
                    filmeApi.getFilme()
                }

                hideProgressBar()
                // Cria o adapter e asigna os filmes ao RecyclerView
                recyclerViewFilmes.adapter = FilmesAdapter(filmes, this@MainActivity, { Filme ->
                    // Cuando clica num item abre a tela de detalhes
                    val intent = Intent(this@MainActivity, DetalhesActivity::class.java)

                    intent.putExtra("id", Filme.id)
                    intent.putExtra("nome", Filme.nome)
                    intent.putExtra("genero", Filme.genero)
                    intent.putExtra("foto", Filme.foto)

                    startActivity(intent)
                })
            } catch (e: Exception) {
                Log.e("MainActivity", "Erro ao buscar os filmes", e)
            } finally {
                hideProgressBar()
            }
        }
    }

    // Função para mostrar o ProgressBar
    private fun showProgressBar() {
        progressBar.visibility = View.VISIBLE
        recyclerViewFilmes.visibility = View.GONE
    }

    // Função para esconder o ProgressBar
    private fun hideProgressBar() {
        progressBar.visibility = View.GONE
        recyclerViewFilmes.visibility = View.VISIBLE
    }
}