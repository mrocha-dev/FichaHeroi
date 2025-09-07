package com.example.fichaheroi

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject

class CriacaoHeroiActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var rgAlinhamento: RadioGroup
    private lateinit var cbVoo: CheckBox
    private lateinit var cbForca: CheckBox
    private lateinit var cbTelepatia: CheckBox
    private lateinit var cbRajadas: CheckBox
    private lateinit var cbVelocidade: CheckBox
    private lateinit var ivAvatar: ImageView
    private lateinit var btnGerar: Button

    private val avatars = listOf(
        R.drawable.avatar1,
        R.drawable.avatar2,
        R.drawable.avatar3,
        R.drawable.avatar4
    )
    private var avatarIndex = 0

    companion object {
        const val PREFS_NAME = "prefs_heroi"
        const val KEY_LAST_HERO_JSON = "last_hero_json"
    }
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criacao_heroi)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        tvWelcome = findViewById(R.id.tvWelcome)
        rgAlinhamento = findViewById(R.id.rgAlinhamento)
        cbVoo = findViewById(R.id.cbVoo)
        cbForca = findViewById(R.id.cbForca)
        cbTelepatia = findViewById(R.id.cbTelepatia)
        cbRajadas = findViewById(R.id.cbRajadas)
        cbVelocidade = findViewById(R.id.cbVelocidade)
        ivAvatar = findViewById(R.id.ivAvatar)
        btnGerar = findViewById(R.id.btnGerarFicha)

        // Recebe codinome da MainActivity (ou da edição)
        val codinome = intent.getStringExtra("codinome") ?: ""
        tvWelcome.text = "Personalize o perfil de: $codinome"

        // Se for edição, podem vir extras para pré-preencher (desafio 1)
        intent.getStringExtra("alinhamento")?.let { alin ->
            when (alin) {
                "Herói" -> rgAlinhamento.check(R.id.rbHeroi)
                "Vilão" -> rgAlinhamento.check(R.id.rbVilao)
                "Anti-herói" -> rgAlinhamento.check(R.id.rbAntiHeroi)
            }
        }
        val poderes = intent.getStringArrayListExtra("poderes")
        poderes?.let {
            cbVoo.isChecked = it.contains("Voo")
            cbForca.isChecked = it.contains("Super-força")
            cbTelepatia.isChecked = it.contains("Telepatia")
            cbRajadas.isChecked = it.contains("Rajadas de Energia")
            cbVelocidade.isChecked = it.contains("Super-velocidade")
        }
        val avatarRes = intent.getIntExtra("avatarRes", -1)
        if (avatarRes != -1) {
            avatarIndex = avatars.indexOf(avatarRes).takeIf { it >= 0 } ?: 0
        }
        ivAvatar.setImageResource(avatars[avatarIndex])

        ivAvatar.setOnClickListener {
            avatarIndex = (avatarIndex + 1) % avatars.size
            ivAvatar.setImageResource(avatars[avatarIndex])
        }

        btnGerar.setOnClickListener {
            // coleta dados
            val alinhamento = when (rgAlinhamento.checkedRadioButtonId) {
                R.id.rbHeroi -> "Herói"
                R.id.rbVilao -> "Vilão"
                R.id.rbAntiHeroi -> "Anti-herói"
                else -> "Indefinido"
            }
            val listaPoderes = ArrayList<String>()
            if (cbVoo.isChecked) listaPoderes.add("Voo")
            if (cbForca.isChecked) listaPoderes.add("Super-força")
            if (cbTelepatia.isChecked) listaPoderes.add("Telepatia")
            if (cbRajadas.isChecked) listaPoderes.add("Rajadas de Energia")
            if (cbVelocidade.isChecked) listaPoderes.add("Super-velocidade")

            val avatarResId = avatars[avatarIndex]

            // Salva o objeto completo do herói em JSON (desafio 3)
            val heroJson = JSONObject()
            heroJson.put("codinome", codinome)
            heroJson.put("alinhamento", alinhamento)
            heroJson.put("poderes", listaPoderes)
            heroJson.put("avatarRes", avatarResId)
            prefs.edit().putString(KEY_LAST_HERO_JSON, heroJson.toString()).apply()

            // envia pra Tela 3
            val intent = Intent(this, FichaHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", listaPoderes)
            intent.putExtra("avatarRes", avatarResId)
            startActivity(intent)
        }
    }
}
