package com.example.nodocivico.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import com.example.nodocivico.data.AppDatabase
import com.example.nodocivico.databinding.FragmentCreateReportBinding
import com.example.nodocivico.models.Report
import kotlinx.coroutines.launch

class CreateReportFragment : Fragment() {

    private var _binding: FragmentCreateReportBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentCreateReportBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinners()

        binding.btnSave.setOnClickListener {

            if (validateForm()) {
                saveReport()
            }
        }

        binding.btnCancel.setOnClickListener {
            requireView().findNavController().navigateUp()
        }
    }

    private fun setupSpinners() {

        val categories = arrayOf(
            "Alumbrado",
            "Baches",
            "Basura",
            "Áreas Verdes",
            "Seguridad",
            "Otros"
        )

        val categoryAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )

        categoryAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerCategory.adapter = categoryAdapter

        val priorities = arrayOf("Baja", "Media", "Alta")

        val priorityAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            priorities
        )

        priorityAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerPriority.adapter = priorityAdapter
    }

    private fun validateForm(): Boolean {

        var isValid = true

        if (binding.etDescription.text.toString().trim().isEmpty()) {

            binding.etDescription.error = "Descripción requerida"

            isValid = false
        }

        if (binding.etLocation.text.toString().trim().isEmpty()) {

            binding.etLocation.error = "Ubicación requerida"

            isValid = false
        }

        return isValid
    }

    private fun saveReport() {

        val report = Report(

            category = binding.spinnerCategory.selectedItem.toString(),

            description = binding.etDescription.text.toString(),

            location = binding.etLocation.text.toString(),

            priority = binding.spinnerPriority.selectedItemPosition + 1,

            status = "pendiente",

            date = System.currentTimeMillis()
        )

        lifecycleScope.launch {

            val db = AppDatabase.getDatabase(requireContext())

            db.reportDao().insertReport(report)

            Toast.makeText(
                requireContext(),
                "Reporte guardado correctamente",
                Toast.LENGTH_SHORT
            ).show()

            requireView().findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}