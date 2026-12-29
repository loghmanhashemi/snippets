#include <string>
#include <math.h>
#include <string_view>

using namespace std;
const int x = 7;
const string s = "asdf";
const int y = sqrt(x);

constexpr int xx = x; //ok: one level indirection is acceptable
constexpr string ss = s; //error
constexpr string ss = "asdf"; //error
constexpr int yy = y; //error: y must be constexpr(2 level indirection is not acceptable )
/*
The problem is that std::string is not a literal type 
suitable for a constexpr variable in this context.
Although modern C++ allows many std::string operations to 
be constexpr (since C++20), a constexpr std::string variable 
generally cannot be used because its dynamically allocated storage 
cannot persist as a constant expression.
You can use std::string_view instead
*/
constexpr string_view ss = "asdf"; //ok