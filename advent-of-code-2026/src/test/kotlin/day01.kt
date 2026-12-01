import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import util.readInputLines

class Day01aTests {
    @Test
    fun testExampleInput1() {
        assertEquals(186276, day01a(listOf(
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76")))
    }

    @Test
    fun testActualInput() {
        assertEquals(687028804, day01a(readInputLines("day01")))
    }
}

class Day01bTests {
    @Test
    fun testExampleInput1() {
        assertEquals(193050, day01b(listOf(
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76")))
    }

    @Test
    fun testActualInput() {
        assertEquals(312967830, day01b(readInputLines("day01")))
    }
}