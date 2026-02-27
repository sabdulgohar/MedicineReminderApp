package com.nfsg.medicinereminderapp

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.nfsg.medicinereminderapp.ui.theme.MedicineReminderAppTheme
import java.util.Calendar
import kotlin.text.format

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MedicineReminderAppTheme {
                MedicineScreen()
            }
        }
    }
}

@Composable
fun MedicineScreen() {

    var medicineName by remember { mutableStateOf("") }
    var selectedSlot by remember { mutableStateOf("Select Slot") }
    var selectedDate by remember { mutableStateOf("Select Date") }
    var selectedTime by remember { mutableStateOf("Select Time") }
    var selectedDays by remember { mutableStateOf("3") }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val datePicker = DatePickerDialog(
        context,
        { _, year, month, day ->
            selectedDate = "$day/${month + 1}/$year"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val timePicker = TimePickerDialog(
        context,
        { _, hour, minute ->
            selectedTime = String.format("%02d:%02d", hour, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    val slotOptions = listOf(
        "Before Breakfast",
        "After Breakfast",
        "Before Lunch",
        "After Lunch",
        "Before Dinner",
        "After Dinner"
    )

    val dayOptions = listOf("3", "5", "7", "15", "30")

    var expandedSlot by remember { mutableStateOf(false) }
    var expandedDays by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text("Medicine Reminder", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = medicineName,
            onValueChange = { medicineName = it },
            label = { Text("Medicine Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box {
            Button(
                onClick = { expandedSlot = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(selectedSlot)
            }

            DropdownMenu(
                expanded = expandedSlot,
                onDismissRequest = { expandedSlot = false }
            ) {
                slotOptions.forEach { slot ->
                    DropdownMenuItem(
                        text = { Text(slot) },
                        onClick = {
                            selectedSlot = slot
                            expandedSlot = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { datePicker.show() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(selectedDate)
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { timePicker.show() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(selectedTime)
        }

        Spacer(modifier = Modifier.height(15.dp))

        Box {
            Button(
                onClick = { expandedDays = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("$selectedDays Days")
            }

            DropdownMenu(
                expanded = expandedDays,
                onDismissRequest = { expandedDays = false }
            ) {
                dayOptions.forEach { day ->
                    DropdownMenuItem(
                        text = { Text("$day Days") },
                        onClick = {
                            selectedDays = day
                            expandedDays = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                println("Medicine: $medicineName")
                println("Slot: $selectedSlot")
                println("Date: $selectedDate")
                println("Time: $selectedTime")
                println("Days: $selectedDays")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Reminder")
        }
    }
}