int main(){
    int x = 10;
    const int& r1 = x;  // OK
    const int& r2 = 20; // OK
    /*
    equivalent to:
    const int temporary = 20;
    const int& r2 = temporary;
    */
}