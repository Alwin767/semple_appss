package com.example.alwin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var username: EditText
    private lateinit var password: EditText
    private lateinit var btnLogin: Button
    var usr = ""
    var pwd = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        username = findViewById(R.id.name)
        password = findViewById(R.id.pass)
        btnLogin = findViewById(R.id.log) // Sesuai id Button di XML

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnLogin.setOnClickListener {
            usr = username.text.toString()
            pwd = password.text.toString()

            if (usr == "alwin" && pwd == "1234") {
                Toast.makeText(applicationContext, "Login Berhasil", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@MainActivity, Home::class.java)) // ganti ke activity tujuanmu
                finish()
            } else {
                AlertDialog.Builder(this).apply {
                    setCancelable(false)
                    setMessage("Username atau Password Salah !")
                    setPositiveButton("Keluar") { _, _ ->
                        finishAndRemoveTask()
                        Toast.makeText(applicationContext, "Coba lagi", Toast.LENGTH_SHORT).show()
                    }
                    setNegativeButton("Ulangi") { dialog, _ ->
                        dialog.cancel()
                    }
                    create()
                    show()
                }
            }
        }
    }
}
