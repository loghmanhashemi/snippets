/*
- Positional arguments must come before named arguments.
- Named arguments can be written in any order.
- You can mix positional and named arguments, provided positional arguments come first.
 */
import atomictest.eq
fun color(red: Int, green: Int, blue: Int) =
    "($red, $green, $blue)"
fun main() {
    color(1, 2, 3) eq "(1, 2, 3)"
    color(red = 76, green = 89, blue = 0) eq "(76, 89, 0)"
    color(52, 34, blue = 0) eq "(52, 34, 0)"
    color(blue = 0, red = 99, green = 52) eq "(99, 52, 0)"
    //color(red = 255, 255, 0) eq "(255, 255, 0)" cause error
}
/*
(1, 2, 3)
(76, 89, 0)
(52, 34, 0)

 */