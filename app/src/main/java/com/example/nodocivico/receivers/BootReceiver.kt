package com.example.nodocivico.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        if (
            intent.action ==
            Intent.ACTION_BOOT_COMPLETED
        ) {

            Toast.makeText(
                context,
                "Dispositivo iniciado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}