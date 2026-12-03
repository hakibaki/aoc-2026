package days

class Day2(inputVariant: String? = null) : Day(2, inputVariant) {

    override fun partOne(): Any {
        val distanceMap = createDistanceMap()

        return ("r$inputString").windowed(2,1).map {
            pair -> distanceMap.getOrDefault(pair,0)
        }.reduce {
            acc, i -> acc + i
        }
    }

    private fun createDistanceMap(): HashMap<String, Int> {
        val distanceMap = HashMap<String, Int>()
        distanceMap["rr"] = 6
        distanceMap["ro"] = 1
        distanceMap["ry"] = 2
        distanceMap["rg"] = 3
        distanceMap["rb"] = 4
        distanceMap["rv"] = 5

        distanceMap["oo"] = 6
        distanceMap["oy"] = 1
        distanceMap["og"] = 2
        distanceMap["ob"] = 3
        distanceMap["ov"] = 4
        distanceMap["or"] = 5

        distanceMap["yy"] = 6
        distanceMap["yg"] = 1
        distanceMap["yb"] = 2
        distanceMap["yv"] = 3
        distanceMap["yr"] = 4
        distanceMap["yo"] = 5

        distanceMap["gg"] = 6
        distanceMap["gb"] = 1
        distanceMap["gv"] = 2
        distanceMap["gr"] = 3
        distanceMap["go"] = 4
        distanceMap["gy"] = 5

        distanceMap["bb"] = 6
        distanceMap["bv"] = 1
        distanceMap["br"] = 2
        distanceMap["bo"] = 3
        distanceMap["by"] = 4
        distanceMap["bg"] = 5

        distanceMap["vv"] = 6
        distanceMap["vr"] = 1
        distanceMap["vo"] = 2
        distanceMap["vy"] = 3
        distanceMap["vg"] = 4
        distanceMap["vb"] = 5
        return distanceMap
    }

    override fun partTwo(): Any {
        val distanceMap = createDistanceMap()
        //val pattern = "roygbv"
        val occurrencesMap = mutableMapOf<Char, Int>()
        for (c in inputString) {
            occurrencesMap.putIfAbsent(c, 0)
            occurrencesMap[c] = occurrencesMap[c]!! + 1
        }

        var modifiedInput = "r"
        modifiedInput += "r".repeat(occurrencesMap.getOrDefault('r', 0))
        modifiedInput += "v".repeat(occurrencesMap.getOrDefault('v', 0))
        modifiedInput += "b".repeat(occurrencesMap.getOrDefault('b', 0))
        modifiedInput += "g".repeat(occurrencesMap.getOrDefault('g', 0))
        modifiedInput += "y".repeat(occurrencesMap.getOrDefault('y', 0))
        modifiedInput += "o".repeat(occurrencesMap.getOrDefault('o', 0))

        return modifiedInput.windowed(2,1).map {
                pair -> distanceMap.getOrDefault(pair,0)
        }.reduce {
                acc, i -> acc + i
        }
    }
}
