import atomictest.eq
data class Tuple(
    val i: Int,
    val d: Double,
    val s: String,
    val b: Boolean,
    val l: List<Int>
)
fun main() {
    val tuple = Tuple(1, 3.14, "Mouse", false, listOf())
    val (i, d, s, b, l) = tuple
    i eq 1
    d eq 3.14
    s eq "Mouse"
    b eq false
    l eq listOf()
    val (_, _, animal) = tuple  // [1]
    animal eq "Mouse"
  
}
/*
[1] If you don’t need some of the identifiers, you may use underscores instead
of their names, or omit them completely if they appear at the end. Here, the
unpacked values 1 and 3.14 are discarded using underscores, "Mouse" is
captured into animal, and false and the empty List are discarded because
they are at the end of the list.
 */
 /*
 output:
 1
3.14
Mouse
false
[]
Mouse

  */