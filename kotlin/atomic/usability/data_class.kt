/*
usage:

kotlinc ../atomictest/AtomicTest.kt data_class.kt 
kotlinr Data_classKt

This example reveals two features of data classes:

    1. The String produced by s1 is different than what we usually see; it includes the
        parameter names and values of the data held by the object. data classes display
        objects in a nice, readable format without requiring any additional code.

    2. If you create two instances of the same data class containing identical data
        (equal values for properties), you probably also want those two instances to
        be equal. To achieve that behavior for a regular class, you must define a
        special function equals() to compare instances. In data classes, this function
        is automatically generated; it compares the values of all properties specified as
        constructor parameters.
 */
import atomictest.eq
data class Simple(
    val arg1: String,
    var arg2: Int
)
fun main() {
    val s1 = Simple("Hi", 29)
    val s2 = Simple("Hi", 29)
    s1 eq "Simple(arg1=Hi, arg2=29)" // beacuase of being data class
    s1 eq s2 // beacuase of being data class
}

/*
Simple(arg1=Hi, arg2=29)
Simple(arg1=Hi, arg2=29)


 */