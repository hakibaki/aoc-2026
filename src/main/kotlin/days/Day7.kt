package days

import kotlin.math.abs
import kotlin.math.roundToInt

class Day7(inputVariant: String? = null) : Day(7, inputVariant) {

    private data class Point(val x: Int, val y: Int)

    private sealed interface LocationInstruction {
        data class Fixed(val point: Point) : LocationInstruction
        data class Relative(val dx: Int, val dy: Int, val reference: String) : LocationInstruction
        data class Between(val first: String, val second: String) : LocationInstruction
    }

    override fun partOne(): Any = resolveLocation("SHOVEL").let { it.x to it.y }

    override fun partTwo(): Any = resolveLocation("X").let { it.x to it.y }

    private fun resolveLocation(target: String): Point {
        val instructions = parseInstructions()
        val names = buildSet {
            for ((name, instruction) in instructions) {
                add(name)
                when (instruction) {
                    is LocationInstruction.Fixed -> Unit
                    is LocationInstruction.Relative -> add(instruction.reference)
                    is LocationInstruction.Between -> {
                        add(instruction.first)
                        add(instruction.second)
                    }
                }
            }
        }.toList()
        val variableIndex = names.withIndex().associate { (index, name) -> name to index }
        val xColumn = names.size
        val yColumn = names.size + 1
        val matrix = Array(instructions.size) { DoubleArray(names.size + 2) }

        fun addCoefficient(row: DoubleArray, name: String, coefficient: Double) {
            row[variableIndex.getValue(name)] += coefficient
        }

        for ((rowIndex, entry) in instructions.withIndex()) {
            val (name, instruction) = entry
            val row = matrix[rowIndex]
            when (instruction) {
                is LocationInstruction.Fixed -> {
                    addCoefficient(row, name, 1.0)
                    row[xColumn] = instruction.point.x.toDouble()
                    row[yColumn] = instruction.point.y.toDouble()
                }
                is LocationInstruction.Relative -> {
                    addCoefficient(row, name, 1.0)
                    addCoefficient(row, instruction.reference, -1.0)
                    row[xColumn] = instruction.dx.toDouble()
                    row[yColumn] = instruction.dy.toDouble()
                }
                is LocationInstruction.Between -> {
                    addCoefficient(row, name, 2.0)
                    addCoefficient(row, instruction.first, -1.0)
                    addCoefficient(row, instruction.second, -1.0)
                }
            }
        }

        val pivotRows = solveEquations(matrix, names.size)
        val targetColumn = variableIndex[target]
            ?: error("No location instruction or reference found for '$target'")
        val targetRow = pivotRows[targetColumn]
        require(targetRow >= 0) { "The equations do not uniquely determine '$target'" }

        for (column in names.indices) {
            if (pivotRows[column] < 0) {
                require(abs(matrix[targetRow][column]) < 1e-8) {
                    "The equations do not uniquely determine '$target'"
                }
            }
        }

        val x = matrix[targetRow][xColumn]
        val y = matrix[targetRow][yColumn]
        require(abs(x - x.roundToInt()) < 1e-7 && abs(y - y.roundToInt()) < 1e-7) {
            "Location '$target' does not have integer coordinates: ($x, $y)"
        }
        return Point(x.roundToInt(), y.roundToInt())
    }

    private fun solveEquations(matrix: Array<DoubleArray>, variableCount: Int): IntArray {
        val pivotRows = IntArray(variableCount) { -1 }
        var nextPivotRow = 0
        val augmentedColumnCount = variableCount + 2

        for (column in 0 until variableCount) {
            if (nextPivotRow >= matrix.size) break
            val pivotRow = (nextPivotRow until matrix.size)
                .maxByOrNull { abs(matrix[it][column]) } ?: break
            if (abs(matrix[pivotRow][column]) < 1e-10) continue

            val temp = matrix[nextPivotRow]
            matrix[nextPivotRow] = matrix[pivotRow]
            matrix[pivotRow] = temp

            val pivot = matrix[nextPivotRow][column]
            for (currentColumn in column until augmentedColumnCount) {
                matrix[nextPivotRow][currentColumn] /= pivot
            }

            for (row in matrix.indices) {
                if (row == nextPivotRow) continue
                val factor = matrix[row][column]
                if (abs(factor) < 1e-10) continue
                for (currentColumn in column until augmentedColumnCount) {
                    matrix[row][currentColumn] -= factor * matrix[nextPivotRow][currentColumn]
                }
            }

            pivotRows[column] = nextPivotRow
            nextPivotRow++
        }

        for (row in matrix) {
            val hasVariable = (0 until variableCount).any { abs(row[it]) >= 1e-8 }
            require(hasVariable || (abs(row[variableCount]) < 1e-7 && abs(row[variableCount + 1]) < 1e-7)) {
                "Location instructions contain inconsistent equations"
            }
        }

        return pivotRows
    }

    private fun parseInstructions(): List<Pair<String, LocationInstruction>> {
        val fixedPattern = Regex("([A-Z]+) is at ([+-]?\\d+),([+-]?\\d+)")
        val relativePattern = Regex("([A-Z]+) is ([+-]?\\d+),([+-]?\\d+) from ([A-Z]+)")
        val betweenPattern = Regex("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)")

        return inputList.filter { it.isNotBlank() }.map { line ->
            fixedPattern.matchEntire(line)?.let { match ->
                match.groupValues[1] to LocationInstruction.Fixed(
                    Point(match.groupValues[2].toInt(), match.groupValues[3].toInt())
                )
            } ?: relativePattern.matchEntire(line)?.let { match ->
                match.groupValues[1] to LocationInstruction.Relative(
                    match.groupValues[2].toInt(),
                    match.groupValues[3].toInt(),
                    match.groupValues[4]
                )
            } ?: betweenPattern.matchEntire(line)?.let { match ->
                match.groupValues[1] to LocationInstruction.Between(
                    match.groupValues[2], match.groupValues[3]
                )
            } ?: error("Invalid location instruction: '$line'")
        }
    }
}
