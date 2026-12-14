fun assignGrades(scores: IntArray) {
    var best = scores[0]
    for (s in scores) if (s > best) best = s
    for ((i, s) in scores.withIndex()) {
        val grade = when {
            s >= best - 10 -> "A"
            s >= best - 20 -> "B"
            s >= best - 30 -> "C"
            s >= best - 40 -> "D"
            else -> "F"
        }
        println("Student ${i + 1} score is $s and grade is $grade")
    }
}

fun main() {
    assignGrades(intArrayOf(40, 55, 70, 58))
}
