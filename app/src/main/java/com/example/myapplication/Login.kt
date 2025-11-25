package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.SignInButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

import android.bluetooth.BluetoothManager
import android.content.Context

class Login : AppCompatActivity() {

    private val GOOGLE_SIGN_IN = 100
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val googleConf = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        val googleClient = GoogleSignIn.getClient(this, googleConf)

        val etEmail = findViewById<EditText>(R.id.editTextEmail)
        val etPass = findViewById<EditText>(R.id.editTextPassword)
        val btnGoogle = findViewById<SignInButton>(R.id.btnGoogleSign)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val tvRegistro = findViewById<TextView>(R.id.textViewRegister)
        val tvOlvido = findViewById<TextView>(R.id.textViewForgotPassword)
        val btnBluetooth = findViewById<Button>(R.id.buttonCheckBluetooth)

        btnGoogle.setOnClickListener {
            val intent = googleClient.signInIntent
            startActivityForResult(intent, GOOGLE_SIGN_IN)
        }

        buttonLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val pass = etPass.text.toString()

            if (email.isEmpty() || pass.isEmpty()) {
                showAlert("Error", "Por favor ingresa correo y contraseña")
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener {
                    irAHome() // ¡Si funciona, entra a la app!
                }
                .addOnFailureListener {
                    showAlert("Error", "Correo o contraseña incorrectos")
                }
        }

        btnBluetooth.setOnClickListener {
            checkBluetoothStatus()
        }

        tvRegistro.setOnClickListener {
            startActivity(Intent(this, Registrarse::class.java))
        }
        tvOlvido.setOnClickListener {
            startActivity(Intent(this, Clave::class.java))
        }

        if (auth.currentUser != null) {
            irAHome()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == GOOGLE_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(Exception::class.java)!!
                autenticarEnFirebaseConGoogle(account.idToken!!)
            } catch (e: Exception) {
                Toast.makeText(this, "Error Google: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun autenticarEnFirebaseConGoogle(idToken: String) {
        val credencial = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credencial)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    irAHome()
                } else {
                    showAlert("Error", "Fallo autenticación con Google")
                }
            }
    }

    private fun irAHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun checkBluetoothStatus() {
        val bluetoothManager = getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
        val bluetoothAdapter = bluetoothManager.adapter
        if (bluetoothAdapter == null) {
            showAlert("Error", "Sin Bluetooth")
        } else if (bluetoothAdapter.isEnabled) {
            showAlert("Estado", "Bluetooth ENCENDIDO ✅")
        } else {
            showAlert("Estado", "Bluetooth APAGADO ❌")
        }
    }

    private fun showAlert(t: String, m: String) {
        AlertDialog.Builder(this).setTitle(t).setMessage(m).setPositiveButton("Ok", null).show()
    }
}