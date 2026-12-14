import atomictest.*
fun varargs(s: String, vararg ints: Int) {
    for (i in ints) {
        trace("$i")
    }
    trace(s)
}
fun main() {
    varargs("primes", 5, 7, 11, 13, 17, 19, 23)
    trace eq "5 7 11 13 17 19 23 primes"
    val array = intArrayOf(4, 5)

    varargs("x", 1, 2, 3, *array, 6) 
    val list = listOf(9, 10, 11)
    varargs(
    "y", 7, 8, *list.toIntArray()) 
    trace eq "1 2 3 4 5 6 x 7 8 9 10 11 y"
}

/*
5
7
11
13
17
19
23
primes
1
2
3
4
5
6
x
7
8
9
10
11
y


*/