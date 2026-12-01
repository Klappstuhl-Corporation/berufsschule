import model.Aufgabe
import java.util.*

/**
 * Wir berechnen hier den Durchschnitt von 4 angegebenen Zahlen. ((1 + 2 + 3 + 4) / 4)
 */
class Aufgabe4 : Aufgabe {

    private val list: ArrayList<Float> = ArrayList<Float>()

    override fun start() {
        val scanner = Scanner(System.`in`)

        println("Bitte gebe 4 einzelne Zahlen an:")

        while (list.size <= 3) {
            val line = scanner.nextLine()

            val floatVal = line.toFloatOrNull() ?: throw IllegalArgumentException("Bitte gebe eine gültige Zahl ein.")
            list.add(floatVal)
        }

        var result = 0F

        list.forEach { number ->
            result += number
        }

        result /= 4
        println("Der Durschnitt der 4 angegebenen Zahlen ist: ${result}")
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Aufgabe4().start()
        }
    }


}