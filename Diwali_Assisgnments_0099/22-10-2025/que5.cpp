//find the lcm and gcd of a given number

#include<iostream>
using namespace std;

int HCF(int a,int b){
    while(b!=0){
        int temp=b;
        b=a%b;
        a=temp;

    }
    return a;
}

int LCM(int a,int b){
    return (a*b)/HCF(a,b);
}
int main(){
int n1,n2;
cout<<"Enter two numbers";
cin>>n1>>n2;

int hcf=HCF(n1,n2);
int lcm=LCM(n1,n2);

cout<<"HCF of "<<n1<<" and"<<n2<<"is :"<<hcf<<endl;
cout<<"LCM of "<<n1<<" and"<<n2<<"is :"<<lcm<<endl;
return 0;


}
