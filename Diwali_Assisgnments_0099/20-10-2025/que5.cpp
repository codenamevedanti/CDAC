//reverse a number
#include<iostream>
using namespace std;
int main(){
    int n,reversed=0,remainder;
    cout<<"enter a number to reverse:";
    cin>>n;
    while(n!=0){
        remainder=n%10;
      reversed=reversed*10 +remainder;
      n=n/10;
      }
      
     
    cout<<"The reverse of a number is:"<<reversed<<endl;
    return 0;
    

}