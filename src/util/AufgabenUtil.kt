package util

object AufgabenUtil {

    fun validate(validation: Any?, errorMessage: String) {
        if (validation == null) {
            throw IllegalArgumentException(errorMessage)
        }
    }


    fun validate(validation: Boolean, errorMessage: String) {
        if (!validation) {
            throw IllegalStateException(errorMessage)
        }
    }

}