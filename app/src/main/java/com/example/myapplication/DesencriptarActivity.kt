package com.example.myapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File

class DesencriptarActivity : AppCompatActivity() {

    lateinit var spinner: Spinner
    lateinit var txtNumero: EditText
    lateinit var txtResultado: TextView

    var mensajes = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_desencriptar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets}

        spinner = findViewById(R.id.spinnerMensajes)
        txtNumero = findViewById(R.id.txtNumeroDes)
        txtResultado = findViewById(R.id.txtResultadoDes)

        val btnDes = findViewById<Button>(R.id.btnDesencriptar)
        cargarMensajes()

        btnDes.setOnClickListener {

            val posicion = spinner.selectedItemPosition
            val datos = mensajes[posicion].split("|")
            val mensajeEncriptado = datos[2]
            val original = datos[0]
            val numero = txtNumero.text.toString().toInt()
            val resultado = desencriptar(mensajeEncriptado, numero)

            if (resultado == original) {
                txtResultado.text = "Correcto: $resultado"

            } else {
                txtResultado.text = "Incorrecto: $resultado"
            }
        }
    }

    fun cargarMensajes() {
    val archivo = File(filesDir, "mensajes.txt")
    if (archivo.exists()) {
        mensajes = archivo.readLines().toMutableList()
        val listaSpinner = mutableListOf<String>()
        for (linea in mensajes) {
            val datos = linea.split("|")
            listaSpinner.add(datos[2])
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listaSpinner)

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }
}

fun desencriptar(
    texto: String,
    desplazamiento: Int
): String {

    var resultado = ""

    for (caracter in texto) {

        if (caracter in 'A'..'Z') {

            val nuevo =
                ((caracter - 'A' - desplazamiento + 26) % 26 + 'A'.code).toChar()

            resultado += nuevo

        } else {

            resultado += caracter
        }
    }

    return resultado
}
}