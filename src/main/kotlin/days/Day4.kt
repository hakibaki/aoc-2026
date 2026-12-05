package days

class Day4(inputVariant: String? = null) : Day(4, inputVariant) {

    override fun partOne(): Any {
        return inputList.map { barcode -> findSmallestPossibleInstruction(barcode) }.reduce { acc, i -> acc + i }
    }

    private fun findSmallestPossibleInstruction(barcode: String) : Int {
        /**
         * red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
         */
        val numberOfUniqueCharacters = barcode.filter { it != '?' }.toSet().size
        if(numberOfUniqueCharacters <= 1 ) return 1
        for (instructionLength in numberOfUniqueCharacters..barcode.length) {
            var instructionIsPossible = true

            for (offset in 0 until instructionLength) {
                var expectedCharacter: Char? = null
                for (index in offset until barcode.length step instructionLength) {
                    val character = barcode[index]
                    if (character == '?') continue

                    if (expectedCharacter == null) {
                        expectedCharacter = character
                    } else if (character != expectedCharacter) {
                        instructionIsPossible = false
                        break
                    }
                }

                if (!instructionIsPossible) break
            }

            if (instructionIsPossible) return instructionLength
        }
        return barcode.length
    }

    override fun partTwo(): Any {
        val barcode = inputList.reduce { acc, string -> acc + string  }
        println("barcode: $barcode")
        return findSmallestPossibleInstruction(barcode)
    }

}