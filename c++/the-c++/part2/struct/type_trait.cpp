/*
A type trait is a C++ mechanism that provides information about a type at compile time.

In simple terms, it answers questions about a type.

For example:

    Type trait	                           Question

    std::is_integral<T>	                   Is T an integer type?
    std::is_floating_point<T>   	       Is T a floating-point type?
    std::is_class<T>	                   Is T a class?
    std::is_pointer<T>	                   Is T a pointer?
    std::is_pod<T>	                       Is T a POD type?
    std::is_trivially_copyable<T>	       Can T be copied using byte-wise copying?

*/
#include <iostream>
#include <cstring>
#include <type_traits>

template<typename T>
void mycopy(T* to, const T* from, int count)
{
    if (std::is_pod<T>::value)
    {
        std::cout << "Using memcpy\n";
        std::memcpy(to, from, count * sizeof(T));
    }
    else
    {
        std::cout << "Using assignment\n";

        for (int i = 0; i != count; ++i)
            to[i] = from[i];
    }
}

struct Point
{
    int x;
    int y;
};

int main()
{
    // Example 1: int
    int a[] = {1, 2, 3};
    int b[3];

    mycopy(b, a, 3);

    for (int x : b)
        std::cout << x << " ";

    std::cout << "\n\n";

    // Example 2: std::string
    std::string names[] = {"Alice", "Bob", "Charlie"};
    std::string copied[3];

    mycopy(copied, names, 3);

    for (const auto& name : copied)
        std::cout << name << " ";

    std::cout << "\n\n";

    // Example 3: Point
    Point p1[] = {{10, 20}, {30, 40}};
    Point p2[2];

    mycopy(p2, p1, 2);

    for (const auto& p : p2)
        std::cout << "(" << p.x << ", " << p.y << ") ";

    return 0;
}
/*
output:

Using memcpy
1 2 3 

Using assignment
Alice Bob Charlie 

Using memcpy
(10, 20) (30, 40)

*/