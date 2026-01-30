package com.nim2411500064.inventoriaa

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        val menu2 = findViewById<TextView>(R.id.menu2)
        //btn_register hanya untuk membuat variabel baru
        menu2.setOnClickListener {
            val intent = Intent(this, DataBarang::class.java)
            startActivity(intent)
        }

        val menu3 = findViewById<TextView>(R.id.menu3)
        //btn_register hanya untuk membuat variabel baru
        menu3.setOnClickListener {
            val intent = Intent(this, BarangMasuk::class.java)
            startActivity(intent)
        }

        val menu4 = findViewById<TextView>(R.id.menu4)
        //btn_register hanya untuk membuat variabel baru
        menu4.setOnClickListener {
            val intent = Intent(this, BarangKeluar::class.java)
            startActivity(intent)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_dashboard)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}