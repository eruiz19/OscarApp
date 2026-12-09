
package controller

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.oscarapp.R
import data.api.BackendClient
import data.api.VotoApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import model.VotoRequestDTO

class ConfirmarVotoActivity : AppCompatActivity() {

    private lateinit var txtFilmeSelecionado: TextView
    private lateinit var txtDiretorSelecionado: TextView
    private lateinit var btnConfirmar: Button
    private lateinit var btnVoltar: Button

    private lateinit var votoApi: VotoApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmar_voto)

        txtFilmeSelecionado = findViewById(R.id.txtFilmeSelecionado)
        txtDiretorSelecionado = findViewById(R.id.txtDiretorSelecionado)
        btnConfirmar = findViewById(R.id.btnConfirmar)
        btnVoltar = findViewById(R.id.btnVoltar)

        votoApi = BackendClient.retrofit.create(VotoApi::class.java)

        val preferencias = getSharedPreferences("OscarApp", MODE_PRIVATE)

        val nomeFilme = preferencias.getString(
            "nomeFilmeVotoPendente", null
        )

        val nomeDiretor = preferencias.getString(
            "nomeDiretorVotoPendente", null
        )

        txtFilmeSelecionado.text =
            "Filme: ${nomeFilme ?: "Não selecionado"}"

        txtDiretorSelecionado.text =
            "Diretor: ${nomeDiretor ?: "Não selecionado"}"

        btnConfirmar.setOnClickListener {
            confirmarVoto()
        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun confirmarVoto() {

        val preferencias = getSharedPreferences("OscarApp", MODE_PRIVATE)

        val filmeId = preferencias.getString("filmeVotoPendente", null)
        val diretorId = preferencias.getString("diretorVotoPendente", null)
        val token = preferencias.getInt("token", -1)

        if (filmeId.isNullOrBlank() ||
            diretorId.isNullOrBlank() ||
            token !in 0..100
        ) {
            Toast.makeText(
                this,
                "Dados do voto ou sessão inválidos",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val voto = VotoRequestDTO(
            filmeId = filmeId,
            diretorId = diretorId,
            token = token
        )

        btnConfirmar.isEnabled = false

        lifecycleScope.launch {

            try {
                val resultado = withContext(Dispatchers.IO) {
                    val response = votoApi.confirmarVoto(voto)

                    val mensagem = if (response.isSuccessful) {
                        response.body()?.string() ?: "Voto registrado com sucesso!"
                    } else {
                        response.errorBody()?.string()
                            ?: "Erro ao registrar voto: ${response.code()}"
                    }

                    Pair(response.isSuccessful, mensagem)
                }

                if (resultado.first) {

                    // Limpar os dados do voto pendente
                    preferencias.edit()
                        .remove("filmeVotoPendente")
                        .remove("nomeFilmeVotoPendente")
                        .remove("diretorVotoPendente")
                        .remove("nomeDiretorVotoPendente")
                        .apply()

                    Toast.makeText(
                        this@ConfirmarVotoActivity,
                        "Voto registrado com sucesso!",
                        Toast.LENGTH_LONG
                    ).show()

                    // Voltar ao menu principal
                    val intent = Intent(this@ConfirmarVotoActivity, MenuActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(
                        this@ConfirmarVotoActivity,
                        resultado.second,
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@ConfirmarVotoActivity,
                    "Erro ao conectar com o servidor: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                btnConfirmar.isEnabled = true
            }
        }
    }
}