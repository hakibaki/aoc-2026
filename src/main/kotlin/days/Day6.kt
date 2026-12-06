package days

class Day6(inputVariant: String? = null) : Day(6, inputVariant) {

    override fun partOne(): Any {
        val graph = buildGraph()
        if (graph.isEmpty()) return 0

        val eccentricities = graph.keys.associateWith { startNode ->
            val distances = mutableMapOf(startNode to 0)
            val queue = ArrayDeque<Int>()
            queue.addLast(startNode)

            while (queue.isNotEmpty()) {
                val node = queue.removeFirst()
                for (neighbor in graph.getValue(node)) {
                    if (neighbor !in distances) {
                        distances[neighbor] = distances.getValue(node) + 1
                        queue.addLast(neighbor)
                    }
                }
            }

            require(distances.size == graph.size) { "Cannot find one graph center: the graph is disconnected" }
            distances.values.maxOrNull() ?: 0
        }

        return eccentricities.minWithOrNull(
            compareBy<Map.Entry<Int, Int>> { it.value }.thenBy { it.key }
        )!!.key
    }

    private fun buildGraph(): Map<Int, Set<Int>> {
        val graph = mutableMapOf<Int, MutableSet<Int>>()

        for (line in inputList.filter { it.isNotBlank() }) {
            val (nodeText, neighborsText) = line.split("-", limit = 2)
            val node = nodeText.trim().toInt()
            graph.getOrPut(node) { mutableSetOf() }

            for (neighborText in neighborsText.split(',')) {
                val neighbor = neighborText.trim().toInt()
                graph.getOrPut(node) { mutableSetOf() }.add(neighbor)
                graph.getOrPut(neighbor) { mutableSetOf() }.add(node)
            }
        }

        return graph
    }

    override fun partTwo(): Any {
        return 0
    }
}
