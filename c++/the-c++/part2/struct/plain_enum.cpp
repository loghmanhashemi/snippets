enum Traffic_light { red, yellow, green };
enum Warning { green, yellow, orange, red }; // fire alert levels
// error: two definitions of yellow (to the same value)
// error: two definitions of red (to different values)
Warning a1 = 7; // error : no int->Warning conversion
int a2 = green; // OK: green is in scope and converts to int
int a3 = Warning::green; // OK: Warning->int conversion
Warning a4 = Warning::green; // OK




void f(Traffic_light x)
{
    if (x == 9) { /* ... */ }
    if (x == red) { /* ... */ }
    if (x == Warning::red) { /* ... */ }
    if (x == Traffic_light::red) { /* ... */ }
}


enum Color_code : char;
// declaration
void foobar(Color_code∗ p); // use of declaration
// ...
enum Color_code : char { red, yellow, green, blue }; // definition