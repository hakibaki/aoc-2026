package days

class Day9(inputVariant: String? = null) : Day(9, inputVariant) {

    private val grid: Array<CharArray> = inputList.map { it.toCharArray() }.toTypedArray()

    override fun partOne(): Any {
        val currentGrid = grid.map { it.copyOf() }.toTypedArray()
        printGrid(currentGrid)
        var anythingFixed = false
        do {
            anythingFixed = false
            currentGrid.forEachIndexed { rowIndex, row ->
                row.forEachIndexed { columnIndex, trace ->
                    if (trace == '.') {

                        //trace can connect exactly two neighbor cells, there can be no ambiguity,
                        //if yes, put appropriate trace symbol and set anythingFixed to true
                        val obstacleTop =
                            (rowIndex - 1 < 0 || currentGrid[rowIndex - 1][columnIndex] == '#')
                        val obstacleBottom =
                            (rowIndex + 1 >= currentGrid.size || currentGrid[rowIndex + 1][columnIndex] == '#')
                        val obstacleLeft =
                            (columnIndex - 1 < 0 || currentGrid[rowIndex][columnIndex - 1] == '#')
                        val obstacleRight =
                            (columnIndex + 1 >= row.size || currentGrid[rowIndex][columnIndex + 1] == '#')
                        val top = if (obstacleTop) '#' else currentGrid[rowIndex - 1][columnIndex]
                        val bottom =
                            if (obstacleBottom) '#' else currentGrid[rowIndex + 1][columnIndex]
                        val left = if (obstacleLeft) '#' else currentGrid[rowIndex][columnIndex - 1]
                        val right =
                            if (obstacleRight) '#' else currentGrid[rowIndex][columnIndex + 1]

                        val connectableFromTop = setOf('.', '|', 'L', 'J')
                        val connectableFromBottom = setOf('.', '|', 'F', '7')
                        val connectableFromRight = setOf('.', '-', 'L', 'F')
                        val connectableFromLeft = setOf('.', '-', 'J', '7')

                        val notConnectableFromBottom = setOf('#', 'L', 'J', '-')
                        val notConnectableFromTop = setOf('#', 'F', '7', '-')
                        val notConnectableFromLeft = setOf('#', 'L', 'F', '|')
                        val notConnectableFromRight = setOf('#', '7', 'J', '|')

                        //at any point we have at most 6 options
                        //connect left and right (-)
                        if ((connectableFromLeft.contains(right) && right != '.'
                            && connectableFromRight.contains(left) && left != '.') ||
                            (notConnectableFromTop.contains(bottom)
                                    && notConnectableFromBottom.contains(top)
                                    && connectableFromLeft.contains(right)
                                    && connectableFromRight.contains(left))
                        ) {
                            currentGrid[rowIndex][columnIndex] = '-'
                            anythingFixed = true
                        }
                        //connect top and bottom (|)
                        if ((connectableFromTop.contains(bottom) && bottom != '.'
                            && connectableFromBottom.contains(top) && top != '.') ||
                            (notConnectableFromRight.contains(left)
                                    && notConnectableFromLeft.contains(right)
                                    && connectableFromTop.contains(bottom)
                                    && connectableFromBottom.contains(top))
                        ) {
                            currentGrid[rowIndex][columnIndex] = '|'
                            anythingFixed = true
                        }
                        //connect top and right (L)
                        if ((connectableFromLeft.contains(right) && right != '.'
                                    && connectableFromBottom.contains(top) && top != '.') ||
                            (notConnectableFromTop.contains(bottom)
                                    && notConnectableFromRight.contains(left)
                                    && connectableFromLeft.contains(right)
                                    && connectableFromBottom.contains(top))
                        ) {
                            currentGrid[rowIndex][columnIndex] = 'L'
                            anythingFixed = true
                        }
                        //connect top and left (J)
                        if ((connectableFromRight.contains(left) && left != '.'
                                    && connectableFromBottom.contains(top) && top != '.') ||
                            (notConnectableFromTop.contains(bottom)
                            && notConnectableFromLeft.contains(right)
                            && connectableFromRight.contains(left)
                            && connectableFromBottom.contains(top))
                        ) {
                            currentGrid[rowIndex][columnIndex] = 'J'
                            anythingFixed = true
                        }
                        //connect bottom and right (F)
                        if ((connectableFromTop.contains(bottom) && bottom != '.'
                                    && connectableFromLeft.contains(right) && right != '.') ||
                            (notConnectableFromRight.contains(left)
                            && notConnectableFromBottom.contains(top)
                            && connectableFromTop.contains(bottom)
                            && connectableFromLeft.contains(right))
                        ) {
                            currentGrid[rowIndex][columnIndex] = 'F'
                            anythingFixed = true
                        }
                        //connect bottom and left (7)
                        if ((connectableFromRight.contains(left) && left != '.'
                                    && connectableFromTop.contains(bottom) && bottom != '.') ||
                            (notConnectableFromBottom.contains(top)
                            && notConnectableFromLeft.contains(right)
                            && connectableFromRight.contains(left)
                            && connectableFromTop.contains(bottom))
                        ) {
                            currentGrid[rowIndex][columnIndex] = '7'
                            anythingFixed = true
                        }

                    }
                }
            }

        } while (anythingFixed)

        printGrid(currentGrid)

        return calculatePrintTime(currentGrid)
    }

    private fun printGrid(grid: Array<CharArray>) {
        grid.forEach { row ->
            row.forEach { character -> print(character) }
            println()
        }
        println()
    }

    private fun calculatePrintTime(grid: Array<CharArray>): Long {
        val basePrintTimes = mapOf(
            '|' to 2L,
            '-' to 3L,
            'F' to 5L,
            '7' to 7L,
            'L' to 11L,
            'J' to 13L
        )

        return grid.withIndex().sumOf { (rowIndex, row) ->
            row.withIndex().sumOf { (columnIndex, trace) ->
                val basePrintTime = basePrintTimes[trace] ?: 0L
                val positionFactor = 1L + rowIndex + 1000L * columnIndex
                basePrintTime * positionFactor
            }
        }
    }

    override fun partTwo(): Any {
        return 0
    }
}
