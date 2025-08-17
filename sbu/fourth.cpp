#include <iostream>
using namespace std;

class Point {
private:
    int x, y;

public:
   
    Point(int x1, int y1) {
        x = x1;
        y = y1;
    }

    
    
    
    void display() {
        cout << "x: " << x << ", y: " << y << endl;
    }
};

int main() {
    Point p1(10, 15);  
    Point p2 = p1;    

    cout << "Point p1: ";
    p1.display();
    cout << "Point p2: ";
    p2.display();

    return 0;
}
