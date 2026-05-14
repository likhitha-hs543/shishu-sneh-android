package com.shishusneh.app.data.constants

data class VaccinationDef(val name: String, val disease: String, val weeks: Int)
data class MilestoneDef(val name: String, val category: String, val weeks: Int)

val VACCINATION_SCHEDULE = listOf(
    VaccinationDef("BCG", "Tuberculosis", 0),
    VaccinationDef("OPV 0", "Polio", 0),
    VaccinationDef("Hep B 1", "Hepatitis B", 0),
    VaccinationDef("OPV 1", "Polio", 6),
    VaccinationDef("Pentavalent 1", "DPT, HepB, Hib", 6),
    VaccinationDef("IPV 1", "Polio", 6),
    VaccinationDef("Rotavirus 1", "Diarrhea", 6),
    VaccinationDef("OPV 2", "Polio", 10),
    VaccinationDef("Pentavalent 2", "DPT, HepB, Hib", 10),
    VaccinationDef("Rotavirus 2", "Diarrhea", 10),
    VaccinationDef("OPV 3", "Polio", 14),
    VaccinationDef("Pentavalent 3", "DPT, HepB, Hib", 14),
    VaccinationDef("IPV 2", "Polio", 14),
    VaccinationDef("Rotavirus 3", "Diarrhea", 14),
    VaccinationDef("Measles 1", "Measles", 36),
    VaccinationDef("Vitamin A 1", "Deficiency", 36)
)

val MILESTONES_LIST = listOf(
    MilestoneDef("Social Smile", "Social/Emotional", 8),
    MilestoneDef("Coos, makes gurgling sounds", "Language", 8),
    MilestoneDef("Holds head up steadily", "Physical", 16),
    MilestoneDef("Rolls from tummy to back", "Physical", 16),
    MilestoneDef("Babbling (ba-ba, da-da)", "Language", 24),
    MilestoneDef("Sits without support", "Physical", 36),
    MilestoneDef("Responds to own name", "Social/Emotional", 36),
    MilestoneDef("Stands with support", "Physical", 40)
)

const val FIRESTORE_DATABASE_ID = "ai-studio-0abab1c2-6aeb-4622-996d-86e988d85f51"
