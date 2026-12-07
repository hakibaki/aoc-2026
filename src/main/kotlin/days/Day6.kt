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
        val graph = buildGraph()
        val targetNode = 2026
        val anchorCoordinates = mapOf(
            1 to (47 to 30),
            2 to (29 to 59),
            3 to (56 to 35)
        )
        require(targetNode in graph) { "Node $targetNode is missing from the graph" }

        val distancesFromAnchors = anchorCoordinates.keys.associateWith { anchor ->
            shortestDistances(graph, anchor)
        }
        val domains: MutableMap<Int, MutableSet<Pair<Int, Int>>> = graph.keys.associateWith { node ->
            val distances = anchorCoordinates.keys.associateWith { anchor ->
                distancesFromAnchors.getValue(anchor)[node]
                    ?: error("Node $node is unreachable from anchor $anchor")
            }
            coordinatesMatchingAnchorDistances(anchorCoordinates, distances)
                .toMutableSet()
        }.toMutableMap()

        anchorCoordinates.forEach { (node, coordinate) -> domains[node] = mutableSetOf(coordinate) }
        require(domains.values.all { it.isNotEmpty() }) {
            "Graph distances are inconsistent with a square grid embedding"
        }

        var changed: Boolean
        do {
            changed = false
            val fixedCoordinates = domains.filterValues { it.size == 1 }
                .mapValues { it.value.single() }

            for (node in graph.keys) {
                val neighbors = graph.getValue(node)
                val domain = domains.getValue(node)
                val removed = domain.removeAll { coordinate ->
                    val lacksNeighborSupport = neighbors.any { neighbor ->
                        domains.getValue(neighbor).none { neighborCoordinate ->
                            manhattanDistance(coordinate, neighborCoordinate) == 1
                        }
                    }
                    val conflictsWithFixedNode = fixedCoordinates.any { (fixedNode, fixedCoordinate) ->
                        fixedNode != node && (
                            coordinate == fixedCoordinate ||
                                (fixedNode !in neighbors && manhattanDistance(coordinate, fixedCoordinate) == 1)
                            )
                    }
                    lacksNeighborSupport || conflictsWithFixedNode
                }
                if (removed) changed = true
                require(domain.isNotEmpty()) { "Could not embed node $node in the orthogonal grid" }
            }
        } while (changed)

        val targetCoordinates = domains.getValue(targetNode)
        require(targetCoordinates.size == 1) {
            "Expected one coordinate for node $targetNode, found $targetCoordinates"
        }
        return targetCoordinates.single()
    }

    private fun shortestDistances(graph: Map<Int, Set<Int>>, startNode: Int): Map<Int, Int> {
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

        return distances
    }

    private fun coordinatesMatchingAnchorDistances(
        anchorCoordinates: Map<Int, Pair<Int, Int>>,
        distances: Map<Int, Int>
    ): Set<Pair<Int, Int>> {
        val (anchorX, anchorY) = anchorCoordinates.getValue(1)
        val distanceFromFirstAnchor = distances.getValue(1)

        return buildSet {
            for (dx in -distanceFromFirstAnchor..distanceFromFirstAnchor) {
                val remainingDistance = distanceFromFirstAnchor - kotlin.math.abs(dx)
                val verticalOffsets = if (remainingDistance == 0) {
                    listOf(0)
                } else {
                    listOf(-remainingDistance, remainingDistance)
                }

                for (dy in verticalOffsets) {
                    val coordinate = (anchorX + dx) to (anchorY + dy)
                    val matchesAnchors = anchorCoordinates.all { (anchor, anchorCoordinate) ->
                        manhattanDistance(coordinate, anchorCoordinate) == distances.getValue(anchor)
                    }
                    if (matchesAnchors) add(coordinate)
                }
            }
        }
    }

    private fun manhattanDistance(first: Pair<Int, Int>, second: Pair<Int, Int>): Int =
        kotlin.math.abs(first.first - second.first) + kotlin.math.abs(first.second - second.second)
}
