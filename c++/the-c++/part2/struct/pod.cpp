/*

Is T trivially copyable?
YES
memcpy()
Copy bytes directly

NO
Element-by-element
Use assignment operators

*/
#include <cstring>
#include <type_traits>
#include <iostream>
struct A {
    int& ref;
};

template<typename T>
void mycopy(T* to, const T* from, int count)
{
    if (std::is_trivially_copyable_v<T>) {
        std::memcpy(to, from, count * sizeof(T));
    }
    else {
        for (int i = 0; i != count; ++i) {
            to[i] = from[i];
        }
    }
}


struct Point {
    int x;
    int y;
};

int main() {
    std::cout << std::is_trivial_v<Point> << '\n';
    std::cout << std::is_trivially_copyable_v<Point> << '\n';
    std::cout << std::is_standard_layout_v<Point> << '\n';
}
