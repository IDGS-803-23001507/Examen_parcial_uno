package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File

class EncriptarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_encriptar)

        val txtMensaje = findViewById<EditText>(R.id.txtMensaje)
        val txtNumero = findViewById<EditText>(R.id.txtNumero)
        val btnEncriptar = findViewById<Button>(R.id.btnEncriptar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnEncriptar.setOnClickListener {

            val mensaje = txtMensaje.text.toString().uppercase()
            val numero = txtNumero.text.toString()

            if (mensaje.isEmpty() || numero.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val desplazamiento = numero.toInt()

            val resultado = encriptar(mensaje, desplazamiento)

            txtResultado.text = resultado

            guardarArchivo(mensaje, desplazamiento, resultado)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    }

        fun encriptar(texto: String, desplazamiento: Int): String {

            var resultado = ""

            for (caracter in texto) {

                if (caracter in 'A'..'Z') {

                    val nuevo = ((caracter - 'A' + desplazamiento) % 26 + 'A'.code).toChar()
                    resultado += nuevo

                } else {

                    resultado += caracter
                }
            }

            return resultado
        }

        public fun guardarArchivo(original: String, numero: Int, encriptado: String) {

            val archivo = File(filesDir, "mensajes.txt")

            archivo.appendText("$original|$numero|$encriptado\n")
        }
    }
