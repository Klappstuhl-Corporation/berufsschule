package verzweigungen

interface Page {

    fun label(): String
    fun promptText(): String

    fun handleInput(text: String)

}