fun main() {
    // Variable
    val studentName = "Alex"

    // List
    val scores = listOf(85, 92, 78, 90, 88)

    // Function call
    val averageScore = calculateAverage(scores)

    // String template
    println("Student: $studentName")
    println("Scores: $scores")
    println("Average Score: $averageScore")
    println(getGradeMessage(studentName, averageScore))
}

// Function to calculate average
fun calculateAverage(scores: List<Int>): Double {
    val total = scores.sum()
    return total.toDouble() / scores.size
}

// Function that returns a message using string templates
fun getGradeMessage(name: String, average: Double): String {
    return if (average >= 90) {
        "Excellent work, $name! You got an A!"
    } else if (average >= 80) {
        "Good job, $name! You got a B!"
    } else {
        "Keep improving, $name!"
    }
}
