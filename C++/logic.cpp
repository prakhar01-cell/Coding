#include <iostream>
using namespace std ;
int main () {
    int b ,h , a;
    cout<< "Enter the value of Base \n";
    scanf << "%d", &b;
    cout << "Enter the value of Height";
    scanf << "%d",h;
    a = 1/2 * b* h;
    cout << "Area = %d", a;
    return 0;
}