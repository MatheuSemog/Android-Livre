package com.example.seuprojeto

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.meuappandroid_temalivre.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editEntrada = findViewById<EditText>(R.id.editEntrada)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)
        val txtTitulo = findViewById<TextView>(R.id.txtTitulo)

        txtTitulo.text = ""

        // Evento do botão
        btnConfirmar.setOnClickListener {

            val textoDigitado = editEntrada.text.toString().trim()

            if (textoDigitado.isNotEmpty()) {
                txtTitulo.text = textoDigitado
            } else {
                txtTitulo.text = "Digite alguma coisa!"
            }
        }
    }
}