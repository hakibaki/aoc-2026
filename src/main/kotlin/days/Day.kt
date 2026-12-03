package days

import util.InputReader

abstract class Day(dayNumber: Int, inputVariant: String? = null) {

    // lazy delegate ensures the property gets computed only on first access
    protected val inputList: List<String> by lazy { InputReader.getInputAsList(dayNumber, inputVariant) }
    protected val inputString: String by lazy { InputReader.getInputAsString(dayNumber, inputVariant) }

    abstract fun partOne(): Any

    abstract fun partTwo(): Any
}
