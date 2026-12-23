
#include <iostream>
#include <cstring>
#include <type_traits>
#include <algorithm>

using namespace std;

struct Point {
    int x;
    int y;
};

struct Person {
    int age;

    Person& operator=(const Person& other) {
        cout << "Custom assignment operator called\n";
        age = other.age;
        return *this;
    }
};

// Generic optimized copy function
template<typename T>
void mycopy(T* to, const T* from, int count)
{
    if constexpr (is_trivially_copyable_v<T>) {
        cout << "Using memcpy()...\n";
        memcpy(to, from, count * sizeof(T));
    }
    else {
        cout << "Using element-by-element copying...\n";

        for (int i = 0; i != count; ++i) {
            to[i] = from[i];
        }
    }
}

int main()
{
    // --------------------------------
    // 1. Check type properties
    // --------------------------------

    cout << boolalpha;

    cout << "Point properties:\n";
    cout << "Trivially copyable: "
         << is_trivially_copyable_v<Point> << '\n';

    cout << "Standard layout: "
         << is_standard_layout_v<Point> << '\n';

    cout << "Trivial: "
         << is_trivial_v<Point> << "\n\n";

    cout << "Person properties:\n";
    cout << "Trivially copyable: "
         << is_trivially_copyable_v<Person> << '\n';

    cout << "Standard layout: "
         << is_standard_layout_v<Person> << '\n';

    cout << "Trivial: "
         << is_trivial_v<Person> << "\n\n";

    // --------------------------------
    // 2. Copy Point objects
    // --------------------------------

    Point source[] = {
        {10, 20},
        {30, 40},
        {50, 60}
    };

    Point destination[3]{};

    cout << "Copying Point array:\n";

    mycopy(destination, source, 3);

    for (const auto& p : destination) {
        cout << "x = " << p.x
             << ", y = " << p.y << '\n';
    }

    // --------------------------------
    // 3. Copy Person objects
    // --------------------------------

    Person people[] = {
        {25},
        {30},
        {40}
    };

    Person copied_people[3]{};

    cout << "\nCopying Person array:\n";

    mycopy(copied_people, people, 3);

    for (const auto& p : copied_people) {
        cout << "Age = " << p.age << '\n';
    }

    return 0;
}
/*
output:


Point properties:
Trivially copyable: true
Standard layout: true
Trivial: true

Person properties:
Trivially copyable: false
Standard layout: true
Trivial: false

Copying Point array:
Using memcpy()...
x = 10, y = 20
x = 30, y = 40
x = 50, y = 60

Copying Person array:
Using element-by-element copying...
Custom assignment operator called
Custom assignment operator called
Custom assignment operator called
Age = 25
Age = 30
Age = 40
loghman@asus

*/