#include <string>
#include <iostream>
using namespace std;
string f(string&& s) 
{
    if (s.size())
        s[0] = toupper(s[0]);
    return s;
}

int main(){
    string a = "A very large string...";
    cout << " a is: " << a << "\n"; 
    string b = std::move(a);// makes a null
    cout << "now a is: " << a << "\n"; 
    cout << " b is: " << b << "\n"; 
    string&& ref{f("hello")}; 
    cout << "ref: " << ref << "\n"; 
    string&& ref2 {"Oxford"};
    cout << "ref2: " << ref2;

}
