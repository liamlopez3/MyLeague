package es.uva.inf5g.psm.myleague

private val colorTranslations = mapOf(
    "white" to "Blanco",
    "black" to "Negro",
    "red" to "Rojo",
    "blue" to "Azul",
    "navy blue" to "Azul marino",
    "navy" to "Azul marino",
    "sky blue" to "Celeste",
    "light blue" to "Celeste",
    "royal blue" to "Azul real",
    "dark blue" to "Azul oscuro",
    "yellow" to "Amarillo",
    "green" to "Verde",
    "purple" to "Morado",
    "violet" to "Violeta",
    "claret" to "Granate",
    "maroon" to "Granate",
    "burgundy" to "Burdeos",
    "orange" to "Naranja",
    "gold" to "Dorado",
    "amber" to "Ámbar",
    "silver" to "Plateado",
    "grey" to "Gris",
    "gray" to "Gris",
    "pink" to "Rosa",
    "brown" to "Marrón"
)

private val positionTranslations = mapOf(
    "goalkeeper" to "Portero",
    "defence" to "Defensa",
    "midfield" to "Centrocampista",
    "offence" to "Delantero"
)

fun translateColors(colors: String): String {
    return colors
        .split("/")
        .joinToString(" / ") { color ->
            val clean = color.trim()
            colorTranslations[clean.lowercase()] ?: clean
        }
}

fun translatePositions(position: String): String {
    return position
        .split("/")
        .joinToString(" / ") { position ->
            val clean = position.trim()
            positionTranslations[clean.lowercase()] ?: clean
        }
}