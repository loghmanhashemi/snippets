
#include <iostream>
#include <type_traits>

enum class Printer_flags {
    acknowledge  = 1,
    paper_empty  = 2,
    busy         = 4,
    out_of_black = 8,
    out_of_color = 16
};

constexpr Printer_flags operator|(
    Printer_flags a, Printer_flags b)
{
    using T = std::underlying_type_t<Printer_flags>;

    return static_cast<Printer_flags>(
        static_cast<T>(a) | static_cast<T>(b)
    );
}

constexpr Printer_flags operator&(
    Printer_flags a, Printer_flags b)
{
    using T = std::underlying_type_t<Printer_flags>;

    return static_cast<Printer_flags>(
        static_cast<T>(a) & static_cast<T>(b)
    );
}

void g(Printer_flags x)
{
    //Even though 24 isn't explicitly declared in the enum, 
    //it is a valid value for this enum's underlying integer representation.
    //Important: switch performs exact-value matching, not bit-presence matching.
    //So switch case works too
    if (x == (Printer_flags::out_of_black |
              Printer_flags::out_of_color))
    {
        std::cout << "Out of black AND color\n";
    }
    else if ((x & Printer_flags::busy) == Printer_flags::busy)
    {
        std::cout << "Printer is busy\n";
    }
    else if ((x & Printer_flags::paper_empty) ==
             Printer_flags::paper_empty)
    {
        std::cout << "Paper is empty\n";
    }
}

void g2(Printer_flags x)
{
    switch (x) {
        case Printer_flags::acknowledge:
        // ...
        break;
        case Printer_flags::busy:
        // ...
        break;
        case Printer_flags::out_of_black:
        // ...
        break;
        case Printer_flags::out_of_color:
        // ...
        break;
        case Printer_flags::out_of_black&Printer_flags::out_of_color:
        // we are out of black *and* out of color
        // ...
        break;
        }
        // ...
}
int main()
{
    auto status = Printer_flags::out_of_black |
                  Printer_flags::out_of_color;

    g(status);
   
}
//Out of black AND color
