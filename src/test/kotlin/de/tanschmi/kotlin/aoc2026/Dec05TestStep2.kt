package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec05TestStep2 {
    val dec = Dec05Step2()


    @Test
    fun step2_example() {
        val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"
        val buttons = input.split(Regex("\\s+"))
        val result = dec.step2(buttons)
        assertEquals(35332647, result)
    }

    @Test
    fun step2_real() {
        val file = File(ClassLoader.getSystemResource("2026/dec05.txt").file)
        assertTrue(file.exists())
        val input = file.readText()
        val buttons = input.split(Regex("\\s+"))
        val result = dec.step2(buttons)
        assertEquals(38265882, result)
    }
}
