package com.example.nodocivico.fragments

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.nodocivico.R
import com.example.nodocivico.network.SyncManager
import kotlinx.coroutines.launch

class SyncStatusFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(
            R.layout.fragment_sync_status,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        val tvConnection =
            view.findViewById<TextView>(R.id.tvConnection)

        val tvSync =
            view.findViewById<TextView>(R.id.tvSync)

        val btnSync =
            view.findViewById<Button>(R.id.btnSync)

        if (isOnline()) {

            tvConnection.text =
                "🟢 Conectado a internet"

        } else {

            tvConnection.text =
                "🔴 Sin conexión"
        }

        btnSync.setOnClickListener {

            lifecycleScope.launch {

                try {

                    val syncManager =
                        SyncManager(requireContext())

                    syncManager.syncReports()

                    tvSync.text =
                        "✅ Sincronización completada"

                    Toast.makeText(
                        requireContext(),
                        "Datos sincronizados",
                        Toast.LENGTH_SHORT
                    ).show()

                } catch (e: Exception) {

                    tvSync.text =
                        "❌ Error de sincronización"
                }
            }
        }
    }

    private fun isOnline(): Boolean {

        val connectivityManager =
            requireContext().getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager

        val network =
            connectivityManager.activeNetwork
                ?: return false

        val capabilities =
            connectivityManager.getNetworkCapabilities(network)
                ?: return false

        return capabilities.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_INTERNET
        )
    }
}