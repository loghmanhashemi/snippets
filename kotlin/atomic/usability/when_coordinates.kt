/*
kotlinc ../atomictest/AtomicTest.kt when_coordinates.kt 
kotlinr When_coordinatesKt

 */
import atomictest.*
class Coordinates {
    var x: Int = 0
        set(value) {
            trace("x gets $value")
            field = value
        }
    var y: Int = 0
        set(value) {
            trace("y gets $value")
            field = value
        }
    override fun toString() = "($x, $y)"
}
fun processInputs(inputs: List<String>) {
    val coordinates = Coordinates()
    for (input in inputs) {
        when (input) {    // [1]
            "up", "u" -> coordinates.y--    // [2]
            "down", "d" -> coordinates.y++
            "left", "l" -> coordinates.x--
            "right", "r" -> {    // [3]
                trace("Moving right")
                coordinates.x++
            }
            "nowhere" -> {}   // [4]
            "exit" -> return    // [5]
            else -> trace("bad input: $input")
        }
    }
}
/*
• [1] input is matched against the different options.
• [2] You can list several values in one branch using commas. Here, if the user
enters either “up” or “u” we interpret it as a move up.
• [3] Multiple actions within a branch must be in a block body.
• [4] “Doing nothing” is expressed with an empty block.
• [5] Returning from the outer function is a valid action within a branch. In this
case, the return terminates the call to processInputs().
 */
fun main() {
    processInputs(listOf("up", "d", "nowhere","left", "right", "exit", "r"))
    trace eq """
        y gets -1
        y gets 0
        x gets -1
        Moving right
        x gets 0
        """
}
/*
y gets -1
y gets 0
x gets -1
Moving right
x gets 0

 */