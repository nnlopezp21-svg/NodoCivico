package com.example.nodocivico.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import com.example.nodocivico.R
import com.example.nodocivico.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Mostrar nombre del usuario
        val prefs = requireActivity().getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val userName = prefs.getString("user_name", "Vecino")
        binding.tvWelcome.text = "¡Hola, $userName!"

        binding.btnNewReport.setOnClickListener {
            requireView().findNavController().navigate(R.id.action_homeFragment_to_createReportFragment)
        }

        binding.btnMyReports.setOnClickListener {
            val bundle = Bundle()
            bundle.putBoolean("isMyReports", true)
            requireView().findNavController().navigate(R.id.reportListFragment, bundle)
        }

        binding.btnCommunityReports.setOnClickListener {
            val bundle = Bundle()
            bundle.putBoolean("isMyReports", false)
            requireView().findNavController().navigate(R.id.reportListFragment, bundle)
        }

        binding.btnCalendar.setOnClickListener {
            requireView().findNavController().navigate(R.id.action_homeFragment_to_calendarRemindersFragment)
        }

        binding.btnSync.setOnClickListener {
            requireView().findNavController().navigate(R.id.action_homeFragment_to_syncStatusFragment)
        }

        binding.btnSettings.setOnClickListener {
            requireView().findNavController().navigate(R.id.action_homeFragment_to_settingsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}