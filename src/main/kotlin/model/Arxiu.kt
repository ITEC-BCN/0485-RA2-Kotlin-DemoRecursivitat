package model

import java.time.LocalDate

data class Arxiu(
    var nomArxiu: String,
    var extensio: ExtensioFitxer,
    var ruta: String,
    var dataCreacio: LocalDate,
    var pes: Int,
    var arxiusFills: MutableList<Arxiu> = mutableListOf()
)
