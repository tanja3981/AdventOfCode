package de.tanschmi.kotlin.aoc2026

class Dec05Step2 {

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
                val next = pressButtonsLikeStep2(listOf(button), 4, current)
                if (visited.add(next)) {
                    action(next)
                    queue.addLast(next)
                }
            }
        }
    }

    fun pressButtonsLikeStep2(buttons: List<String>, maxDigits: Int, currentResult: Long = 0): Long {
        var result = currentResult
        for (button in buttons) {
            val operation = button.removeSurrounding("[", "]")
            result = when {
                operation.startsWith("*") -> {
                    val a = operation.removePrefix("*").toLong()
                    result * a
                }

                operation.startsWith("/") -> {
                    val a = operation.removePrefix("/").toLong()
                    result / a
                }

                "->" in operation -> {
                    val (a, b) = operation.split("->", limit = 2) //a, b raus parsen
                    result.toString().replace(a, b).toLong() //im string alle a durch b ersetzen
                }

                operation == "oct" -> result.toString(8).toLong() //oktal
                operation == "bksp" -> result / 10 //rechte ziffer wegnehmen
                else -> { //[a]: ersetzen wenn 0, ansonsten rechts dazuhängen
                    val a = operation.toLong()
                    if (result == 0L) a else "$result$operation".toLong()
                }
            }
        }
        if(result.toString().length > maxDigits) {
            return currentResult
        }
        return result
    }
}
