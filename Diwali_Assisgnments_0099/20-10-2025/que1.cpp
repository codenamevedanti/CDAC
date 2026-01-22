//sum of first n even numbers
#include<iostream>
using namespace std;
int main(){
    int n;
    int sum=0;
    cout<<"Enter the number to perform addition:";
    cin>>n;
    if (n%2 == 0){
        for(int i=0 ;i<=n;i++)
        {
            sum+= 2*i;
        }
        cout<<"The sum of first "<<n<<" even numbers is:"<<sum<<endl;
    }
    return 0;
}