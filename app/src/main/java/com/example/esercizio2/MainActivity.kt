package com.example.esercizio2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

lateinit var testo: TextView;
lateinit var botton: Button;


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        botton=findViewById(R.id.button);
        testo=findViewById(R.id.testo);
        var numero: Int=0;
        var numero_str: String =""

        botton.setOnClickListener {
            numero=((testo.text.toString().toInt())+1)
            numero_str=numero.toString()
            testo.text=numero_str
        }

    }
}

