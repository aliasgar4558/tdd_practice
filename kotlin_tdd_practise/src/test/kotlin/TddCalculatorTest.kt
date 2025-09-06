import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TddCalculatorTest {

    @Test
    fun `When empty string is given, shall return zero`() {
        val result = TddCalculator.add("")
        assert(result == 0)
    }

    @Test
    fun `single number returns its value`() {
        val intInput = 1
        val result = TddCalculator.add("$intInput")
        assertTrue { result == intInput }
    }

    @Test
    fun `when multiple valid numbers given, shall add all & return sum`() {
        val result = TddCalculator.add("1,4,5")
        assertTrue { result == 10 }
    }

    @Test
    fun `Empty strings are ignored in the process & shall not be considered`() {
        val result = TddCalculator.add("1,,5")
        assertTrue { result == 6 }
    }

    @Test
    fun `When slash_n is given, shall consider as valid separator`() {
        val result = TddCalculator.add("1\n4\n5")
        assertTrue { result == 10 }
    }

    @Test
    fun `When combination of valid comma & slash_n given, shall consider as valid`() {
        val result = TddCalculator.add("1\n4,5")
        assertTrue { result == 10 }
    }

    @Test
    fun `When custom delimiter is provided, shall consider that as valid`() {
        val result = TddCalculator.add("//;\n1;5")
        assertTrue { result == 6 }
    }

    @Test
    fun `When custom delimiter is provided along with static delimiters, it shall be considered valid`() {
        val result = TddCalculator.add("//?\n1?4,5\n10")
        assertTrue { result == 20 }
    }

    @Test
    fun `When negative number is passed, it shall throw exception`() {
        val exception = assertThrows<IllegalArgumentException> {
            TddCalculator.add("-1")
        }
        assertEquals("negative numbers not allowed -1", exception.message)
    }

    @Test
    fun `When multiple negative number is passed, it shall throw exception with comma separated negative numbers`() {
        val exception = assertThrows<IllegalArgumentException> {
            TddCalculator.add("-1,-5,-3,5")
        }
        assertEquals("negative numbers not allowed -1,-5,-3", exception.message)
    }

    @Test
    fun `When multiple negative number is passed with comma & slash_n, it shall throw exception with comma separated negative numbers`() {
        val exception = assertThrows<IllegalArgumentException> {
            TddCalculator.add("-1,-5\n-3,5")
        }
        assertEquals("negative numbers not allowed -1,-5,-3", exception.message)
    }

    @Test
    fun `When multiple negative number is passed with all combination of delimiters, it shall throw exception with comma separated negative numbers`() {
        val exception = assertThrows<IllegalArgumentException> {
            TddCalculator.add("//?\n1?-1,-5\n-3,5")
        }
        assertEquals("negative numbers not allowed -1,-5,-3", exception.message)
    }

    @Test
    fun `Value till 1000, shall be considered as valid`() {
        val result = TddCalculator.add("1,1000,4")
        assertTrue { result == 1005 }
    }

    @Test
    fun `Value more than 1000 shall be ignored`() {
        val result = TddCalculator.add("1,1001,4")
        assertTrue { result == 5 }
    }
}