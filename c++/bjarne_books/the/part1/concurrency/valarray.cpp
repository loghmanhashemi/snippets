#include <valarray>
void f(std::valarray<double>& a1,
       std::valarray<double>& a2)
{
    std::valarray<double> a = a1 * 3.14 + a2 / a1;
    a2 += a1 * 3.14;
    a = abs(a);
    double d = a2[7];
}
int main(){
    std::valarray<double> a1 = {1, 2, 3};
    std::valarray<double> a2 = {4, 5, 6};
    f(a1,a2);
}