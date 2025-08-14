package week2

//https://dmoj.ca/problem/ccc19j1

fun main() {
    // Apples
    val a3 = readLine()!!.toInt()
    val a2 = readLine()!!.toInt()
    val a1 = readLine()!!.toInt()

    // Bananas
    val b3 = readLine()!!.toInt()
    val b2 = readLine()!!.toInt()
    val b1 = readLine()!!.toInt()

    val appleScore = a3 * 3 + a2 * 2 + a1
    val bananaScore = b3 * 3 + b2 * 2 + b1

    when {
        appleScore > bananaScore -> println("A")
        bananaScore > appleScore -> println("B")
        else -> println("T")
    }
}
