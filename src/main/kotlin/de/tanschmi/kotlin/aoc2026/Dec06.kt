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