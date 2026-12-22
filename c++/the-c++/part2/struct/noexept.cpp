/*
noexcept is a C++ specifier that indicates a function is 
not expected to throw exceptions. It can influence performance.
If an exception escapes a noexcept function, C++ calls:
std::terminate();
The program terminates. The exception cannot be caught by the caller.
*/
#include <iostream>
void foo() {
    throw std::runtime_error("Error");
}

void bar() noexcept {
    throw std::runtime_error("Error");
}

int main() {
    try {
        foo();  // Exception can be caught
    }
    catch (...) {
        std::cout << "Caught foo exception\n";
    }

    try {
        bar();  // Program terminates
    }
    catch (...) {
        std::cout << "This will not catch bar's exception\n";
    }
}
/*
Caught foo exception
terminate called after throwing an instance of 'std::runtime_error'
  what():  Error
Aborted (core dumped)
*/