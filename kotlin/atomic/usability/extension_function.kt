import atomictest.eq
fun String.singleQuote() = "'$this'"
fun String.doubleQuote() = "\"$this\""
fun String.strangeQuote() =
    this.singleQuote().singleQuote()
fun String.tooManyQuotes() =
    doubleQuote().doubleQuote()    
class Book(val title: String)

fun Book.categorize(category: String) =
    """title: "$title", category: $category"""

fun main() {
    "Hi".singleQuote() eq "'Hi'"
    "Hi".doubleQuote() eq "\"Hi\""
    "Hi".strangeQuote() eq "''Hi''"
    "Hi".tooManyQuotes() eq "\"\"Hi\"\""

    Book("Dracula").categorize("Vampire") eq
        """title: "Dracula", category: Vampire"""
}

/*
'Hi'
"Hi"
''Hi''
""Hi""
title: "Dracula", category: Vampire
 */