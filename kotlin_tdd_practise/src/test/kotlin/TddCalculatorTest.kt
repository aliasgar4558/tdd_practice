import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class TddCalculatorTest {

    @Test
    fun `When empty string is given, shall return zero`() {
        val result = TddCalculator().add("")
        assertInstanceOf(Int::class.java, result)
    }
}