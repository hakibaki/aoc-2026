package days

import kotlin.math.max

class Day3(inputVariant: String? = null) : Day(3, inputVariant) {

    override fun partOne(): Any {
        val grid: Array<CharArray> = inputList.map(String::toCharArray).toTypedArray()

        var totalSquares = 0
        for (rowIndex in grid.indices) {
            for (columnIndex in grid[rowIndex].indices) {
                val character = grid[rowIndex][columnIndex]
                if (character == '#') {
                    //find possible squares for this as starting point
                    for (squareSize in 1..< maxSquareSize(rowIndex, columnIndex, grid.size)) {
                        if (grid[rowIndex][columnIndex + squareSize] == '#' &&
                            grid[rowIndex + squareSize][columnIndex] == '#' &&
                            grid[rowIndex + squareSize][columnIndex + squareSize] == '#')
                            totalSquares++
                    }
                }
            }
        }

        return totalSquares
    }

    private fun maxSquareSize(rowIndex: Int, columnIndex: Int, gridSize: Int): Int {
         return gridSize - max(rowIndex, columnIndex)
    }


    override fun partTwo(): Any {
        val grid: Array<CharArray> = inputList.map(String::toCharArray).toTypedArray()

        var totalSquares = 0
        for (rowIndex in grid.indices) {
            for (columnIndex in grid[rowIndex].indices) {
                val character = grid[rowIndex][columnIndex]
                if (character == '#') {
                    //find possible standard squares for this as starting point
                    for (squareSize in 1..< maxSquareSize(rowIndex, columnIndex, grid.size)) {
                        if (grid[rowIndex][columnIndex + squareSize] == '#' &&
                            grid[rowIndex + squareSize][columnIndex] == '#' &&
                            grid[rowIndex + squareSize][columnIndex + squareSize] == '#')
                            totalSquares++

                        //TODO: find possible rotated squares

                    }
                }
            }
        }

        return totalSquares
    }
}
