package com.example.nodocivico.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import com.example.nodocivico.R
import com.example.nodocivico.data.AppDatabase
import kotlinx.coroutines.launch

class ReportDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(
            R.layout.fragment_report_detail,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        val reportId =
            arguments?.getInt("reportId") ?: 0

        val tvCategory =
            view.findViewById<TextView>(R.id.tvCategory)

        val tvDescription =
            view.findViewById<TextView>(R.id.tvDescription)

        val tvLocation =
            view.findViewById<TextView>(R.id.tvLocation)

        val tvStatus =
            view.findViewById<TextView>(R.id.tvStatus)

        val btnDelete =
            view.findViewById<Button>(R.id.btnDelete)

        val btnBack =
            view.findViewById<Button>(R.id.btnBack)

        lifecycleScope.launch {

            val db =
                AppDatabase.getDatabase(requireContext())

            val reports =
                db.reportDao().getAllReports()

            val report =
                reports.find { it.id == reportId }

            report?.let { report ->

                tvCategory.text =
                    "📌 ${report.category}"

                tvDescription.text =
                    "📝 ${report.description}"

                tvLocation.text =
                    "📍 ${report.location}"

                tvStatus.text =
                    "⚡ ${report.status}"

                btnDelete.setOnClickListener {

                    lifecycleScope.launch {

                        db.reportDao().deleteReport(report)

                        Toast.makeText(
                            requireContext(),
                            "Reporte eliminado",
                            Toast.LENGTH_SHORT
                        ).show()

                        requireView()
                            .findNavController()
                            .navigateUp()
                    }
                }
            }
        }

        btnBack.setOnClickListener {

            requireView()
                .findNavController()
                .navigateUp()
        }
    }
}