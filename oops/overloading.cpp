#include<iostream>
using namespace std;
class complex{
    public:
    int real;
    int img;
    complex(int real,int img){
        this->real = real;
        this->img= img;
    }
    complex operator + (complex &c){
        return complex(this->real + c.real,this->img + c.img);
    }
    void output(){
        cout<<real<<" + "<<img<<"i"<<endl;
    }
};
int main(){
    complex c1(4,5);
    complex c2(3,4);

    complex c3 = c1+c2;

    c3.output();
}