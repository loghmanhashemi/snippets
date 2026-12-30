
#include <iostream>
#include <cstdlib>
using namespace std;

class MyClass {
public:
    int data;

    // Overloading new operator
    void* operator new(size_t size) {
        cout << "Overloaded new operator called" << endl;

        void* ptr = malloc(size);

        if (ptr == nullptr) {
            throw bad_alloc();
        }

        return ptr;
    }

    // Overloading delete operator
    void operator delete(void* ptr) {
        cout << "Overloaded delete operator called" << endl;

        free(ptr);
    }

    void display() {
        cout << "Data = " << data << endl;
    }
};

int main() {
    // Calls overloaded new
    MyClass* obj = new MyClass();

    obj->data = 100;
    obj->display();

    // Calls overloaded delete
    delete obj;

    return 0;
}
