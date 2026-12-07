package controller

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.oscarapp.R
import data.db.DBHelper

class AutenticacaoActivity : AppCompatActivity() {

    private lateinit var etLogin: EditText
    private lateinit var etSenha: EditText
    private lateinit var btnLogin: Button

    private lateinit var tvUsuarios: TextView
    private lateinit var dbHelper: DBHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_autenticacao)

        etLogin = findViewById(R.id.etLogin)
        etSenha = findViewById(R.id.etSenha)
        tvUsuarios = findViewById(R.id.tvUsuarios)
        btnLogin = findViewById(R.id.btnLogin)

        dbHelper = DBHelper(this)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString()
            val password = etSenha.text.toString()
            dbHelper.addUsuario(login, password)
            getAllUsuarios(tvUsuarios)
        }

        getAllUsuarios(tvUsuarios)
    }

    private fun getAllUsuarios(tvUsuarios: TextView) {
        val usuarios = dbHelper.getAllUsuarios()
        tvUsuarios.text = usuarios.joinToString("\n")
    }
}