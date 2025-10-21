package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class Registrarse : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.registrarse)

        val buttonRegister = findViewById<Button>(R.id.buttonRegister)

        val buttonBack = findViewById<Button>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish()
        }

        buttonRegister.setOnClickListener {
            showRegisterAlert()
        }
    }

    private fun showRegisterAlert() {
        AlertDialog.Builder(this)
            .setTitle("Registro Exitoso")
            .setMessage("Tu cuenta ha sido creada correctamente.")
            .setPositiveButton("Genial") { dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .create()
            .show()
    }
}