// print multiplication table of a number
#include<iostream>
using namespace std;
int main(){
int n,mul;
    cout<<"Enter the number to print the table:" ;
    cin>>n;
     cout<<"The multiplication table is :"<<endl;
    for(int i=1;i<=10;i++){
          mul=n*i;
           cout<<n<<"*"<<i<<"="<<mul;
           cout<<endl;
         
    }
    return 0;

}
    
