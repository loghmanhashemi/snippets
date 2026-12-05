import atomictest.*
//trace is an object. Think of it like singleton class
class Default {
    var i: Int = 0
    get() {
        trace("get()")
        return field
    }
    set(value) {
        trace("set($value)")
        field = value
    }
}
fun main() {
    val d = Default()
     d.i = 2 // makes set(2)
     trace(d.i) // first makes get() then 2
     trace eq """
     set(2)
     get()
     2
     """
}