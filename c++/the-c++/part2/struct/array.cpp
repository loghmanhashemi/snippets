#include <cstddef>
struct Point {
    int x,y;
};
struct Array {
    Point elem[3];
};
template<typename T, size_t N >
struct array { // simplified (see §34.2.1)
    T elem[N];
    T* begin() noexcept { return elem; }
    const T* begin() const noexcept {return elem; }
    T* end() noexcept { return elem+N; }
    const T* end() const noexcept { return elem+N; }
    constexpr size_t size() noexcept;
    T& operator[](size_t n) { return elem[n]; }
    const T& operator[](size_t n) const { return elem[n]; }
    T * data() noexcept { return elem; }
    const T * data() const noexcept { return elem; }
    // ...
};
int main(){
    Point points[3] {{1,2},{3,4},{5,6}};
    int x2 = points[2].x;
    
    Array points2 {{{1,2},{3,4},{5,6}}};
    int y2 = points2.elem[2].y;

    Point point1[] = {{1,2},{3,4},{5,6}};
    array<Point,3> point2 = {{{1,2},{3,4},{5,6}}};
   
}