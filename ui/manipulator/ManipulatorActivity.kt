package com.example.ucrtb.ui.manipulator

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ucrtb.R

class ManipulatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manipulator)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Манипулятор"

        Toast.makeText(this, "Манипулятор", Toast.LENGTH_SHORT).show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}