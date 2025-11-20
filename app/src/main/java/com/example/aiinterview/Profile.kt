package com.example.aiinterview

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast

class Profile : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imgAvatar = findViewById<ImageView>(R.id.img_dev_avatar)
        val tvVersion = findViewById<TextView>(R.id.tv_version)
        val btnEmail = findViewById<ImageButton>(R.id.btn_email)
        val btnGithub = findViewById<ImageButton>(R.id.btn_github)
        val btnShare = findViewById<Button>(R.id.btn_share)
        val btnChangelog = findViewById<Button>(R.id.btn_changelog)
        val btnLicense = findViewById<Button>(R.id.btn_license)

        // Set version dynamically from package info
        try {
            val pInfo = packageManager.getPackageInfo(packageName, 0)
            tvVersion.text = "Version ${pInfo.versionName} (${pInfo.versionCode})"
        } catch (e: Exception) {
            // ignore
        }

        btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf("amitagarwal.123076@marwadiuniversity.ac.in")) // change to your email
                putExtra(Intent.EXTRA_SUBJECT, "AI Interview App - Query")
            }
            if (intent.resolveActivity(packageManager) != null) startActivity(intent)
            else Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show()
        }

        btnGithub.setOnClickListener {
            val url = "https://github.com/Amit123248" // change to real repo
            val i = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(i)
        }

        btnShare.setOnClickListener {
            val share = Intent(Intent.ACTION_SEND)
            share.type = "text/plain"
            share.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name1))
            share.putExtra(Intent.EXTRA_TEXT, "Try out ${getString(R.string.app_name)} - https://play.google.com/store/apps/details?id=$packageName")
            startActivity(Intent.createChooser(share, "Share app via"))
        }

        btnChangelog.setOnClickListener {
            // For now show a simple dialog or Toast; you can navigate to a ChangelogActivity.
            Toast.makeText(this, "Changelog: v1.0 - Initial release with modules: Splash, Registration, Dashboard, Aptitude, Interview Prep", Toast.LENGTH_LONG).show()
        }

        btnLicense.setOnClickListener {
            // open license or privacy activity / page
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}
