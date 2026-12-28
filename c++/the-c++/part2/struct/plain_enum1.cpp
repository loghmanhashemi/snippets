enum Traffic_light { red, yellow, green };
enum Warning { green1, yellow1, orange, red1 }; // fire alert levels
// error: two definitions of yellow (to the same value)
// error: two definitions of red (to different values)
Warning a1 = 7; // error : no int->Warning conversion. 
//Traditional enums can implicitly convert to integers, 
//but the reverse conversion is not allowed implicitly.
int a2 = green; // OK: green is in scope and converts to int
int a3 = Warning::green1; // OK: Warning->int conversion
Warning a4 = Warning::green1; // OK




void f(Traffic_light x)
{
    if (x == 9) { /* ... */ }
    if (x == red) { /* ... */ }
    if (x == Warning::red1) { /* ... */ }
    if (x == Traffic_light::red) { /* ... */ }
}

int main(){
    Traffic_light tl = Traffic_light::red;
    f(tl);
    return 1;
}