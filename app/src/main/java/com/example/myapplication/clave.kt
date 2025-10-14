package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.recuperar_clave)

        val buttonSendInstructions = findViewById<Button>(R.id.buttonSendInstructions)

        buttonSendInstructions.setOnClickListener {
            showForgotPasswordAlert()
        }
    }

    private fun showForgotPasswordAlert() {
        AlertDialog.Builder(this)
            .setTitle("Recuperación de Clave")
            .setMessage("Se han enviado las instrucciones a tu correo.")
            .setPositiveButton("Entendido") { dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .create()
            .show()
    }
}
