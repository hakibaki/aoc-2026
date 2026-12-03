package util

import java.io.File

object InputReader {

    fun getInputAsString(day: Int, variant: String? = null): String {
        return fromResources(day, variant).readText()
    }

    fun getInputAsList(day: Int, variant: String? = null): List<String> {
        return fromResources(day, variant).readLines()
    }

    private fun fromResources(day: Int, variant: String?): File {
        val variantSuffix = variant?.let { "_$it" }.orEmpty()
        val resourceName = "input_day_$day$variantSuffix.txt"
        val resourceUrl = requireNotNull(javaClass.classLoader.getResource(resourceName)) {
            "Input resource '$resourceName' was not found"
        }
        return File(resourceUrl.toURI())
    }
}
