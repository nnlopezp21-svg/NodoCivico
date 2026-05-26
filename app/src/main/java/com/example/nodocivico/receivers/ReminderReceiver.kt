package com.example.nodocivico.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        Toast.makeText(
            context,
            "Recordatorio recibido",
            Toast.LENGTH_SHORT
        ).show()
    }
}