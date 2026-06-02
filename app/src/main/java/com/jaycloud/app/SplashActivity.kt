package com.jaycloud.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        val btnContinue =
            findViewById<Button>(R.id.btnContinue)

        btnContinue.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CloudActivity::class.java
                )
            )

            finish()
        }
    }
}