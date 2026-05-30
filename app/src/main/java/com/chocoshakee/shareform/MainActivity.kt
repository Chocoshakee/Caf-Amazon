package com.chocoshakee.shareform

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.chocoshakee.shareform.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.shareButton.setOnClickListener { shareText() }
    }

    private fun shareText() {
        val title = binding.titleEditText.text.toString().trim()
        val message = binding.messageEditText.text.toString().trim()

        if (title.isEmpty() && message.isEmpty()) {
            Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show()
            return
        }

        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
            if (binding.includeTitleCheckBox.isChecked && title.isNotEmpty()) {
                putExtra(Intent.EXTRA_SUBJECT, title)
            }
        }

        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_chooser_title)))
    }
}
