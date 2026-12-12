
#include <iostream>
#include <initializer_list>
#include <type_traits>

int main() {
    auto a = 12345;
    auto b = 'c';

    auto x {12345};
    auto y {'c'};

    std::cout << std::boolalpha;

    std::cout << std::is_same_v<decltype(a), int> << '\n';
    std::cout << std::is_same_v<decltype(b), char> << '\n';

    std::cout << std::is_same_v<decltype(x),int> << '\n';
    std::cout << std::is_same_v<decltype(y),char> << '\n';

    auto xx = {12345};
    std::cout << std::is_same_v<decltype(xx),std::initializer_list<int>> << '\n';


}

/*
true
true
true
true
true
*/
