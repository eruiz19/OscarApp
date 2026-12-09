package controller

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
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
                        rbDiretor.tag = diretor.id // Permite recuperar o id do Diretor quando é selecionado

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

    fun votarDiretor(view: View) {

        val idSelecionado = rgVoto.checkedRadioButtonId

        if (idSelecionado == -1) {
            Toast.makeText(
                this@DiretorActivity,
                "Selecione um diretor primeiro",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val diretorSelecionado =
            findViewById<RadioButton>(idSelecionado)

        val diretorId = diretorSelecionado.tag as? String
        val nomeDiretor = diretorSelecionado.text.toString()

        if (diretorId.isNullOrBlank()) {
            return
        }

        val escolhido = getSharedPreferences("OscarApp", MODE_PRIVATE)

        escolhido.edit()
            .putString("diretorVotoPendente", diretorId)
            .putString("nomeDiretorVotoPendente", nomeDiretor)
            .apply()

        Log.d("OscarApp", "Diretor selecionado: $nomeDiretor")
        Log.d("OscarApp", "ID do diretor: $diretorId")

        val intent = Intent(this@DiretorActivity, MenuActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_SINGLE_TOP

        startActivity(intent)
        finish()
    }
}