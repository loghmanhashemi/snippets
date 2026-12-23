import atomictest.eq
import Size.* // without import we need to use fully qualified name: Size.Tiny
enum class Size { // think of it just like a class
   Tiny, Small, Medium, Large, Huge, Gigantic
}

fun main() {
   Gigantic eq "Gigantic" // without import: Size.Gigantic
   Size.values().toList() eq
      listOf(Tiny, Small, Medium, Large, Huge, Gigantic)
   Tiny.ordinal eq 0
   Huge.ordinal eq 4
}
/*
output:
Gigantic
[Tiny, Small, Medium, Large, Huge, Gigantic]
0
4

*/