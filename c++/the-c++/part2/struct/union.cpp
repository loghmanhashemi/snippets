/*
[1] A union cannot have virtual functions.
[2] A union cannot have members of reference type.
[3] A union cannot have base classes.
[4] If a union has a member with a user-defined constructor, a copy operation, a move opera-
tion, or a destructor, then that special function is deleted (§3.3.4, §17.6.4) for that union;
that is, it cannot be used for an object of the union type.
[5] At most one member of a union can have an in-class initializer (§17.4.4).
[6] A union cannot be used as a base class.

*/
#include <complex>
#include <string>
enum Type { str, num };
union Value {
   char* s;
   int i;
};
struct Entry {
   char* name;
   Type t;
   Value v; // use v.s if t==str; use v.i if t==num
};
void f(Entry a)
{
   Entry b = a;
};

union U {
   int m1;
   std::complex<double> m2;
   std::string m3;
};

void f2(U x)
{
   U u;    // error : which default constructor?
   U u2 = x;   // error : which copy constructor?
   u.m1 = 1;   // assign to int member 
   std::string s = u.m3; // disaster : read from string member
   return; // error : which destructors are called for x, u, and u2?
}
int main(){
   return 1;
}
/*
output: compile error:

g++ union.cpp 
union.cpp: In function ‘void f2(U)’:
union.cpp:37:6: error: use of deleted function ‘U::U()’
   37 |    U u;    // error : which default constructor?
      |      ^
union.cpp:29:7: note: ‘U::U()’ is implicitly deleted because the default definition would be ill-formed:
.
.
.

*/