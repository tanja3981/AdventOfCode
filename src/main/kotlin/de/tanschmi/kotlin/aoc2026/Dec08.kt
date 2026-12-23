package de.tanschmi.kotlin.aoc2026

class Dec08 {

    fun step1(seed: String, start: Int, length: Int): String {
        var password = seed
        val requiredLength = start + length
        var n = 0
        while (password.length <= requiredLength) {
            val substring = password.substring(n, 2 * n + 1)
            password += substring.reversed()
            println("step $n: $password")
            n++
        }

        val result = password.substring(start - 1, start + length - 1)
        println("result: $result")
        return result
    }
}