package de.tanschmi.kotlin.aoc2026

class Dec02 {
    val pattern: String = "roygbv"

    fun step1(input: String): Long {
        var result: Long = 0
        var waypoints = pattern;
        var distance: Int
        for (c in input) {
            if (waypoints.length <= 6) {
                waypoints += pattern
            }
            distance = 1
            while (c != waypoints[distance]) {
                distance++
            }
            waypoints = waypoints.substring(distance)
            result += distance
        }

        return result
    }


}