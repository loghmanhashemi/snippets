/*
As a systems programmer, remember two important things:
1. Unaligned access can require additional hardware operations.
2. Crossing a cache-line boundary can be particularly expensive.

*/
#include <iostream>
#include <cstring>
#include <cstddef>

int main()
{
    alignas(8) std::byte buffer[32];

    int value = 123456;

    // Aligned address
    std::memcpy(buffer + 8, &value, sizeof(value));

    // Unaligned address
    std::memcpy(buffer + 9, &value, sizeof(value));

    int a, b;

    std::memcpy(&a, buffer + 8, sizeof(a));
    std::memcpy(&b, buffer + 9, sizeof(b));

    std::cout << a << '\n';
    std::cout << b << '\n';

    std::cout << "char:   " << alignof(char) << '\n';
    std::cout << "short:  " << alignof(short) << '\n';
    std::cout << "int:    " << alignof(int) << '\n';
    std::cout << "long:   " << alignof(long) << '\n';
    std::cout << "double: " << alignof(double) << '\n';
    std::cout << "pointer:" << alignof(void*) << '\n';
}