

#include <iostream>
using namespace std;

class Sensor
{
public:
 Sensor()
 {
 cout << "Default ";
 }
 Sensor(int id)
 {
 cout << "Parameterized ";
 }
 Sensor& operator=(const Sensor& other)
 {
 cout << "Assignment ";
 return *this;
 }
 ~Sensor()
 {
 cout << "Destructor ";
 }
};

class Camera
{
 Sensor sensor;

public:
 Camera() 
 {
 sensor = Sensor(10);
 cout<<"Bye ";
 }
};

int main()
{
 Camera cam;
}

// What will be the output?