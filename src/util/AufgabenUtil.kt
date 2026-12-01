package util

object AufgabenUtil {

    fun validate(validation: Any?, errorMessage: String) {
        if (validation == null) {
            throw IllegalArgumentException(errorMessage)
        }
    }

}