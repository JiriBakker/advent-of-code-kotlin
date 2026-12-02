import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import util.readInputLine

class Day02aTests {
    @Test
    fun testExampleInput1() {
        assertEquals(16, day02a("obbvb"))
    }

    @Test
    fun testExampleInput2() {
        assertEquals(11, day02a("roygbv"))
    }

    @Test
    fun testExampleInput3() {
        assertEquals(30, day02a("vbgyor"))
    }

    @Test
    fun testExampleInput4() {
        assertEquals(35, day02a("vvvvvv"))
    }

    @Test
    fun testActualInput() {
        assertEquals(3400, day02a(readInputLine("day02")))
    }
}

class Day02bTests {
    @Test
    fun testExampleInput1() {
        assertEquals(32, day02b("rybryb"))
    }

    @Test
    fun testExampleInput2() {
        assertEquals(33, day02b("vrvbvg"))
    }

    @Test
    fun testExampleInput3() {
        assertEquals(55, day02b("groovyyoyo"))
    }

    @Test
    fun testExampleInput4() {
        assertEquals(103, day02b("roygbvroygbvroygbv"))
    }


    @Test
    fun testActualInput() {
        assertEquals(5599, day02b(readInputLine("day02")))
    }
}