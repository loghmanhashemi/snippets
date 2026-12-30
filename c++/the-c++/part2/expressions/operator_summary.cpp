void f(int x, int y)
{
    int j = x = y; //ok
    int* p = &++x;  //ok
    int* q = &(x++); //error: x++ is not an lvalue (it is not the value stored in x)
    int* p2 = &(x>y?x:y); //ok
    int& r = (x<y)?x:1;   // error : 1 is not an lvalue
}