package com.yogesh.routecard_atc
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class ThawingFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thawing_form)

        val sleDate = findViewById<EditText>(R.id.etSleDate)
        val anteStart = findViewById<EditText>(R.id.etAnteStart)
        val anteEnd = findViewById<EditText>(R.id.etAnteEnd)
        val rtStart = findViewById<EditText>(R.id.etRTStart)
        val rtEnd = findViewById<EditText>(R.id.etRTEnd)
        val signDate = findViewById<EditText>(R.id.etSignDate)
        val submitBtn = findViewById<Button>(R.id.btnSubmit)

        setDateTimePicker(sleDate)
        setDateTimePicker(anteStart)
        setDateTimePicker(anteEnd)
        setDateTimePicker(rtStart)
        setDateTimePicker(rtEnd)
        setDateTimePicker(signDate)

        submitBtn.setOnClickListener {
            Toast.makeText(this, "Form Submitted Successfully", Toast.LENGTH_LONG).show()
        }
    }

    private fun setDateTimePicker(editText: EditText) {
        editText.setOnClickListener {
            val cal = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    TimePickerDialog(
                        this,
                        { _, hour, minute ->
                            editText.setText(
                                "$day/${month + 1}/$year  $hour:$minute"
                            )
                        },
                        cal.get(Calendar.HOUR_OF_DAY),
                        cal.get(Calendar.MINUTE),
                        true
                    ).show()
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }
}
