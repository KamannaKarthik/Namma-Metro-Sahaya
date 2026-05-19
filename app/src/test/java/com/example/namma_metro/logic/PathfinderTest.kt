package com.example.namma_metro.logic

import org.junit.Test
import org.junit.Assert.*

class PathfinderTest {
    @Test
    fun testFindPathWithinSameLine() {
        val path = Pathfinder.findPath("P1", "P3")
        assertNotNull(path)
        assertEquals(3, path!!.size)
        assertEquals("Indiranagar", path[0].nameEn)
        assertEquals("Halasuru", path[1].nameEn)
        assertEquals("Trinity", path[2].nameEn)
    }

    @Test
    fun testFindPathWithInterchange() {
        // P6 (Vidhana Soudha) to G2 (Chickpete) via M1 (Majestic)
        val path = Pathfinder.findPath("P6", "G2")
        assertNotNull(path)
        assertTrue(path!!.any { it.nameEn == "Majestic" })
        assertEquals("Vidhana Soudha", path[0].nameEn)
        assertEquals("Majestic", path[1].nameEn)
        assertEquals("Chickpete", path[2].nameEn)
    }

    @Test
    fun testSameStation() {
        val path = Pathfinder.findPath("P1", "P1")
        assertNotNull(path)
        assertEquals(1, path!!.size)
        assertEquals("Indiranagar", path[0].nameEn)
    }
}
