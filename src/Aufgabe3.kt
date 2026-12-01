import model.Aufgabe
import util.AufgabenUtil
import java.util.*
import kotlin.math.sqrt

/**
 * Wir berechnen den Flächeninhalt, Umfang und Diagonale von einen A und B Punkt.
 */
class Aufgabe3 : Aufgabe {

    enum class Step {
        A,
        B
    }

    private var a: Double? = null
    private var b: Double? = null

    private var currentStep: Step = Step.A

    fun triggerNextStep(newStep: Step) {
        currentStep = newStep
        sendPromptText()
    }

    override fun start() {
        val scanner = Scanner(System.`in`)

        sendPromptText()

        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()

            when (currentStep) {
                Step.A -> {
                    val aVal = line.toDoubleOrNull()
                    AufgabenUtil.validate(aVal, "Bitte gebe einen korrekten Wert an.")
                    a = aVal
                    triggerNextStep(Step.B)
                }

                Step.B -> {
                    val bVal = line.toDoubleOrNull()
                    AufgabenUtil.validate(bVal, "Bitte gebe einen korrekten Wert an.")
                    b = bVal

                    val finalA = a
                    val finalB = b

                    if (finalA != null && finalB != null) {
                        val content = finalA * finalB
                        val bound = 2 * (finalA + finalB)
                        // quadratwurzel berechnen von x
                        val diagonals = sqrt(finalA * finalA + finalB * finalB)

                        println("Berechnung is durch")
                        println("Der Flächeninhalt ist: ${content}")
                        println("Der Umfang ist: ${bound}")
                        println("Die Diagonale sind: ${diagonals}")
                    }
                }
            }
        }
    }

    fun sendPromptText() {
        when (currentStep) {
            Step.A -> {
                println("Bitte gebe A an.")
            }

            Step.B -> {
                println("Bitte gebe B an.")
            }
        }
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Aufgabe3().start()
        }
    }

}