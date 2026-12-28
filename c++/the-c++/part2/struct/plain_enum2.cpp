

enum Color_code : char;
// declaration
void foobar(Color_code* p); // use of declaration
// ...
enum Color_code : char { red, yellow, green, blue }; // definition
//We use that when all we need is a set of integer constants, 
//rather than a type to use for variables
enum { arrow_up=1, arrow_down, arrow_sideways };
