import model.Aufgabe
import util.AufgabenUtil
import java.util.*

/**
 * Wir geben eine ganze Nummer, Kommarnummer und einen String an und geben diese aus.
 */
class Aufgabe1 : Aufgabe {
    var fullNumber: Int? = null
    var commaNumber: Float? = null
    var stringInput: String? = null

    enum class Step {
        INT,
        FLOAT,
        STRING;
    }

    var currentStep: Step = Step.INT

    override fun start() {
        val scanner = Scanner(System.`in`)

        println(promptText())

        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()

            when (currentStep) {
                Step.INT -> {
                    val intVal = line.toIntOrNull()
                    AufgabenUtil.validate(intVal, "Fehler: Die Zahl die du eingegeben hast, ist kein Integer.")
                    fullNumber = intVal
                    triggerNextStep(Step.FLOAT)
                }

                Step.FLOAT -> {
                    val floatVal = line.toFloatOrNull()
                    AufgabenUtil.validate(floatVal, "Fehler: Die Zahl die du eingeben hast, ist keine Kommazahl.")
                    commaNumber = floatVal
                    triggerNextStep(Step.STRING)
                }

                Step.STRING -> {
                    stringInput = line
                    println("Eingabe beendet!")
                    println("Ergebnisse:")
                    println("Volle Nummer: ${fullNumber}")
                    println("Kommanummer: ${commaNumber}")
                    println("String-Eingabe: ${stringInput}")
                    break
                }
            }
        }
    }

    fun triggerNextStep(newStep: Step) {
        currentStep = newStep
        println(promptText())
    }


    fun promptText(): String {
        return when (currentStep) {
            Step.INT -> {
                "Bitte gebe eine Ganzzahl ein."
            }

            Step.FLOAT -> {
                "Bitte gebe eine Kommazahl ein."
            }

            Step.STRING -> {
                "Bitte gebe einen String an."
            }
        }
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Aufgabe1().start()
        }
    }
}
