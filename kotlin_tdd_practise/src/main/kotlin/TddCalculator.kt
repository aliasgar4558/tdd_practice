/**
 * Singleton object providing calculator functionality for summing numbers from a string input.
 */
object TddCalculator {
    /**
     * Adds numbers provided in the input string.
     *
     * The input can contain numbers separated by commas (`,`) or newlines (`\n`).
     * Custom delimiters can be specified at the start of the string in the format: `//[delimiter\]\n[numbers\]`.
     * Negative numbers are not allowed and will cause an [IllegalArgumentException].
     *
     * @param input The string containing comma separated numbers to sum.
     * @return The sum of the numbers in the input string.
     * @throws IllegalArgumentException If any negative numbers are present in the input.
     */
    fun add(input: String): Int {
        // Return 0 if input is empty
        if (input.isEmpty()) {
            return 0
        }

        var effectiveInput: String
        // Default delimiter: comma or newline
        var effectiveDelimiter = Regex("[,\n]")
        if (input.startsWith("//")) {
            // If we have custom delimiter, we shall handle that.
            val parts = input.split("\n", limit = 2)
            effectiveInput = parts[1]
            val customDelimiter = parts[0].removePrefix("//")
            // Add custom delimiter to the regex.
            effectiveDelimiter = Regex("[,\n$customDelimiter]")
        } else {
            effectiveInput = input
        }

        // Split input into numbers, filter out empty strings, and convert to Int list.
        val numbers = effectiveInput
            .split(effectiveDelimiter)
            .filter { it.isNotEmpty() }
            .map { it.toInt() }
            // Considering only values till 1000 mark.
            .filter { it <= 1000 }

        val negativeNumbers = numbers.filter { it < 0 }
        if (negativeNumbers.isNotEmpty()) {
            // If we have negative numbers, we shall throw exception.
            throw IllegalArgumentException("negative numbers not allowed ${negativeNumbers.joinToString(",")}")
        }

        // Return the sum of the numbers.
        return numbers.sum()
    }
}