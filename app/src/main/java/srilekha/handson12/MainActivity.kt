package srilekha.handson12

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val languageText = findViewById<TextView>(R.id.languageText)

        val englishButton = findViewById<Button>(R.id.englishButton)
        val teluguButton = findViewById<Button>(R.id.teluguButton)
        val hindiButton = findViewById<Button>(R.id.hindiButton)

        // Display current language
        val language = Locale.getDefault().displayLanguage
        languageText.text = getString(
            R.string.current_language,
            language
        )

        // English button
        englishButton.setOnClickListener {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags("en")
            )
        }

        // Telugu button
        teluguButton.setOnClickListener {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags("te")
            )
        }

        // Hindi button
        hindiButton.setOnClickListener {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags("hi")
            )
        }
    }
}