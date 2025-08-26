package ru.zgys.fltrs.app

import android.content.Context
import android.content.pm.ActivityInfo
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR
import android.os.Bundle
import android.text.Editable
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.zgys.fltrs.Solver

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestedOrientation = SCREEN_ORIENTATION_SENSOR
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val clearBtn = findViewById<Button>(R.id.clear_btn)
        val positiveMask1 = findViewById<EditText>(R.id.positive_mask_1)
        val positiveMask2 = findViewById<EditText>(R.id.positive_mask_2)
        val positiveMask3 = findViewById<EditText>(R.id.positive_mask_3)
        val positiveMask4 = findViewById<EditText>(R.id.positive_mask_4)
        val positiveMask5 = findViewById<EditText>(R.id.positive_mask_5)

        val negativeMask1 = findViewById<EditText>(R.id.negative_mask_1)
        val negativeMask2 = findViewById<EditText>(R.id.negative_mask_2)
        val negativeMask3 = findViewById<EditText>(R.id.negative_mask_3)
        val negativeMask4 = findViewById<EditText>(R.id.negative_mask_4)
        val negativeMask5 = findViewById<EditText>(R.id.negative_mask_5)

        val haveNoLetters = findViewById<EditText>(R.id.have_no_letters)

        val words = ArrayList<String> ()
        val wordsAdapter = ArrayAdapter(this, R.layout.list_item, words)
        val wordsList = findViewById<ListView>(R.id.words_list)
        wordsList.adapter = wordsAdapter

        clearBtn.setOnClickListener {
            positiveMask1.text.clear()
            positiveMask2.text.clear()
            positiveMask3.text.clear()
            positiveMask4.text.clear()
            positiveMask5.text.clear()

            negativeMask1.text.clear()
            negativeMask2.text.clear()
            negativeMask3.text.clear()
            negativeMask4.text.clear()
            negativeMask5.text.clear()

            haveNoLetters.text.clear()

            words.clear()
            wordsAdapter.notifyDataSetChanged()
        }

        val searchButton = findViewById<Button>(R.id.search_btn)
        val solver = Solver()
        searchButton.setOnClickListener {
            val positiveMask = listOf(
                positiveMask1.getTextOrNull()?.get(0),
                positiveMask2.getTextOrNull()?.get(0),
                positiveMask3.getTextOrNull()?.get(0),
                positiveMask4.getTextOrNull()?.get(0),
                positiveMask5.getTextOrNull()?.get(0),
            )

            val negativeMask = listOf(
                negativeMask1.getTextOrNull(),
                negativeMask2.getTextOrNull(),
                negativeMask3.getTextOrNull(),
                negativeMask4.getTextOrNull(),
                negativeMask5.getTextOrNull(),
            )

            val haveNoLettersMask = HashSet(haveNoLetters.text.toString().toCharArray().asList())

            val found = solver.solve(positiveMask, negativeMask, haveNoLettersMask).take(50)

            words.clear()
            words.addAll(found)
            wordsAdapter.notifyDataSetChanged()

            this.currentFocus?.let { view ->
                val imm = getSystemService(INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.hideSoftInputFromWindow(view.windowToken, 0)
            }
        }




    }
}

fun EditText.getTextOrNull():String? {
    return if (text.isEmpty())
        null
    else text.toString().lowercase()
}