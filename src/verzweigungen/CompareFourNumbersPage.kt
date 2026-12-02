package verzweigungen

class CompareFourNumbersPage(val main: Verzweigungen) : Page {

    override fun label(): String {
        return "Größte Nummer von 4 Zahlen"
    }

    override fun promptText(): String {
        return "Bitte gebe vier Nummern an, mit einen Komma-seperiert."
    }

    override fun handleInput(text: String) {
        TODO("Not yet implemented")
    }


}