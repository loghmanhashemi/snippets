import atomictest.eq
val colors =
    "Yellow Green Green Blue"
        .split(Regex("""\W+""")).sorted()

fun main() {
    colors eq
    listOf("Blue", "Green", "Green", "Yellow")
    val colorSet = colors.toSet()
    colorSet eq
        setOf("Yellow", "Green", "Blue")
    (colorSet + colorSet) eq colorSet
    val mSet = colorSet.toMutableSet()
    mSet -= "Blue"
    mSet += "Red"
    mSet eq
        setOf("Yellow", "Green", "Red")
    ("Green" in colorSet) eq true
    colorSet.contains("Red") eq false

}
/*
[Blue, Green, Green, Yellow]
[Blue, Green, Yellow]
[Blue, Green, Yellow]
[Green, Yellow, Red]
true
false

 */