package com.example.userprofileapp
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        enableEdgeToEdge()

        prefs = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etBio = findViewById<EditText>(R.id.etBio)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupColor)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // 🔁 Load saved data
        loadData(etName, etEmail, etAge, etBio, radioGroup)

        // 💾 Save data
        btnSave.setOnClickListener {
            val editor = prefs.edit()

            editor.putString("name", etName.text.toString())
            editor.putString("email", etEmail.text.toString())
            editor.putString("age", etAge.text.toString())
            editor.putString("bio", etBio.text.toString())

            val selectedId = radioGroup.checkedRadioButtonId
            editor.putInt("color", selectedId)

            editor.apply()

            Toast.makeText(this, "Profile Saved!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadData(
        etName: EditText,
        etEmail: EditText,
        etAge: EditText,
        etBio: EditText,
        radioGroup: RadioGroup
    ) {
        etName.setText(prefs.getString("name", ""))
        etEmail.setText(prefs.getString("email", ""))
        etAge.setText(prefs.getString("age", ""))
        etBio.setText(prefs.getString("bio", ""))

        val savedColorId = prefs.getInt("color", -1)
        if (savedColorId != -1) {
            radioGroup.check(savedColorId)
        }
    }
}