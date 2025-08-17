package com.example.complementario6

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun onClickLinear(v: View?) {
        val intent = Intent(this, LinearRegistroActivity::class.java)
        startActivity(intent)
    }

    fun onClickFrame(v: View?) {
        val intent = Intent(this, FrameRegistroActivity::class.java)
        startActivity(intent)
    }

    fun onClickConstraint(v: View?) {
        val intent = Intent(this, ConstraintRegistroActivity::class.java)
        startActivity(intent)
    }

    fun onClickTable(v: View?) {
        val intent = Intent(this, TableRegistroActivity::class.java)
        startActivity(intent)
    }
}
