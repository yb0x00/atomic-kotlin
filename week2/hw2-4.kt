package week2

//https://dmoj.ca/problem/coci06c5p1

fun main() {
    val s = readLine()!!.trim()
    var pos = 1

    fun swap(a: Int, b: Int) {
        pos = when (pos) {
            a -> b
            b -> a
            else -> pos
        }
    }

    for (ch in s) {
        when (ch) {
            'A' -> swap(1, 2)
            'B' -> swap(2, 3)
            'C' -> swap(1, 3)
        }
    }
    println(pos)
}
