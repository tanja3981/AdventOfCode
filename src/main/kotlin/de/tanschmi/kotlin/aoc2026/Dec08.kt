package de.tanschmi.kotlin.aoc2026

class Dec08 {

    fun step1(seed: String, start: Int, length: Int): String =
        step1(seed, start.toLong(), length)

    fun step1(seed: String, start: Long, length: Int): String {
        val end = start + length - 1
        return (start - 1 until end)
            .joinToString("") { position ->
                charAt(seed, position).toString()
            }
    }

    fun step2(seed: String, start: Int, length: Int): String {
        return step1(seed, start + 100000000000000, length)
    }

    private fun charAt(seed: String, position: Long): Char {
        if (position < seed.length) {
            return seed[position.toInt()]
        }

        var low = 0L
        var high = 2_000_000_000L
        while (low <= high) {
            val n = (low + high) / 2
            val blockStart = seed.length.toLong() + n * (n + 1) / 2
            if (blockStart <= position) {
                low = n + 1
            } else {
                high = n - 1
            }
        }

        val n = high
        val blockStart = seed.length.toLong() + n * (n + 1) / 2
        val offset = position - blockStart
        val sourcePosition = 2 * n - offset
        return charAt(seed, sourcePosition)
    }
}