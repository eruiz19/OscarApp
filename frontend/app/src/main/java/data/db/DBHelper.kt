package data.db

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import model.Diretor
import model.Filme

class DBHelper(context: Context):
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION){

    companion object {
        const val DATABASE_NAME = "OscarAppDB.db"
        const val DATABASE_VERSION = 2
        const val TABLE_USUARIOS = "usuarios"
        const val TABLE_SESSOES = "sessoes"
        const val TABLE_FILMES = "filmes"
        const val TABLE_DIRETORES = "diretores"
    }

    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.setForeignKeyConstraintsEnabled(true)
    }

    override fun onCreate(db: SQLiteDatabase) {

        val createUsuariosTable = """
            CREATE TABLE $TABLE_USUARIOS(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                login TEXT NOT NULL,
                senha TEXT NOT NULL,
                data_ultimo_login TEXT
            )
        """.trimIndent()
        db.execSQL(createUsuariosTable)

        criarnovasTabelas(db)

    }

    private fun criarnovasTabelas(db: SQLiteDatabase) {

        val createSessoesTable = """
            CREATE TABLE IF NOT EXISTS $TABLE_SESSOES(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                usuario_id INTEGER NOT NULL,
                token TEXT NOT NULL UNIQUE,
                data_sessao TEXT NOT NULL,
                data_expira_em TEXT NOT NULL,
                FOREIGN KEY (usuario_id) REFERENCES $TABLE_USUARIOS(id)
            )
        """.trimIndent()
        db.execSQL(createSessoesTable)

        val createFilmesTable = """
            CREATE TABLE IF NOT EXISTS $TABLE_FILMES(
                id TEXT PRIMARY KEY,
                nome TEXT NOT NULL,
                genero TEXT NOT NULL,
                foto TEXT
            )
        """.trimIndent()
        db.execSQL(createFilmesTable)

        val createDiretoresTable = """
            CREATE TABLE IF NOT EXISTS $TABLE_DIRETORES(
                id TEXT PRIMARY KEY,
                nome TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createDiretoresTable)

        // Indice na coluna de login para performance
        val index_login = """
            CREATE INDEX IF NOT EXISTS index_usuarios_login ON $TABLE_USUARIOS(login)
        """.trimIndent()
        db.execSQL(index_login)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {

        if (oldVersion < 2) {
            val ultimo_login = """
                ALTER TABLE $TABLE_USUARIOS ADD COLUMN data_ultimo_login TEXT
            """.trimIndent()
            db.execSQL(ultimo_login)
        }

        criarnovasTabelas(db)
    }

    fun addUsuario(login: String, password: String): Long {
        val db = this.writableDatabase
        val register = ContentValues().apply {
            put("login", login)
            put("senha", password)
        }
        val id = db.insert(TABLE_USUARIOS, null, register)
        db.close()
        return id
    }

    fun getAllUsuarios(): List<String> {
        val db = this.readableDatabase
        val cursor = db.query(TABLE_USUARIOS, arrayOf("id", "login"),
        null, null, null, null, null)

        val usuariosList = ArrayList<String>()
            while (cursor.moveToNext()) {
                val login = cursor.getString(cursor.getColumnIndexOrThrow("login"))
                usuariosList.add(login)
            }
        cursor.close()
        db.close()
        return usuariosList
    }

    fun salvarFilmes(filmes: List<Filme>) {
        val db = writableDatabase
        db.beginTransaction()

        try {
            for (filme in filmes) {
                val register = ContentValues().apply {
                    put("id", filme.id)
                    put("nome", filme.nome)
                    put("genero", filme.genero)
                    put("foto", filme.foto)
                }

                val filasAtualizadas = db.update(
                    TABLE_FILMES,
                    register,
                    "id = ?",
                    arrayOf(filme.id)
                )

                if (filasAtualizadas == 0) {
                    db.insert(TABLE_FILMES, null, register)
                }
            }

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun getAllFilmes(): List<Filme> {
        val db = readableDatabase
        val cursor: Cursor = db.query(TABLE_FILMES, arrayOf("id", "nome", "genero", "foto"),
            null, null, null, null, null)
        val filmes = mutableListOf<Filme>()

            while (cursor.moveToNext()) {
                val filme = Filme(
                    id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
                    nome = cursor.getString(cursor.getColumnIndexOrThrow("nome")),
                    genero = cursor.getString(cursor.getColumnIndexOrThrow("genero")),
                    foto = cursor.getString(cursor.getColumnIndexOrThrow("foto"))
                )

                filmes.add(filme)
            }

            cursor.close()
            db.close()
            return filmes
    }

    fun salvarDiretores(diretores: List<Diretor>) {
        val db = writableDatabase
        db.beginTransaction()

        try {
            for (diretor in diretores) {
                val register = ContentValues().apply {
                    put("id", diretor.id)
                    put("nome", diretor.nome)
                }

                val filasAtualizadas = db.update(
                    TABLE_DIRETORES,
                    register,
                    "id = ?",
                    arrayOf(diretor.id)
                )

                if (filasAtualizadas == 0) {
                    db.insert(TABLE_DIRETORES, null, register)
                }
            }

            db.setTransactionSuccessful()

        } finally {
            db.endTransaction()
        }
    }

    fun getAllDiretores(): List<Diretor> {
        val db = readableDatabase
        val cursor: Cursor = db.query(TABLE_DIRETORES, arrayOf("id", "nome"),
            null, null, null, null, null)
        val diretores = mutableListOf<Diretor>()

            while (cursor.moveToNext()) {
                val diretor = Diretor(
                    id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
                    nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
                )

                diretores.add(diretor)
            }

        cursor.close()
        db.close()
        return diretores
    }
}