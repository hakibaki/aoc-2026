package days

class Day8(inputVariant: String? = null) : Day(8, inputVariant) {

    private data class InputData(
        val seed: String,
        val passwordStart: Int,
        val passwordLength: Int
    )

    private fun parseInput(): InputData {
        val seed = inputList.first { it.startsWith("Seed:") }.substringAfter(":").trim()
        val passwordStart = inputList.first { it.startsWith("Password start:") }.substringAfter(":").trim().toInt()
        val passwordLength = inputList.first { it.startsWith("Password length:") }.substringAfter(":").trim().toInt()

        return InputData(seed, passwordStart, passwordLength)
    }

    override fun partOne(): Any {
        val (seed, passwordStart, passwordLength) = parseInput()
        println("seed: $seed, password start: $passwordStart, passwordLength: $passwordLength")
        var encodedPassword = seed
        var extensionLength = 1
        while(encodedPassword.length < passwordStart + passwordLength) {
            encodedPassword += encodedPassword.substring(extensionLength - 1, extensionLength - 1 + extensionLength).reversed()
            extensionLength++
        }
        return encodedPassword.substring(passwordStart - 1, passwordStart - 1 + passwordLength)
    }

    private fun charAt(seed: String, index: Long): Char {
        var currentIndex = index
        var extensionLength = 1L
        var currentPasswordLength = seed.length.toLong()

        while (currentPasswordLength <= currentIndex) {
            currentPasswordLength += extensionLength
            extensionLength++
        }

        extensionLength--
        while (extensionLength > 0) {
            val previousLength = currentPasswordLength - extensionLength
            if (currentIndex >= previousLength) {
                currentIndex = 2 * extensionLength - 2 - (currentIndex - previousLength)
            }
            currentPasswordLength = previousLength
            extensionLength--
        }

        return seed[currentIndex.toInt()]
    }

    override fun partTwo(): Any {
        val (seed, passwordStart, passwordLength) = parseInput()
        val passwordStartOffset = 100_000_000_000_000L
        val firstPasswordIndex = passwordStart.toLong() - 1 + passwordStartOffset

        return buildString(passwordLength) {
            repeat(passwordLength) { offset ->
                append(charAt(seed, firstPasswordIndex + offset))
            }
        }
    }
}
