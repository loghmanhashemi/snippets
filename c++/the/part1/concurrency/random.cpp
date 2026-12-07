
#include <iostream>
#include <random>
#include <functional>

using my_engine = std::mt19937;

// Random engine
std::random_device rd;
my_engine re{rd()};

// 1. Uniform integer: integers from 1 to 6
std::uniform_int_distribution<> uniform_int{1, 6};

// 2. Uniform real: floating-point numbers from 0.0 to 1.0
std::uniform_real_distribution<double> uniform_real{0.0, 1.0};

// 3. Normal distribution: mean = 0, standard deviation = 1
std::normal_distribution<double> normal{0.0, 1.0};

// 4. Exponential distribution: lambda = 2
std::exponential_distribution<double> exponential{2.0};

// 5. Bernoulli distribution: probability of true = 0.7
std::bernoulli_distribution bernoulli{0.7};

// 6. Poisson distribution: average number of events = 4
std::poisson_distribution<int> poisson{4.0};

// 7. Binomial distribution: 10 trials, probability = 0.5
std::binomial_distribution<int> binomial{10, 0.5};

// 8. Gamma distribution: alpha = 2, beta = 2
std::gamma_distribution<double> gamma_dist{2.0, 2.0};

// 9. Weibull distribution: a = 2, b = 3
std::weibull_distribution<double> weibull{2.0, 3.0};

// 10. Geometric distribution: probability = 0.3
std::geometric_distribution<int> geometric{0.3};

// 11. Negative binomial distribution: k = 5, p = 0.5
std::negative_binomial_distribution<int> negative_binomial{5, 0.5};

int main()
{
    constexpr int samples = 5;

    std::cout << "Uniform integer [1,6]:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << uniform_int(re) << ' ';

    std::cout << "\n\nUniform real [0,1]:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << uniform_real(re) << ' ';

    std::cout << "\n\nNormal distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << normal(re) << ' ';

    std::cout << "\n\nExponential distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << exponential(re) << ' ';

    std::cout << "\n\nBernoulli distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << bernoulli(re) << ' ';

    std::cout << "\n\nPoisson distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << poisson(re) << ' ';

    std::cout << "\n\nBinomial distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << binomial(re) << ' ';

    std::cout << "\n\nGamma distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << gamma_dist(re) << ' ';

    std::cout << "\n\nWeibull distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << weibull(re) << ' ';

    std::cout << "\n\nGeometric distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << geometric(re) << ' ';

    std::cout << "\n\nNegative binomial distribution:\n";
    for (int i = 0; i < samples; ++i)
        std::cout << negative_binomial(re) << ' ';

    std::cout << '\n';
}
/*

Uniform integer [1,6]:
3 3 6 2 6 

Uniform real [0,1]:
0.070583 0.75826 0.666301 0.799488 0.704194 

Normal distribution:
-1.53654 -0.883871 1.6245 -0.0771543 -0.09572 

Exponential distribution:
1.14485 0.979684 0.745538 0.785143 0.117626 

Bernoulli distribution:
1 1 1 0 1 

Poisson distribution:
5 3 2 3 1 

Binomial distribution:
7 7 4 5 7 

Gamma distribution:
1.22074 7.73599 3.33955 7.58978 1.59377 

Weibull distribution:
3.08351 2.71961 0.963388 2.39779 0.354945 

Geometric distribution:
4 1 3 3 2 

Negative binomial distribution:
3 6 7 5 0 


*/