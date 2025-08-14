package week2

import kotlin.math.PI
//https://dmoj.ca/problem/dmopc14c5p1
fun main() {
    val r = readLine()!!.toInt()
    val h = readLine()!!.toInt()

    val volume = (PI * r * r * h) / 3
    println("%.2f".format(volume))
}