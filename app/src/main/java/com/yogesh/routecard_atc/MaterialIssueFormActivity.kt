package com.yogesh.routecard_atc

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.MotionEvent
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*
import com.yogesh.routecard_atc.utils.DateTimePickerHelper

class MaterialIssueFormActivity : AppCompatActivity() {
    private lateinit var etstores: EditText
    private lateinit var etQuality: EditText
    private lateinit var etProduction: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_material_issue_form)
        etstores = findViewById(R.id.etStores)
        etQuality = findViewById(R.id.etQuality)
        etProduction = findViewById(R.id.etProduction)

        // Attach picker to all 3 EditTexts
        DateTimePickerHelper.attachDateTimePicker(etstores, this)
        DateTimePickerHelper.attachDateTimePicker(etQuality, this)
        DateTimePickerHelper.attachDateTimePicker(etProduction, this)
    }
}

