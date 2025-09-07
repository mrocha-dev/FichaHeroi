package com.example.fichaheroi

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FichaHeroiActivity : AppCompatActivity() {

    private lateinit var ivAvatarGrande: ImageView
    private lateinit var tvCodinome: TextView
    private lateinit var tvAlinhamento: TextView
    private lateinit var tvPoderes: TextView
    private lateinit var btnEditar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ficha_heroi)

        ivAvatarGrande = findViewById(R.id.ivAvatarGrande)
        tvCodinome = findViewById(R.id.tvCodinome)
        tvAlinhamento = findViewById(R.id.tvAlinhamento)
        tvPoderes = findViewById(R.id.tvPoderes)
        btnEditar = findViewById(R.id.btnEditar)

        val codinome = intent.getStringExtra("codinome") ?: "—"
        val alinhamento = intent.getStringExtra("alinhamento") ?: "Indefinido"
        val poderes = intent.getStringArrayListExtra("poderes") ?: arrayListOf()
        val avatarRes = intent.getIntExtra("avatarRes", R.drawable.avatar1)

        ivAvatarGrande.setImageResource(avatarRes)
        tvCodinome.text = "Codinome: $codinome"
        tvAlinhamento.text = "Alinhamento: $alinhamento"
        tvPoderes.text = if (poderes.isEmpty()) "Poderes: —" else "Poderes: ${poderes.joinToString(", ")}"

        // Muda cor de fundo conforme alinhamento (desafio 2)
        val root = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.rootFicha)
        when (alinhamento) {
            "Herói" -> root.setBackgroundColor(Color.parseColor("#D6EEFF")) // azul claro
            "Vilão" -> root.setBackgroundColor(Color.parseColor("#FFDFDF")) // tom avermelhado
            "Anti-herói" -> root.setBackgroundColor(Color.parseColor("#E6E6E6")) // cinza
            else -> root.setBackgroundColor(Color.WHITE)
        }

        // Desafio 1: botão editar -> volta para CriacaoHeroiActivity com os dados preenchidos
        btnEditar.setOnClickListener {
            val intent = Intent(this, CriacaoHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", ArrayList(poderes))
            intent.putExtra("avatarRes", avatarRes)
            startActivity(intent)
            finish()
        }
    }
}
