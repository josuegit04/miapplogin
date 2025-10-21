package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

// --- IMPORTS AÑADIDOS PARA BLUETOOTH ---
import android.bluetooth.BluetoothManager
import android.content.Context

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val textViewForgotPassword = findViewById<TextView>(R.id.textViewForgotPassword)
        val textViewRegister = findViewById<TextView>(R.id.textViewRegister)

        val buttonCheckBluetooth = findViewById<Button>(R.id.buttonCheckBluetooth)

        buttonCheckBluetooth.setOnClickListener {
            checkBluetoothStatus()
        }

        buttonLogin.setOnClickListener {
            showLoginAlert()
        }

        textViewForgotPassword.setOnClickListener {
            val intent = Intent(this, Clave::class.java)
            startActivity(intent)
        }

        textViewRegister.setOnClickListener {
            val intent = Intent(this, Registrarse::class.java)
            startActivity(intent)
        }
    }

    private fun checkBluetoothStatus() {
        val bluetoothManager = getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
        val bluetoothAdapter = bluetoothManager.adapter

        if (bluetoothAdapter == null) {
            showAlert("Error", "Este dispositivo no es compatible con Bluetooth.")
            return
        }

        if (bluetoothAdapter.isEnabled) {
            showAlert("Estado de Bluetooth", "¡El Bluetooth está ENCENDIDO! ✅")
        }
        else {
            showAlert("Estado de Bluetooth", "El Bluetooth está APAGADO. ❌")
        }
    }


    private fun showAlert(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }

    private fun showLoginAlert() {
        showAlert("Inicio de Sesión", "Has iniciado sesión correctamente.")
    }
}