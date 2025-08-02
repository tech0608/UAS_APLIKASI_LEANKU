package com.example.loginleaku

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.example.loginleaku.HomeActivity

class DefaultActivity : AppCompatActivity() {
    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_default)

        mAuth = FirebaseAuth.getInstance()

        // Check if the user is logged in
        val currentUser = mAuth.currentUser
        if (currentUser != null) {
            // User is logged in, navigate to HomeActivity
            startActivity(Intent(this, HomeActivity::class.java))
            finish()  // Close DefaultActivity so user can't go back to it
        } else {
            // User is not logged in, navigate to LoginActivity
            startActivity(Intent(this, LoginActivity::class.java))
            finish()  // Close DefaultActivity
        }
    }
}
