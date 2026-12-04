package verzweigungen

import model.Aufgabe
import java.util.*


class Verzweigungen : Aufgabe {

    val list = listOf<Page>(CompareTwoNumbersPage(this), CompareThreeNumbersPage(this), CompareFourNumbersPage(this))

    fun backToHome() {
        openedPage = null
        buildMenuText()
    }

    private var openedPage: Page? = null

    override fun start() {
        val scanner = Scanner(System.`in`)

        buildMenuText()

        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()

            handleInput(line)
        }
    }


    fun buildMenuText() {
        println("")
        for (page in list) {
            println("${list.indexOf(page) + 1}. ${page.label()}")
        }
        println("")
        println("Eingabe:")
    }

    fun handleInput(selection: String) {
        if (openedPage != null) {
            if (selection == "q") {
                backToHome()
                return
            }

            openedPage?.handleInput(selection)
        } else {
            println("\u001b[2J")
            System.out.flush()
            val pageNumber = selection.toInt() - 1
            val page = list[pageNumber]
            openedPage = page
            println(page.promptText())
        }
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Verzweigungen().start()
        }
    }

}