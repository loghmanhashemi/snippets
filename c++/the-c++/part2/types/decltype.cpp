#include <vector>
template<class T>
class Matrix {
private:
    int rows_;
    int cols_;
    std::vector<T> data_;

public:
    Matrix(int rows, int cols)
        : rows_(rows), cols_(cols),
          data_(rows * cols) {}

    int rows() const { return rows_; }
    int cols() const { return cols_; }

    T& operator()(int i, int j) {
        return data_[i * cols_ + j];
    }

    const T& operator()(int i, int j) const {
        return data_[i * cols_ + j];
    }
};

template<class T, class U>
auto operator+(const Matrix<T>& a, const Matrix<U>& b) -> Matrix<decltype(T{}+U{})> 
//trailing return type.
{
    Matrix<decltype(T{} + U{})> res(a.rows(), a.cols());
    for (int i=0; i!=a.rows(); ++i)
         for (int j=0; j!=a.cols(); ++j)
            res(i,j) += a(i,j) + b(i,j);
    return res;
}
int main(){
    Matrix<int> a(2, 2);
    Matrix<double> b(2, 2);

    auto c = a + b;
}