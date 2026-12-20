#include <iostream>
#include <string>
#include <utility>
/*
An actual move typically happens when an object is 
constructed or assigned using a move constructor or move assignment operator.
*/
int main()
{
    std::string a = "Hello";

    std::string b = std::move(a);

    std::cout << "a: " << a << '\n';
    std::cout << "b: " << b << '\n';
}