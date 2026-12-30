import atomictest.eq
class Person(
    val name: String,
    var friend: Person? = null
)
fun main() {
    val alice = Person("Alice")
    alice.friend?.friend?.name eq null     // [1]
    val bob = Person("Bob")
    val charlie = Person("Charlie", bob)
    bob.friend = charlie
    bob.friend?.friend?.name eq "Bob"     // [2]
    (alice.friend?.friend?.name
    ?: "Unknown") eq "Unknown"     // [3]
}
/*
• [1] The property alice.friend is null, so the rest of the calls return null.
• [2] All intermediate calls produce meaningful values.
• [3] An Elvis operator after the chain of safe calls provides an alternate value if
any intermediate element is null.
 */

 /*
 output:
null
Bob
Unknown

  */