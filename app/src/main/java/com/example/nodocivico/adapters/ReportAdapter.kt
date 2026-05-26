package com.example.nodocivico.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nodocivico.R
import com.example.nodocivico.databinding.ItemReportBinding
import com.example.nodocivico.models.Report
import java.text.SimpleDateFormat
import java.util.Locale

class ReportAdapter(
    private val reports: List<Report>,
    private val onItemClick: (Report) -> Unit
) : RecyclerView.Adapter<ReportAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemReportBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(reports[position], onItemClick)
    }

    override fun getItemCount(): Int = reports.size

    class ViewHolder(private val binding: ItemReportBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(report: Report, onItemClick: (Report) -> Unit) {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

            binding.tvCategory.text = report.category
            binding.tvDescription.text = report.description.take(80) + if (report.description.length > 80) "..." else ""
            binding.tvLocation.text = report.location
            binding.tvDate.text = dateFormat.format(report.date)

            // Prioridad
            val priorityText = when (report.priority) {
                1 -> "Baja"
                2 -> "Media"
                else -> "Alta"
            }
            binding.tvPriority.text = priorityText

            // Estado con color
            val statusColor = when (report.status) {
                "pendiente" -> android.graphics.Color.rgb(255, 152, 0) // Naranja
                "en_proceso" -> android.graphics.Color.rgb(33, 150, 243) // Azul
                else -> android.graphics.Color.rgb(76, 175, 80) // Verde
            }
            binding.tvStatus.setTextColor(statusColor)
            binding.tvStatus.text = when (report.status) {
                "pendiente" -> "⚡ Pendiente"
                "en_proceso" -> "🔄 En proceso"
                else -> "✅ Resuelto"
            }

            binding.root.setOnClickListener { onItemClick(report) }
        }
    }
}