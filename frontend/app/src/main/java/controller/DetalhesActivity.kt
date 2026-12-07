package controller

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.oscarapp.R
import com.squareup.picasso.Picasso

class DetalhesActivity : AppCompatActivity() {

    private lateinit var dImage: ImageView
    private lateinit var dNome: TextView
    private lateinit var dGenero: TextView
    private lateinit var btnVotarFilme: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)

        dImage = findViewById(R.id.dImage)
        dNome = findViewById(R.id.dNome)
        dGenero = findViewById(R.id.dGenero)
        btnVotarFilme = findViewById(R.id.btnVotarFilme)

        // Recebe os dados enviados pela MainActivity
        val foto = intent.getStringExtra("foto")
        val nome = intent.getStringExtra("nome")
        val genero = intent.getStringExtra("genero")

        // Exibe nome e gênero do Filme
        dNome.text = "Filme: ${nome}"
        dGenero.text = "Gênero: ${genero}"

        // Carrega a imagem
        if (!foto.isNullOrBlank()) {
            Picasso.get()
                .load(foto)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(dImage)
        } else {
            // Filme sem foto, usa imagem local (Vingadores)
            dImage.setImageResource(R.drawable.vingadores)
        }

    }

    fun votarFilme(view: View) {

        val intent = Intent(this@DetalhesActivity, AutenticacaoActivity::class.java)

        startActivity(intent)
    }
}