package com.nyx.lab

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = true
        web.settings.allowFileAccessFromFileURLs = true
        web.settings.allowUniversalAccessFromFileURLs = true
        web.webViewClient = WebViewClient()
        web.loadUrl("file:///android_asset/caixa.html")

        setContentView(web)
    }

    override fun onBackPressed() {
        val wv = findViewById<WebView?>(android.R.id.content)
        finish()
    }
}
