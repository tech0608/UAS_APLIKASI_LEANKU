package com.example.loginleaku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {
    private lateinit var mAuth: FirebaseAuth
    private lateinit var logoutButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        mAuth = FirebaseAuth.getInstance()

        // Initialize the Logout Button
        logoutButton = findViewById(R.id.logoutButton)

        logoutButton.setOnClickListener {
            logoutUser()
        }
    }

    // Logout function
    private fun logoutUser() {
        // Sign out the user using Firebase Authentication
        mAuth.signOut()

        // Show a message to the user
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()

        // Redirect to LoginActivity
        startActivity(Intent(this, LoginActivity::class.java))
        finish()  // Close HomeActivity so user can't go back to it
    }
}
