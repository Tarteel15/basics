fun selectionSort(numbers: IntArray): IntArray {
    for (i in numbers.indices) {
        var minIndex = i
        for (j in i + 1 until numbers.size) {
            if (numbers[j] < numbers[minIndex]) minIndex = j
        }
        val temp = numbers[i]
        numbers[i] = numbers[minIndex]
        numbers[minIndex] = temp
    }
    return numbers
}

fun main() {
    println(selectionSort(intArrayOf(1, 0, 3, 6, 2, 5)).joinToString(" "))
}
