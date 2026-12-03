package days

class Day1(inputVariant: String? = null) : Day(1, inputVariant) {

    override fun partOne(): Any {
        val map = loadQuantitiesMap()
        return map.entries.sortedByDescending {
            entry -> entry.value
        }.subList(0,3).map {
            entry -> entry.key
        }.reduce {
            acc, i -> acc * i
        }
    }

    private fun loadQuantitiesMap(): HashMap<Int, Int> {
        val map = HashMap<Int, Int>()
        for (element in inputList) {
            map[element.toInt()] = map.getOrDefault(element.toInt(), 0) + 1
        }
        return map
    }

    override fun partTwo(): Any {
        val map = loadQuantitiesMap()
        return map.entries.sortedBy {
                entry -> entry.value
        }.subList(0,3).map {
                entry -> entry.key
        }.reduce {
                acc, i -> acc * i
        }
    }
}
