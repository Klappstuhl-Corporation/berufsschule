package verzweigungen

import util.AufgabenUtil

class CompareThreeNumbersPage(val main: Verzweigungen) : Page {

    override fun label(): String {
        return "Größte Nummer von 3 Zahlen"
    }

    override fun promptText(): String {
        return "Bitte gebe drei Nummern an, mit einen Komma-seperiert."
    }

    override fun handleInput(text: String) {

        val numbers = text.split(",")

        val numberOne = numbers[0].toIntOrNull()
        val numberTwo = numbers[1].toIntOrNull()
        val numberThree = numbers[2].toIntOrNull()

        AufgabenUtil.validate(numberOne, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberTwo, "Bitte gebe nur gültige Nummern an.")
        AufgabenUtil.validate(numberThree, "Bitte gebe nur gültige Nummern an.")
        
        if (numberOne == null || numberTwo == null || numberThree == null) return

        // wir dürfen noch keine schleifen hier nutzen :(

        if (numberOne == numberTwo && (numberThree == numberOne)) {
            println("Die Zahlen sind alle gleich...")
            return
        }

        if (numberOne > numberTwo) {
            if (numberThree < numberOne) {
                println("Die erste Nummer ${numberOne} ist am größten.")
            } else {
                println("Die dritte Nummer ${numberThree} ist am größten.")
            }
        } else {
            if (numberThree < numberTwo) {
                println("Die zweite Nummer ${numberTwo} ist am größten.")
            } else {
                println("Die dritte Nummer ${numberThree} ist am größten.")
            }
        }
    }

}