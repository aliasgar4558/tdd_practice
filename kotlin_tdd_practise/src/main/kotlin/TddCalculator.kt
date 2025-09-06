object TddCalculator {
    fun add(input: String): Int {
        if (input.isEmpty()) {
            return 0
        }

        var effectiveInput: String
        var effectiveDelimiter = Regex("[,\n]")
        if (input.startsWith("//")) {
            // If we have custom delimiter, we shall handle that.
            val parts = input.split("\n", limit = 2)
            effectiveInput = parts[1]
            val customDelimiter = parts[0].removePrefix("//")
            effectiveDelimiter = Regex("[,\n$customDelimiter]")
        } else {
            effectiveInput = input
        }

        val numbers = effectiveInput
            .split(effectiveDelimiter)
            .filter { it.isNotEmpty() }
            .map { it.toInt() }
        return numbers.sum()
    }
}