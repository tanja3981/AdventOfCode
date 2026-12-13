package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertNotNull

class Dec06Test {
    val dec = Dec06()

    @Test
    fun step1_example() {
        val input = """
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3""".trimIndent()

        val result = dec.step1(input.lines())
        assertEquals(6, result);
    }

    @Test
    fun step1_real() {
        val file = File(ClassLoader.getSystemResource("2026/dec06.txt").file)
        assertTrue(file.exists())
        val input = file.readLines()
        assertNotNull(input)
        val result = dec.step1(input)
        assertEquals(1461, result)
    }

}