#include <iostream>
#include <initializer_list>

class MyArray
{
public:
    MyArray(std::initializer_list<int> values)
    {
        for (int value : values)
            std::cout << value << " ";
    }
};

int main()
{
    MyArray arr{10, 20, 30, 40};
}