import java.util.*

class Aufgabe1 {
    var fullNumber: Int? = null
    var commaNumber: Float? = null
    var stringInput: String? = null

    enum class Step {
        INT,
        FLOAT,
        STRING;
    }


    var currentStep: Step = Step.INT

    fun start() {
        val scanner = Scanner(System.`in`)

        println(promptText())

        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()

            when (currentStep) {
                Step.INT -> {
                    val intVal = line.toIntOrNull()
                    handleError(intVal, "Fehler: Die Zahl die du eingegeben hast, ist kein Integer.")
                    fullNumber = intVal
                    triggerNextStep(Step.FLOAT)
                }

                Step.FLOAT -> {
                    val floatVal = line.toFloatOrNull()
                    handleError(floatVal, "Fehler: Die Zahl die du eingeben hast, ist keine Kommazahl.")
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

    fun handleError(validation: Any?, message: String) {
        if (validation == null) {
            throw IllegalArgumentException(message)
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
