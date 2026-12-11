import model.Arxiu
import model.ExtensioFitxer
import java.time.LocalDate

fun main(){
    var sistemaFitxers: Arxiu

    sistemaFitxers = generarSistemaFixers()

}

fun generarSistemaFixers(): Arxiu {
    var sistemaFitxers: Arxiu

    sistemaFitxers = Arxiu("patata", ExtensioFitxer.DIRECTORI,"/home",LocalDate.now(), 48,
                    mutableListOf(Arxiu("lukas", ExtensioFitxer.TXT,"/home/patata", LocalDate.now().minusDays(1), 2),
                                            Arxiu("omar", ExtensioFitxer.DIRECTORI,"/home/patata", LocalDate.now().minusDays(1), 2),
                                                Arxiu("david", ExtensioFitxer.CSS,"/home/patata/omar", LocalDate.now().minusDays(2), 52)
                                                )
                                            )

    return sistemaFitxers
}
