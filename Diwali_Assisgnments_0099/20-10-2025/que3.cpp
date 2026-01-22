//check whwther the number is palindrome
#include<iostream>
using namespace std;
int main()
{
    int n,reversed=0,original,remainder;
    cout<<"Enter  the number to check  its palindrome: ";
    cin>>n;
    original=n;

    while(n != 0){
        remainder =n %10;
        reversed=reversed *10 + remainder;
        n=n/10;

    }

    if(original ==reversed){
        cout<<original<<" is a palindrome."<<endl;

    }
    else{
        cout<<original<<" is not a palindrome."<<endl;
    }
    return 0;

}
