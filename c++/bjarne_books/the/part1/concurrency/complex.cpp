
#include <iostream>
#include <complex>

int main()
{
    std::complex<float> fl(3.0f, 4.0f);
    std::complex<double> db(2.0, 5.0);

    // Convert float complex to double complex
    std::complex<long double> ld{
        std::complex<double>(fl) + std::sqrt(db)
    };

    db += std::complex<double>(fl) * 3.0;

    fl = std::pow(1.0f / fl, 2);

    std::cout << "ld = " << ld << '\n';
    std::cout << "db = " << db << '\n';
    std::cout << "fl = " << fl << '\n';
}
/*
ld = (4.92161,5.30099)
db = (11,17)
fl = (-0.0112,-0.0384)

*/