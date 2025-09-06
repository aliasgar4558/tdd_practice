object TddCalculator {
    fun add(input: String): Int {
        if (input.isEmpty()) {
            return 0
        }

        val numbers = input.split(",")
            .map { it.toInt() }
        return numbers.sum()
    }
}