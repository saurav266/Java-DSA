// write a program int c++ to enter name of books ,year of publishing and price and name of author using class or object
// write a program to find area of a circle using inline fumction
// write a program to illustrate single inheritance
// write a program to illustrate destructor
#include<iostream>
using namespace std;
class book{
    public:
    char name[50];
    int year;
    int price;
    char auth[50];
    void input(){
        cout<<"Enter name of book";
        cin>>name;
        cout<<"enter year of published";
        cin>>year;
        cout<<"enter price : ";
        cin>>price;
        cout<<"Enter name of author";
        cin>>auth;

    }
    void show(){
        cout<<"Name of book :"<<name<<endl;
        cout<<"year :"<<year<<endl;
        cout<<"price of book"<<price;
        cout<<"name of author"<<auth;
    }

};
int main(){
    book s;
    s.input();
    s.show();
}