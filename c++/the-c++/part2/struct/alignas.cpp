#include <iostream>

int main()
{
    
    
    alignas(16) int x = 10;
    //means the address of x must be divisible by 16.
    
    alignas(1048576) int y = 10; 
    //means the address of x must be divisible by 1048576. (1024 * 1024)
    
    //Align that memory according to the alignment requirement of int.
    alignas(int) char buffer[sizeof(int)]; 

    std::cout << &x << '\n';
    std::cout << alignof(decltype(x)) << '\n';
    std::cout << &y << '\n';
    std::cout << alignof(decltype(y)) << '\n';
    return 0;
}
/*
0x7ffef05ffff0
4
0x7ffef0500000
4

*/
