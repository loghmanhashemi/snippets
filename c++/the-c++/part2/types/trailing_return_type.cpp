

//  C++11: Introduced trailing return types (auto ... -> type).
template<typename T, typename U>
auto add1(T a, U b) -> decltype(a + b)
{
    return a + b;
}

// C++14: Introduced automatic return type deduction for ordinary functions.
template<typename T, typename U>
auto add2(T a, U b)
{
    return a + b;
}
//Lambda without trailing return type
auto add3 = [](int a, int b) {
    return a + b;
};
//Lambda with trailing return type
auto add4 = [](int a, int b) -> int {
    return a + b;
};
int main(){
    
}