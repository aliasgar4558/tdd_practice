import org.junit.jupiter.api.Test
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
        assertTrue {
            result == intInput
        }
    }
}