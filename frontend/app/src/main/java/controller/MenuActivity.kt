package controller

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import data.api.AuthApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.example.oscarapp.R
import data.api.BackendClient

class MenuActivity : AppCompatActivity() {

    private lateinit var oscarImage: ImageView
    private lateinit var btnVotarFilme: Button
    private lateinit var btnVotarDiretor: Button
    private lateinit var btnConfirmarVoto: Button

    private lateinit var btnConsultarVoto: Button
    private lateinit var btnSair: Button
    private lateinit var authApi: AuthApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        authApi = BackendClient.retrofit.create(AuthApi::class.java)


        oscarImage = findViewById(R.id.oscarImage)
        btnVotarFilme = findViewById(R.id.btnVotarFilme)
        btnVotarDiretor = findViewById(R.id.btnVotarDiretor)
        btnConfirmarVoto = findViewById(R.id.btnConfirmarVoto)
        btnConsultarVoto = findViewById(R.id.btnConsultarVoto)
        btnSair = findViewById(R.id.btnSair)

        oscarImage.setImageResource(R.drawable.trofeu)

        val escolhido = getSharedPreferences("OscarApp", MODE_PRIVATE)

        val filmeId = escolhido.getString("filmeVotoPendente", null)
        val nomeFilme = escolhido.getString("nomeFilmeVotoPendente", null)

        Log.d("OscarApp", "Filme selecionado: $nomeFilme")
        Log.d("OscarApp", "ID selecionado: $filmeId")

        btnVotarFilme.setOnClickListener {
            val intent = Intent(this@MenuActivity, MainActivity::class.java)
            startActivity(intent)
        }

        btnVotarDiretor.setOnClickListener {
            val intent = Intent(this@MenuActivity, DiretorActivity::class.java)
            startActivity(intent)
        }

        btnConfirmarVoto.setOnClickListener {
            val intent = Intent(this@MenuActivity, ConfirmarVotoActivity::class.java)
            startActivity(intent)
        }

        btnConsultarVoto.setOnClickListener {
            val intent = Intent(this@MenuActivity, ConsultarVotoActivity::class.java)
            startActivity(intent)
        }

        btnSair.setOnClickListener {
            sair()
        }
    }

    private fun sair() {
        val preferencias = getSharedPreferences("OscarApp", MODE_PRIVATE)
        val token = preferencias.getInt("token", -1)

        if (token == -1) {
            Toast.makeText(this, "Sessão não encontrada", Toast.LENGTH_SHORT).show()
            return
        }

        btnSair.isEnabled = false

        lifecycleScope.launch {
            try {
                val sucesso = withContext(Dispatchers.IO) {
                    authApi.logout(token)
                }

                if (sucesso) {
                    preferencias.edit()
                        .clear()
                        .apply()

                    Toast.makeText(
                        this@MenuActivity,
                        "Logout realizado com sucesso!",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(
                        this@MenuActivity,
                        AutenticacaoActivity::class.java
                    )

                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(
                        this@MenuActivity,
                        "Não foi possível encerrar a sessão",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@MenuActivity,
                    "Erro ao conectar com o servidor: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                btnSair.isEnabled = true
            }
        }
    }
}