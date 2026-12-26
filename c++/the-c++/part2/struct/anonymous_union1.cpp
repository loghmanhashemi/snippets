#include <iostream>
class A {
public:
    A() { std::cout << "A constructor\n"; }
};

class B {
public:
    B() { std::cout << "B constructor\n"; }
};

class MyClass {
public:
    union {
        A a;
        B b;
    };

    MyClass() : a()  {}
    //MyClass() : a(),b() {} cause compile error
};
int main(){
    MyClass obj;
}