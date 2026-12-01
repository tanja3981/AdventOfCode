package de.tanschmi.kotlin.aoc2026


class Dec01 {

    fun step1(lines: List<String>): Long {
        val counts = createMap(lines)

        val top3 = counts.entries
            .sortedByDescending { it.value }
            .take(3)
        println("top3: $top3")

        return top3
            .map { it.key.toLong() }
            .reduce(Long::times)
    }

    fun step2(lines: List<String>): Long {
        val counts = createMap(lines)

        val lower3 = counts.entries
            .sortedBy { it.value }
            .take(3)
        println("lower3: $lower3")
        return lower3
            .map { it.key.toLong() }
            .reduce(Long::times)

    }

    fun createMap(lines: List<String>): Map<String, Long> {
        val counts: HashMap<String, Long> = HashMap()

        for (line in lines) {
            val counter = counts.getOrDefault(line, 0L)
            counts[line] = counter + 1
            println(line + ": " + (counter + 1))
        }
        return counts
    }
}