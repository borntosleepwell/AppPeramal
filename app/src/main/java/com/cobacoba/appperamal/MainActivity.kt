package com.cobacoba.appperamal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edInput1 : EditText = findViewById(R.id.edInput1)
        val edInput2 : EditText = findViewById(R.id.edInput2)
        val btnRamal : Button = findViewById(R.id.btnRamal)
        val txtPlaceholder : TextView = findViewById(R.id.txtPlaceholder)
        val txtRamal : TextView = findViewById(R.id.txtRamal)

        btnRamal.setOnClickListener {
            val input1 = edInput1.text.toString().toString()
            val input2 = edInput2.text.toString().toString()
            val hasil = input1 + input2

            if (hasil.isEmpty()){
                txtRamal.text = "?"
            }else{
                txtRamal.text = hasil
            }
        }

    }
}