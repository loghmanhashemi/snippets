//kotlinc atomictest/AtomicTest.kt cage2.kt 
/*
The properties capacity and full contain no underlying state—they are computed
at the time of each access. Both capacity and full are similar to functions, and you
can define them as such:
 */
import atomictest.eq
class Hamster(val name: String)
class Cage(private val maxCapacity: Int) {
    private val hamsters =   mutableListOf<Hamster>()
    fun capacity(): Int = maxCapacity - hamsters.size
    fun isFull(): Boolean = hamsters.size == maxCapacity
    fun put(hamster: Hamster): Boolean =
        if (isFull())
            false
        else {
            hamsters += hamster
            true
        }
    fun take(): Hamster =
        hamsters.removeAt(0)
}
fun main() {
    val cage = Cage(2)
    cage.isFull() eq false
    cage.capacity() eq 2
    cage.put(Hamster("Alice")) eq true
    cage.put(Hamster("Bob")) eq true
    cage.isFull() eq true
    cage.capacity() eq 0
    cage.put(Hamster("Charlie")) eq false
    cage.take()
    cage.capacity() eq 1
}
/*

In this case, using properties improves readability because capacity and fullness are
properties of the cage. 
The Kotlin style guide prefers properties over functions when the value is cheap to
calculate.

output:
false
2
true
true
true
0
false
1

 */