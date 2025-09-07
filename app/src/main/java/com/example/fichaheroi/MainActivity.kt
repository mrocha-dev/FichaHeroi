package com.example.fichaheroi

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val PREFS_NAME = "prefs_heroi"
        const val KEY_CODINOME = "codinome"
    }

    private lateinit var prefs: SharedPreferences
    private lateinit var etCodinome: EditText
    private lateinit var btnCriar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        etCodinome = findViewById(R.id.etCodinome)
        btnCriar = findViewById(R.id.btnCriarPerfil)

        // Se já existir, pré-preenche o EditText
        val saved = prefs.getString(KEY_CODINOME, null)
        saved?.let { etCodinome.setText(it) }

        btnCriar.setOnClickListener {
            val codinome = etCodinome.text.toString().trim()
            // salva no SharedPreferences (sobrescreve)
            prefs.edit().putString(KEY_CODINOME, codinome).apply()

            // navega pra criação do herói enviando o codinome
            val intent = Intent(this, CriacaoHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            startActivity(intent)
        }
    }
}
