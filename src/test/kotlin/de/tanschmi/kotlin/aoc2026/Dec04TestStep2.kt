package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Dec04TestStep2 {
    val dec = Dec04()

    @Test
    fun step2_example() {
        val input = """
rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r
        """.trimIndent()

        val result = dec.step2(input)
        assertEquals(16, result)
    }

    @Test
    fun step2() {
        val file = File(ClassLoader.getSystemResource("2026/dec04.txt").file)
        assertTrue(file.exists())
        val lines = file.readText().replace(Regex("\\s+"), "")

        val result = dec.step2(lines)
        assertEquals(1749, result)
    }
}