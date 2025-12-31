package com.yogesh.routecard_atc.utils

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.view.MotionEvent
import android.widget.EditText
import java.text.SimpleDateFormat
import java.util.*

object DateTimePickerHelper {

    private val calendar = Calendar.getInstance()

    /**
     * Attach a Date+Time picker to an EditText.
     * Clicking the EditText or drawable will open picker.
     */
    fun attachDateTimePicker(editText: EditText, context: Context) {

        // Click on EditText
        editText.setOnClickListener {
            openDatePicker(editText, context)
        }

        // Click on drawable (right icon)
        editText.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_UP) {
                val drawableEnd = editText.compoundDrawables[2] // right drawable
                if (drawableEnd != null) {
                    val bounds = drawableEnd.bounds
                    val x = event.x.toInt()
                    if (x >= editText.width - editText.paddingEnd - bounds.width()) {
                        openDatePicker(editText, context)
                        return@setOnTouchListener true
                    }
                }
            }
            false
        }
    }

    private fun openDatePicker(targetEditText: EditText, context: Context) {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePicker = DatePickerDialog(
            context,
            { _, selectedYear, selectedMonth, selectedDay ->

                calendar.set(Calendar.YEAR, selectedYear)
                calendar.set(Calendar.MONTH, selectedMonth)
                calendar.set(Calendar.DAY_OF_MONTH, selectedDay)

                openTimePicker(targetEditText, context)
            },
            year,
            month,
            day
        )

        datePicker.datePicker.maxDate = System.currentTimeMillis()
        datePicker.show()
    }

    private fun openTimePicker(targetEditText: EditText, context: Context) {
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        val timePicker = TimePickerDialog(
            context,
            { _, selectedHour, selectedMinute ->
                calendar.set(Calendar.HOUR_OF_DAY, selectedHour)
                calendar.set(Calendar.MINUTE, selectedMinute)

                val sdf = SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault())
                targetEditText.setText(sdf.format(calendar.time))
            },
            hour,
            minute,
            false // 12-hour format
        )

        timePicker.show()
    }
}
