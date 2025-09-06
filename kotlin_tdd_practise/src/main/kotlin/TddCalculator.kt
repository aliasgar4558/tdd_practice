object TddCalculator {
    fun add(input: String): Int {
        if (input.isEmpty()) {
            return 0
        }

        val validDelimiters = Regex("[,\n]")
        val numbers = input
            .split(validDelimiters)
            .filter { it.isNotEmpty() }
            .map { it.toInt() }
        return numbers.sum()
    }
}