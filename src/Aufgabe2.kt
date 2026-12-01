import model.Aufgabe
import util.AufgabenUtil
import java.util.*

/**
 * Wir geben eine Liter Anzahl und einen Preis Pro Liter an, und rechnen dann das Ergebnis.
 */
class Aufgabe2 : Aufgabe {

    var currentStep: Step = Step.LITER

    var liter: Float? = null
    var pricePerLiter: Float? = null

    override fun start() {
        val scanner = Scanner(System.`in`)

        println(promptText())

        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()

            when (currentStep) {
                Step.LITER -> {
                    val literVal = line.toFloatOrNull()
                    AufgabenUtil.validate(literVal, "Bitte gebe einen korrekten Wert an.")
                    liter = literVal
                    triggerNextStep(Step.PRICE)
                }

                Step.PRICE -> {
                    val priceVal = line.toFloatOrNull()
                    AufgabenUtil.validate(priceVal, "Bitte gebe einen korrekten Wert an.")
                    pricePerLiter = priceVal

                    val l = liter
                    val p = pricePerLiter

                    if (l != null && p != null) {
                        val result = l.times(p)
                        println("Du bezahlst: ${result}")
                    }
                }
            }
        }
    }

    fun promptText(): String {
        return when (currentStep) {
            Step.LITER -> {
                "Bitte gebe die Liter Anzahl an."
            }

            Step.PRICE -> {
                "Gebe nun den Preis pro Liter an."
            }
        }
    }

    fun triggerNextStep(newStep: Step) {
        currentStep = newStep
        println(promptText())
    }

    enum class Step {
        LITER,
        PRICE;
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Aufgabe2().start()
        }
    }
}