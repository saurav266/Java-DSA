#include<iostream>
using namespace std;
class circle{
    public:
    float r;
   
    inline int area(int r){
        float a=3.14*r*r;
        cout<<a;
    }
};
int main(){
    circle c;
    c.area(3);
}