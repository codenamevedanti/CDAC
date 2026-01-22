//to perform the sum of the number
#include<iostream>
using namespace std;
int main(){
    int num,sum=0;
    cout<<"Enter the number:"<<endl;
    cin>>num;
while(num!=0){
    sum +=num%10;

    num=num/10;

}
cout<<"The sum is: "<<sum<<endl;
return 0;
}