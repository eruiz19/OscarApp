package controller

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.oscarapp.R
import data.api.BackendClient
import kotlinx.coroutines.launch
import model.LoginRequestDTO
import android.util.Log

class AutenticacaoActivity : AppCompatActivity() {

    private lateinit var etLogin: EditText
    private lateinit var etSenha: EditText
    private lateinit var btnLogin: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_autenticacao)

        etLogin = findViewById(R.id.etLogin)
        etSenha = findViewById(R.id.etSenha)
        btnLogin = findViewById(R.id.btnLogin)


        btnLogin.setOnClickListener {
            autenticar()
        }
    }

    private fun autenticar() {
        val login = etLogin.text.toString().trim()
        val senha = etSenha.text.toString()

        if (login.isEmpty() || senha.isEmpty()) {
            Toast.makeText(
                this,
                "Preencha todos os campos",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        btnLogin.isEnabled = false

        lifecycleScope.launch {
            try {
                val response = BackendClient.authApi.login(
                    LoginRequestDTO(login, senha)
                )

                if (response.isSuccessful) {
                    val resultado = response.body()

                    if (resultado != null) {
                        // Salva o token da sessão
                        getSharedPreferences(
                            "OscarApp",
                            MODE_PRIVATE
                        ).edit()
                            .putInt("token", resultado.token)
                            .putString("login", login)
                            .apply()

                        Toast.makeText(
                            this@AutenticacaoActivity,
                            resultado.mensagem,
                            Toast.LENGTH_SHORT
                        ).show()

                        val intent = Intent(
                                this@AutenticacaoActivity,
                                MenuActivity::class.java)
                        startActivity(intent)

                        finish()
                    } else {
                        Toast.makeText(
                            this@AutenticacaoActivity,
                            "Resposta vazia do servidor",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@AutenticacaoActivity,
                        "Login ou senha inválidos",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                Log.e("OscarApp", "Erro na autenticação", e)

                Toast.makeText(
                    this@AutenticacaoActivity,
                    "Erro ao conectar com o servidor",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                btnLogin.isEnabled = true
            }
        }
    }
}