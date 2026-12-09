package controller

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.oscarapp.R
import data.api.BackendClient
import data.api.VotoApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ConsultarVotoActivity : AppCompatActivity() {

    private lateinit var txtFilme: TextView
    private lateinit var txtDiretor: TextView
    private lateinit var txtDataHora: TextView
    private lateinit var btnVoltar: Button

    private lateinit var votoApi: VotoApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consultar_voto)

        txtFilme = findViewById(R.id.txtFilme)
        txtDiretor = findViewById(R.id.txtDiretor)
        txtDataHora = findViewById(R.id.txtDataHora)
        btnVoltar = findViewById(R.id.btnVoltar)

        votoApi = BackendClient.retrofit.create(VotoApi::class.java)

        btnVoltar.setOnClickListener {
            finish()
        }

        consultarVoto()
    }

    private fun consultarVoto() {
        val preferencias = getSharedPreferences("OscarApp", MODE_PRIVATE)
        val token = preferencias.getInt("token", -1)

        if (token == -1) {
            Toast.makeText(this, "Sessão inválida", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    votoApi.consultarVoto(token)
                }

                if (response.isSuccessful) {
                    val voto = response.body()

                    if (voto != null) {
                        txtFilme.text = "ID do filme: ${voto.filmeId}"
                        txtDiretor.text = "ID do diretor: ${voto.diretorId}"
                        txtDataHora.text = "Data e hora: ${voto.dataHoraVoto}"
                    }
                } else {
                    Toast.makeText(
                        this@ConsultarVotoActivity,
                        "Não foi possível consultar o voto: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@ConsultarVotoActivity,
                    "Erro ao conectar com o servidor: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}