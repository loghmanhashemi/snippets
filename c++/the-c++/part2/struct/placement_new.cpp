/*
Placement new in C++ allows you to construct an object at a 
specific memory address without allocating new memory.

- Placement new is provided by <new>.
- It constructs an object at a specified memory address.
- It does not allocate memory itself.
- The standard placement-new overload is:
    void* operator new(std::size_t, void* ptr) noexcept;

*/
#include <iostream>
#include <new>  // Required for placement new

class MyClass {
public:
    int value;

    MyClass(int v) : value(v) {
        std::cout << "Constructor called: " << value << '\n';
    }

    ~MyClass() {
        std::cout << "Destructor called: " << value << '\n';
    }
};

int main() {
    // Allocate raw memory
    alignas(MyClass) char buffer[sizeof(MyClass)];

    // Construct an object inside the buffer
    MyClass* ptr = new (buffer) MyClass(42);

    std::cout << "Value: " << ptr->value << '\n';

    // Manually destroy the object
    ptr->~MyClass();

    return 0;
}
/*
Constructor called: 42
Value: 42
Destructor called: 42

*/