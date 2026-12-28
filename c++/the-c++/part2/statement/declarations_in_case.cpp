/*
- x was declared but never initialized.
- y was initialized to 3, but its initialization was bypassed.
- s is a string object whose initialization was bypassed.
*/
#include <string>
void f(int i)
{
    switch (i) {
        case 0:
            int x;
            int y = 3;
            std::string s;
        case 1:
            ++x;
            ++y;
            s = "nasty!";
    }
}
int main(){
    f(0);
}