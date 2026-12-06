
#include <iostream>
#include <limits>

using namespace std;

// Compile-time assertion: check whether char is signed
static_assert(
    numeric_limits<char>::is_signed,
    "unsigned characters!"
);

// Compile-time assertion: check whether int can hold 100000
static_assert(
    100000 < numeric_limits<int>::max(),
    "small ints!"
);

int main()
{
    // Maximum and minimum values of int
    cout << "Maximum int: "
         << numeric_limits<int>::max() << endl;

    cout << "Minimum int: "
         << numeric_limits<int>::min() << endl;

    // Maximum value of float
    cout << "Maximum float: "
         << numeric_limits<float>::max() << endl;

    // Maximum value of double
    cout << "Maximum double: "
         << numeric_limits<double>::max() << endl;

    // Check whether char is signed
    cout << "Is char signed? "
         << boolalpha
         << numeric_limits<char>::is_signed
         << endl;

    // Number of bits used for int values
    cout << "Int digits: "
         << numeric_limits<int>::digits << endl;

    cout << "\nAll static_assert checks passed!" << endl;

    return 0;
}
/*

Maximum int: 2147483647
Minimum int: -2147483648
Maximum float: 3.40282e+38
Maximum double: 1.79769e+308
Is char signed? true
Int digits: 31

All static_assert checks passed!

*/