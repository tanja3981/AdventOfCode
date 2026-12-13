package de.tanschmi.kotlin.aoc2026

import kotlin.math.sqrt

class Dec06 {
    val coords: MutableMap<Int, MutableSet<Int>> = mutableMapOf<Int, MutableSet<Int>>()

    fun step1(input: List<String>): Int {


        parseInput(input)
        // traceCoords()

        val r = baueErsteZeile()
        return r
    }

    fun step2(input: List<String>): Pair<Int, Int> {
        return step2(input, 47 to 30, 29 to 59, 56 to 35)
    }

    fun step2(
        input: List<String>,
        target1: Pair<Int, Int>,
        target2: Pair<Int, Int>,
        target3: Pair<Int, Int>,
        targetId: Int = 2026,
    ): Pair<Int, Int> {
        parseInput(input)
        val sideLength = kotlin.math.sqrt(coords.size.toDouble()).toInt()

        val corners = coords.filterValues { it.size == 2 }.keys
        val transformations: List<(Int, Int) -> Pair<Int, Int>> = listOf(
            { x, y -> x to y },
            { x, y -> y to x },
            { x, y -> -x to y },
            { x, y -> x to -y },
            { x, y -> -x to -y },
            { x, y -> y to -x },
            { x, y -> -y to x },
            { x, y -> -y to -x },
        )
        for (corner in corners) {
            val fromCorner = bfs(corner)
            val adjacentCorners = corners.filter { it != corner && fromCorner[it] == sideLength - 1 }

            if (adjacentCorners.size != 2) continue

            for (axisX in adjacentCorners) {
                val axisY = adjacentCorners.first { it != axisX }
                val fromAxisX = bfs(axisX)
                val fromAxisY = bfs(axisY)
                val local = coords.keys.associateWith { id ->
                    val x = (fromCorner[id]!! + fromAxisX[id]!! - (sideLength - 1)) / 2
                    val y = (fromCorner[id]!! + fromAxisY[id]!! - (sideLength - 1)) / 2
                    x to y
                }

                for (transform in transformations) {
                    val position1 = local.getValue(1)
                    val oriented1 = transform(position1.first, position1.second)
                    val offsetX = target1.first - oriented1.first
                    val offsetY = target1.second - oriented1.second

                    val matches = listOf(1, 2, 3).all { id ->
                        val position = local.getValue(id)
                        val oriented = transform(position.first, position.second)
                        val target = when (id) {
                            1 -> target1
                            2 -> target2
                            else -> target3
                        }
                        oriented.first + offsetX == target.first &&
                            oriented.second + offsetY == target.second
                    }

                    if (matches) {
                        val position = local.getValue(targetId)
                        val oriented = transform(position.first, position.second)
                        return oriented.first + offsetX to oriented.second + offsetY
                    }
                }
            }
        }

        error("Keine gültige Orientierung gefunden")
    }

    private fun bfs(start: Int): Map<Int, Int> {
        val result = mutableMapOf(start to 0)
        val queue = ArrayDeque<Int>()
        queue.add(start)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (neighbor in coords[current].orEmpty()) {
                if (neighbor !in result) {
                    result[neighbor] = result.getValue(current) + 1
                    queue.add(neighbor)
                }
            }
        }
        return result
    }

    fun baueErsteZeile(): Int {
        val N = sqrt(coords.size.toDouble()).toInt()

        val ecken = coords.entries.filter { it.value.size == 2 }


        val results = mutableListOf<Int>()
        for (ecke in ecken) {
            var center = N / 2
            val visited = mutableListOf<Int>()
            var a: Int? = ecke.key
            var result = 0
            if (a != null) {
                visited.add(a)

                while (center > 0) {
                    if (a == null) {
                        break
                    }
                    a = findDiagonal(a, visited)
                    center--
                }
                if (a != null) {
                    result = a
                }
            }
            results.add(result)
        }

        println(results) //sollte alle dasselbe sein
        return results.first()
    }

    fun findDiagonal(a: Int, visited: MutableList<Int>): Int? {
        val neighbors = coords[a]!!
            .filter { it !in visited }
            .toList()

        val b = neighbors[0]
        val c = neighbors[1]
        visited.add(b)
        visited.add(c)

        //A - B
        //C - D
        //-> D finden, gemeinsamer Nachbar von B und C
        val ds = coords[b]!!
            .intersect(coords[c]!!)
        val d = ds
            .first { it !in visited }
        visited.add(d)

        return d
    }

    fun parseInput(lines: List<String>) {

        for (l in lines) {
            val splits = l.split("-")
            val x: Int = splits[0].toInt()
            val ypart = splits[1].split(",")

            for (ys in ypart) {
                val y: Int = ys.toInt()
                coords.computeIfAbsent(x) { mutableSetOf<Int>() }.add(y)
                coords.computeIfAbsent(y) { mutableSetOf<Int>() }.add(x)
            }

        }
    }

    fun traceCoords() {
        println("Ecken: " + coords.values.count() { it.size == 2 })
        println("Ränder: " + coords.values.count() { it.size == 3 })
        println("Innen: " + coords.values.count() { it.size == 4 })
    }
}