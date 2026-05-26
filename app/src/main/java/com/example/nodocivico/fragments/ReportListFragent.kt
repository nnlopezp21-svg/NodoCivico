package com.example.nodocivico.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nodocivico.R
import com.example.nodocivico.adapters.ReportAdapter
import com.example.nodocivico.data.AppDatabase
import com.example.nodocivico.databinding.FragmentReportListBinding
import com.example.nodocivico.models.Report
import kotlinx.coroutines.launch

class ReportListFragment : Fragment() {

    private var _binding: FragmentReportListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ReportAdapter

    private val reportsList = mutableListOf<Report>()

    private var isMyReports = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentReportListBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {

            isMyReports = it.getBoolean("isMyReports", true)
        }

        setupRecyclerView()

        loadReports()

        if (isMyReports) {
            binding.tvTitle.text = "Mis Reportes"
        } else {
            binding.tvTitle.text = "Reportes Comunitarios"
        }
    }

    private fun setupRecyclerView() {

        adapter = ReportAdapter(reportsList) { report ->

            val bundle = Bundle()

            bundle.putInt("reportId", report.id)

            requireView().findNavController()
                .navigate(R.id.reportDetailFragment, bundle)
        }

        binding.rvReports.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvReports.adapter = adapter
    }

    private fun loadReports() {

        lifecycleScope.launch {

            val db = AppDatabase.getDatabase(requireContext())

            val reports = db.reportDao().getAllReports()

            reportsList.clear()

            reportsList.addAll(reports)

            adapter.notifyDataSetChanged()

            if (reportsList.isEmpty()) {

                binding.tvEmpty.visibility = View.VISIBLE

                binding.rvReports.visibility = View.GONE

            } else {

                binding.tvEmpty.visibility = View.GONE

                binding.rvReports.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}