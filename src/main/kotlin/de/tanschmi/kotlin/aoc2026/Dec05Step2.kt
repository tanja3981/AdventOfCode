package de.tanschmi.kotlin.aoc2026

class Dec05Step2 {
    private val dec05 = Dec05()

    fun step2(buttons: List<String>): Long {
        var result = 0L
        visit(buttons) { value ->
            result += value
        }
        return result
    }

    private fun visit(buttons: List<String>, action: (Long) -> Unit) {
        val visited = mutableSetOf(0L)
        val queue = java.util.ArrayDeque<Long>()
        queue.addLast(0L)
        action(0L)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (button in buttons) {
                val next = dec05.pressButtonsLikeStep2(listOf(button), 4, current)
                if (visited.add(next)) {
                    action(next)
                    queue.addLast(next)
                }
            }
        }
    }
}
