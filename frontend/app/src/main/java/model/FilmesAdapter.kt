package model

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.oscarapp.R
import com.squareup.picasso.Picasso

class FilmesAdapter(
    private val filmes: List<Filme>,
    private val context: Context,
    // Função lambda que recebe o filme selecionado
    private val click: (Filme) -> Unit) : RecyclerView.Adapter<FilmesAdapter.FilmesViewHolder>() {
    inner class FilmesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val filmeNome = itemView.findViewById<TextView>(R.id.filmeNome)
        val filmeGenero = itemView.findViewById<TextView>(R.id.filmeGenero)
        val filmeImage = itemView.findViewById<ImageView>(R.id.filmeImage)

        fun bind(filme: Filme) {
            filmeNome.text = filme.nome
            filmeGenero.text = filme.genero

            if (filme.foto.isNotBlank()) {
                Picasso.get()
                    .load(filme.foto)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(filmeImage)
            } else {
                // Filme sem foto, usa imagem local (Vingadores)
                filmeImage.setImageResource(R.drawable.vingadores)
            }

            // Detecta o clique no item
            itemView.setOnClickListener { click(filme) }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmesViewHolder {
        val view = LayoutInflater.from(context).inflate(
            R.layout.recycler_view_item, parent, false)
        return FilmesViewHolder(view)
    }

    override fun onBindViewHolder(holder: FilmesViewHolder, position: Int) {
        holder.bind(filmes[position])
    }

    override fun getItemCount(): Int {
        return filmes.size
    }
}