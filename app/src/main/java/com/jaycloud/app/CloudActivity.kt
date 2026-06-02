package com.jaycloud.app

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class CloudActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    private var selectedFile: Uri? = null

    private val filePicker =
        registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        ) { uri ->

            if (uri != null) {

                selectedFile = uri

                Toast.makeText(
                    this,
                    "Selected: ${uri.lastPathSegment}",
                    Toast.LENGTH_SHORT
                ).show()

                // Upload feature will be added next
            }
        }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cloud)

        webView = findViewById(R.id.webView)

        val fabUpload =
            findViewById<FloatingActionButton>(
                R.id.fabUpload
            )

        webView.webViewClient = WebViewClient()

        webView.webChromeClient =
            WebChromeClient()

        val settings: WebSettings =
            webView.settings

        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.allowFileAccess = true
        settings.allowContentAccess = true
        settings.loadsImagesAutomatically = true
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = true
        settings.databaseEnabled = true
        settings.mediaPlaybackRequiresUserGesture = false

        webView.loadUrl(
            "https://cloud.vignesh-jay.xyz"
        )

        fabUpload.setOnClickListener {

            filePicker.launch(
                arrayOf("*/*")
            )
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {

        if (webView.canGoBack()) {

            webView.goBack()

        } else {

            super.onBackPressed()
        }
    }
}