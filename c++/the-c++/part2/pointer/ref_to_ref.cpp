#include <utility>
#include <iostream>
void foo(int&& value)
{
    value = 20;
}
/*
An actual move typically happens when an object is 
constructed or assigned using a move constructor or move assignment operator.
in following case std::move(x) act just like a type cast
*/
int main()
{
    int x = 10;
    //foo(x); error
    foo(5);
    foo(std::move(x));
    std::cout << x;
}