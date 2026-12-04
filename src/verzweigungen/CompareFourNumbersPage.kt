package verzweigungen

import util.AufgabenUtil

class CompareFourNumbersPage(val main: Verzweigungen) : Page {

    override fun label(): String {
        return "Größte Nummer von 4 Zahlen"
    }

    override fun promptText(): String {
        return "Bitte gebe vier Nummern an, mit einen Komma-seperiert."
    }

    override fun handleInput(text: String) {
        val numbers = text.split(",")

        val numberOne = numbers[0].toIntOrNull()
        val numberTwo = numbers[1].toIntOrNull()
        val numberThree = numbers[2].toIntOrNull()
        val numberFour = numbers[3].toIntOrNull()

        AufgabenUtil.validate(numberOne, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberTwo, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberThree, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberFour, "Bitte gebe nur gültige Nummern an.")

        if (numberOne == null || numberTwo == null || numberThree == null || numberFour == null) return

        if (numberOne == numberTwo && numberThree == numberFour) {
            println("Alle Zahlen sind gleich.")
            return
        }

        println(
            "Die kleinste Nummer ist ${
                numberOne.coerceAtMost(numberTwo).coerceAtMost(numberThree.coerceAtMost(numberFour))
            }"
        )

    }


}