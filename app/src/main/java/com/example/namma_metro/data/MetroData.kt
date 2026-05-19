package com.example.namma_metro.data

enum class MetroLine {
    PURPLE, GREEN
}

data class Exit(
    val name: String,
    val landmarks: List<String>,
    val descriptionEn: String,
    val descriptionKn: String
)

data class Station(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val lines: List<MetroLine>,
    val isInterchange: Boolean = lines.size > 1,
    val exits: List<Exit> = emptyList()
)

object MetroNetwork {
    val stations = listOf(
        // Purple Line
        Station("P1", "Indiranagar", "ಇಂದಿರಾನಗರ", listOf(MetroLine.PURPLE)),
        Station("P2", "Halasuru", "ಹಲಸೂರು", listOf(MetroLine.PURPLE)),
        Station("P3", "Trinity", "ಟ್ರಿನಿಟಿ", listOf(MetroLine.PURPLE)),
        Station("P4", "MG Road", "ಎಂ ಜಿ ರಸ್ತೆ", listOf(MetroLine.PURPLE)),
        Station("P5", "Cubbon Park", "ಕಬ್ಬನ್ ಪಾರ್ಕ್", listOf(MetroLine.PURPLE)),
        Station("P6", "Vidhana Soudha", "ವಿಧಾನ ಸೌಧ", listOf(MetroLine.PURPLE)),
        Station("M1", "Majestic", "ಮೆಜೆಸ್ಟಿಕ್", listOf(MetroLine.PURPLE, MetroLine.GREEN), exits = listOf(
            Exit("A", listOf("KSRTC Bus Stand", "Railway Station"), "Exit A for KSRTC and Railway", "ಕೆಎಸ್ಆರ್ಟಿಸಿ ಬಸ್ ನಿಲ್ದಾಣ ಮತ್ತು ರೈಲ್ವೆಗೆ ಎಕ್ಸಿಟ್ ಎ"),
            Exit("B", listOf("BMTC Bus Stand"), "Exit B for local buses", "ಸ್ಥಳೀಯ ಬಸ್ಸುಗಳಿಗಾಗಿ ಎಕ್ಸಿಟ್ ಬಿ")
        )),
        
        // Green Line
        Station("G1", "Mantri Square", "ಮಂತ್ರಿ ಸ್ಕ್ವೇರ್", listOf(MetroLine.GREEN)),
        Station("G2", "Chickpete", "ಚಿಕ್ಕಪೇಟೆ", listOf(MetroLine.GREEN)),
        Station("G3", "KR Market", "ಕೆಆರ್ ಮಾರುಕಟ್ಟೆ", listOf(MetroLine.GREEN)),
        Station("G4", "National College", "ನ್ಯಾಷನಲ್ ಕಾಲೇಜು", listOf(MetroLine.GREEN)),
        Station("G5", "Lalbagh", "ಲಾಲ್‌ಬಾಗ್", listOf(MetroLine.GREEN)),
        Station("G6", "Jayanagar", "ಜಯನಗರ", listOf(MetroLine.GREEN))
    )

    val connections = mapOf(
        "P1" to listOf("P2"),
        "P2" to listOf("P1", "P3"),
        "P3" to listOf("P2", "P4"),
        "P4" to listOf("P3", "P5"),
        "P5" to listOf("P4", "P6"),
        "P6" to listOf("P5", "M1"),
        "M1" to listOf("P6", "G1", "G2"),
        "G1" to listOf("M1"),
        "G2" to listOf("M1", "G3"),
        "G3" to listOf("G2", "G4"),
        "G4" to listOf("G3", "G5"),
        "G5" to listOf("G4", "G6"),
        "G6" to listOf("G5")
    )
}
