import org.junit.jupiter.api.Test

class TddCalculatorTest {

    @Test
    fun `When empty string is given, shall return zero`() {
        val result = TddCalculator().add("")
        assert(result is Int)
        assert(result == 0)
    }
}