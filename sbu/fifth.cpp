#include<iostream>
using namespace std;
class num{
    public:
    int x;

    num(){
        cout<<"contructor is created"<<endl;

    }
~num(){
    cout<<"destructor";
}
    
};
int main(){
    num n;
}