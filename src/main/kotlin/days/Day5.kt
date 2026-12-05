package days

import java.math.BigInteger

class Day5(inputVariant: String? = null) : Day(5, inputVariant) {

    override fun partOne(): Any {
        val operations = inputString.split(' ')
            .filter { it.isNotBlank() }
            .map { it.trim('[', ']') }

        val distinctResults = mutableSetOf<BigInteger>()
        for (firstOperation in operations) {
            val afterFirst = evaluateOperation(firstOperation, "0")
            distinctResults += afterFirst.toBigInteger()

            for (secondOperation in operations) {
                val afterSecond = evaluateOperation(secondOperation, afterFirst)
                distinctResults += afterSecond.toBigInteger()

                for (thirdOperation in operations) {
                    val afterThird = evaluateOperation(thirdOperation, afterSecond)
                    distinctResults += afterThird.toBigInteger()
                }
            }
        }

        return distinctResults.fold(BigInteger.ZERO, BigInteger::add).intValueExact()
    }

    private fun evaluateOperation(operation: String, operand: String): String {
        val result = when {
            operation == "oct" -> operand.toBigInteger().toString(8)
            operation == "bksp" -> operand.dropLast(1).ifEmpty { "0" }
            operation.startsWith("*") ->
                (operand.toBigInteger() * operation.drop(1).toBigInteger()).toString()
            operation.startsWith("/") ->
                (operand.toBigInteger() / operation.drop(1).toBigInteger()).toString()
            "->" in operation -> {
                val (from, to) = operation.split("->", limit = 2)
                operand.replace(from, to)
            }
            else -> if (operand == "0") operation else operand + operation
        }

        return if (result.toBigInteger() > BigInteger.valueOf(9999)) operand else result
    }

    override fun partTwo(): Any {
        val operations = inputString.split(' ')
            .filter { it.isNotBlank() }
            .map { it.trim('[', ']') }

        val pendingValues = ArrayDeque<String>()
        val visitedValues = mutableSetOf("0")
        val reachableValues = mutableSetOf(BigInteger.ZERO)
        pendingValues.addLast("0")
        val maximumValue = BigInteger.valueOf(9999)

        while (pendingValues.isNotEmpty()) {
            val currentValue = pendingValues.removeFirst()
            for (operation in operations) {
                val result = evaluateOperation(operation, currentValue).toBigInteger()
                if (result > maximumValue) continue

                val normalizedResult = result.toString()
                if (visitedValues.add(normalizedResult)) {
                    pendingValues.addLast(normalizedResult)
                    reachableValues.add(result)
                }
            }
        }

        return reachableValues.fold(BigInteger.ZERO, BigInteger::add).intValueExact()
    }
}
