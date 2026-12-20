/*
kotlinc ../atomictest/AtomicTest.kt overloading2.kt
kotlinr Overloading2Kt
 */
import atomictest.eq
class My {
    fun foo() = 0
}
fun My.foo() = 1// [1]
/*
compiler warning:
overloading2.kt:5:8: warning: this extension is shadowed by a member: 'fun foo(): Int' defined in 'My'.
fun My.foo() = 1// [1]
       ^^^
 */
fun My.foo(i: Int) = i + 2// [2]

fun main() {
    My().foo() eq 0
    My().foo(1) eq 3
}
/*
[1] It’s senseless to declare an extension that duplicates a member, because it
can never be called.
[2] You can overload a member function using an extension function by pro-
viding a different parameter list.
 */