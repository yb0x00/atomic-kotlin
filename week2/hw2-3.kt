package week2

//https://dmoj.ca/problem/ccc18j1

fun main() {
    val a = readLine()!!.toInt()
    val b = readLine()!!.toInt()
    val c = readLine()!!.toInt()
    val d = readLine()!!.toInt()

    if ((a == 8 || a == 9) && (d == 8 || d == 9) && (b == c)) {
        println("ignore")
    } else {
        println("answer")
    }
}