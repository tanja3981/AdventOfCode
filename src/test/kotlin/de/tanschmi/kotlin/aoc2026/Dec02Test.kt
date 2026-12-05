package de.tanschmi.kotlin.aoc2026

import de.tanschmi.kotlin.FileReader
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec02Test {

    val dec02 = Dec02()

    @Test
    fun step1_exampleInput_obbvb() {
        val program = "obbvb"

        val result = dec02.step1(program)
        assertEquals(16, result)

    }

    @Test
    fun step1_exampleInput_roygbv() {
        val program = "roygbv"

        val result = dec02.step1(program)
        assertEquals(11, result)

    }


    @Test
    fun step1_exampleInput_vbgyor() {
        val program = "vbgyor"

        val result = dec02.step1(program)
        assertEquals(30, result)

    }

    @Test
    fun step1_exampleInput_vvvvvv() {
        val program = "vvvvvv"

        val result = dec02.step1(program)
        assertEquals(35, result)
    }

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec02.txt").file)
        assertTrue(file.exists())
        val lines = file.readText()
        assertNotNull(lines)
        val sum: Long = dec02.step1(lines)
        assertEquals(3492, sum)
    }

    @Test
    fun step2() {
        val file = File(ClassLoader.getSystemResource("2026/dec02.txt").file)
        assertTrue(file.exists())
        val lines = file.readText()
        assertNotNull(lines)
        val sum: Long = dec02.step2(lines)
        assertEquals(5749, sum)
    }

    @Test
    fun step2_exampleInput() {
        val program = "rybryb"
        val result = dec02.step2(program)
        assertEquals(32, result)
    }
}