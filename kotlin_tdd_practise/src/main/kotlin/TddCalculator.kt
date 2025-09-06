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

        val negativeNumbers = numbers.filter { it < 0 }
        if (negativeNumbers.isNotEmpty()) {
            // If we have negative numbers, we shall throw exception.
            throw IllegalArgumentException("negative numbers not allowed ${negativeNumbers.joinToString(",")}");
        }

        return numbers.sum()
    }
}