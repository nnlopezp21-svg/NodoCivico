package com.example.nodocivico.models

enum class ReportStatus(val value: String, val description: String) {
    PENDING("pendiente", "Esperando revisión"),
    IN_PROGRESS("en_proceso", "En proceso de solución"),
    RESOLVED("resuelto", "Problema solucionado")
}