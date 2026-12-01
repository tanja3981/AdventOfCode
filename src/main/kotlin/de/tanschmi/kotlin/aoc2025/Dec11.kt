package de.tanschmi.kotlin.aoc2025

class Dec11 {

    fun step1(input: List<String>): Int {

        val graph = createGraph(input)
        val paths = findPaths(graph,  "you", "out")

        return paths.size
    }


    fun createGraph(lines: List<String>): Map<String, List<String>> =
        lines.associate { line ->
            val (node, targets) = line.split(":")

            node.trim() to targets.trim().split(Regex("\\s+"))
        }

    fun findPaths(
        graph: Map<String, List<String>>,
        start: String ,
        destination: String
    ): List<List<String>> {
        val paths = mutableListOf<List<String>>()

        fun visit(node: String, path: List<String>) {
            if (node == destination) {
                paths.add(path)
                return
            }

            for (next in graph[node].orEmpty()) {
                if (next !in path) {
                    visit(next, path + next)
                }
            }
        }

        visit(start, listOf(start))
        return paths
    }

    fun step2(lines: List<String>, requiredNodes: List<String>): Long {
        val graph = createGraph(lines)
        val memo = mutableMapOf<Pair<String, Set<String>>, Long>()
        val active = mutableSetOf<Pair<String, Set<String>>>()

        fun countPaths(node: String, visitedRequired: Set<String>): Long {
            val currentRequired = if (node in requiredNodes) {
                visitedRequired + node
            } else {
                visitedRequired
            }
            if (node == "out") {
                return if (currentRequired.containsAll(requiredNodes)) 1L else 0L
            }

            val state = node to currentRequired
            memo[state]?.let { return it }
            check(active.add(state)) { "Cycle detected while counting paths at node '$node'" }

            val count = try {
                graph[node].orEmpty().fold(0L) { total, next ->
                    Math.addExact(total, countPaths(next, currentRequired))
                }
            } finally {
                active.remove(state)
            }

            memo[state] = count
            return count
        }

        return countPaths("svr", emptySet())
    }

    fun filterPaths(
        allPaths: List<List<String>>,
        nodes: List<String>
    ): List<List<String>> {
        val result = mutableListOf<List<String>>()
        for(path in allPaths) {
            if (nodes.all { it in path }) {
                result.add(path)
            }
        }
        return result
    }

}