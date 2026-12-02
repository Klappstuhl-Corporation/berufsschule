package verzweigungen

import util.AufgabenUtil

class CompareTwoNumbersPage(val main: Verzweigungen) : Page {

    override fun label(): String {
        return "Größte Nummer von 2 Zahlen"
    }

    override fun promptText(): String {
        return "Bitte gebe zwei Nummern an, mit einen Komma-seperiert."
    }

    override fun handleInput(text: String) {

        val numbers = text.split(",")

        val numberOne = numbers[0].toIntOrNull()
        val numberTwo = numbers[1].toIntOrNull()

        AufgabenUtil.validate(numberOne, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberTwo, "Bitte gebe nur gültige Nummern an.")

        if (numberOne == null || numberTwo == null) return

        if (numberOne == numberTwo) {
            println("Beide Nummern sind gleich groß.")
        }

        if (numberOne > numberTwo) {
            println("Die Nummer ${numberOne} ist größer als ${numberTwo}")
        } else {
            println("Die Nummer ${numberTwo} ist größer als ${numberOne}")
        }
    }

}