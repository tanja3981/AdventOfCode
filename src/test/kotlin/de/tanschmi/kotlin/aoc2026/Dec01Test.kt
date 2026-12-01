package de.tanschmi.kotlin.aoc2026

import de.tanschmi.kotlin.FileReader
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Dec01Test {
    val exampleInput = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()
    val dec1 = Dec01()

    @Test
    fun testStep1_exampleInput() {
        val expected: Long = 186276
        val sum: Long = dec1.step1(exampleInput.lines())
        assertEquals(expected, sum)
    }

    @Test
    fun testStep1_realInput() {
        val file = File(ClassLoader.getSystemResource("2026/dec01.txt").file)
        assertTrue(file.exists())
        val lines = FileReader().readLines(file)
        assertNotNull(lines)
        val sum: Long = dec1.step1(lines)
        println("Summe: $sum")
        assertEquals(329571312, sum)
    }

    @Test
    fun testStep2_exampleInput() {
        val expected: Long = 193050
        val sum: Long = dec1.step2(exampleInput.lines())
        assertEquals(expected, sum)
    }

    @Test
    fun testStep2_realInput() {
        val file = File(ClassLoader.getSystemResource("2026/dec01.txt").file)
        assertTrue(file.exists())
        val lines = FileReader().readLines(file)
        assertNotNull(lines)
        val sum: Long = dec1.step2(lines)
        println("Summe: $sum")
        assertEquals(158870400, sum)
    }
}