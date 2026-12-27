//It is possible to declare an enum class without defining it (§6.3) until later. For example:
enum class Color_code : char;
void foobar(Color_code∗ p);
// ...
enum class Color_code : char {
    red, yellow, green, blue
};

enum class Flag : char{ x=1, y=2, z=4, e=8 };
Flag f0 {}; // f0 gets the default value 0
Flag f1 = 5; // type error: 5 is not of type Flag
Flag f2 = Flag{5}; // error : no narrowing conversion to an enum class
Flag f3 = static_cast<Flag>(5); // brute force
Flag f4 = static_cast<Flag>(999);// error : 999 is not a char value (maybe not caught)
int i = static_cast<int>(Flag::y);// i becomes 2
char c = static_cast<char>(Flag::e); // c becomes 8
int main(){
    
}





