#include<iostream>
using namespace std;
class father{
    protected:
    int fage;
    char fname[30];
    public:
    void get1(){
        cout<<"\n enter father's age and name :";
        cin>>fage>>fname;
    }
    void show1(){
        cout<<"\n father age : "<<fage;
        cout<<"\n father name : "<< fname;
    }
};
class son : public father{
    protected:
    int sage;
    char sname[30];
    public:
    void get2(){
        father :: get1();
        cout<<"\n enter son's age and name : ";
        cin>> sage>> sname;
    }
    void show2(){
        father::show1();
        cout<<"\n son age : "<<sage;
        cout<<"\n son name : "<<sname;
    } 
};
int main(){
    son s;
    s.get2();
    s.show2();
}