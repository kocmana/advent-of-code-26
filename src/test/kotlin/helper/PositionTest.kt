package helper

import helper.math.Vector
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PositionTest {

    @Test
    fun `plus operator adds vector to position`() {
        val p = Position(2, 3)
        val v = Vector(4, -1)

        val result = p + v

        assertEquals(Position(6, 2), result)
    }

    @Test
    fun `minus operator subtracts vector from position`() {
        val p = Position(5, 5)
        val v = Vector(2, 7)

        val result = p - v

        assertEquals(Position(3, -2), result)
    }

    @Test
    fun `areaToInclusive returns one for identical positions`() {
        val p1 = Position(1, 1)
        val p2 = Position(1, 1)

        assertEquals(1, p1.areaToInclusive(p2))
    }

    @Test
    fun `areaToInclusive returns correct positive area for different positions`() {
        val p1 = Position(2, 5)
        val p2 = Position(11, 1)

        assertEquals(50, p1.areaToInclusive(p2))
    }

    @Test
    fun `areaToInclusive works with negative coordinates`() {
        val p1 = Position(-2, -3)
        val p2 = Position(1, 1)

        assertEquals(20, p1.areaToInclusive(p2))
    }
}

