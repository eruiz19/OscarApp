package controller

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.oscarapp.R
import data.api.DiretorApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import model.FilmesAdapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DiretorActivity : AppCompatActivity() {

    private lateinit var btnGetDiretores: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var rgVoto: RadioGroup
    private lateinit var btnVotarDiretor: Button
    private lateinit var diretorApi: DiretorApi


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_diretor)

        btnGetDiretores = findViewById(R.id.btnGetDiretores)
        progressBar = findViewById(R.id.progressBar)
        rgVoto = findViewById(R.id.rgVoto)
        btnVotarDiretor = findViewById(R.id.btnVotarDiretor)

        // Configura o Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("http://200.236.3.97/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        diretorApi = retrofit.create(DiretorApi::class.java)
    }

    fun getDiretores(view: View) {

        showProgressBar()

        // Inicia uma corrotina para fazer a requisição em segundo plano
        lifecycleScope.launch {
            try {
                // Faz a requisição em segundo plano
                val diretores = withContext(Dispatchers.IO) {
                    diretorApi.getDiretor()
                }

                hideProgressBar()

                rgVoto.removeAllViews()

                // Exibe o nome do Diretor no RadioButton
                if (diretores.isNotEmpty()) {
                    for (diretor in diretores) {
                        val rbDiretor = RadioButton(this@DiretorActivity)
                        rbDiretor.text = diretor.nome

                        rgVoto.addView(rbDiretor)
                    }
                }
            } catch (e: Exception) {
                Log.e("DiretorActivity", "Erro ao buscar os diretores", e)
            } finally {
                hideProgressBar()
            }
        }
    }

    // Função para mostrar o ProgressBar
    private fun showProgressBar() {
        progressBar.visibility = View.VISIBLE
        rgVoto.visibility = View.GONE
        btnVotarDiretor.visibility = View.GONE
    }

    // Função para esconder o ProgressBar
    private fun hideProgressBar() {
        progressBar.visibility = View.GONE
        rgVoto.visibility = View.VISIBLE
        btnVotarDiretor.visibility = View.VISIBLE
    }
}