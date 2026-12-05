package de.tanschmi.kotlin.aoc2026

class Dec05 {

    fun step1(buttons: List<String>): Long {
        println("buttons: $buttons")
        val results = mutableListOf<Long>()
        results.add(0L) //no button
        visit(buttons, { value ->
            results.add(value)
        }, 3)
        val distinctList = results.distinct().sorted()
        return distinctList.sum()
    }

    fun visit(
        items: List<String>,
        action: (Long) -> Unit,
        maxSize: Int = 3
    ) {

        val limit = maxSize.coerceAtLeast(0)

        fun addFrom(current: MutableList<String>) {
            for (item in items) {
                current.add(item)

                val currentResult = pressButtons(current.toList())
                println("$currentResult: $current")

                action(currentResult)
                //results.add(current.toList()) // Speichere jede Kombination ab Größe 1.

                if (current.size < limit) {
                    addFrom(current)
                }

                current.removeAt(current.lastIndex)
            }
        }

        if (limit > 0) {
            addFrom(mutableListOf())
        }
    }

    fun pressButtons(buttons: List<String>, currentResult: Long = 0): Long {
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
        return result
    }
}