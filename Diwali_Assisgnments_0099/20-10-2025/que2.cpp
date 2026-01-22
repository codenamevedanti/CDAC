//sum of first n odd numbers
#include<iostream>
using namespace std;
int main(){
    int n;
    int sum=0;
    cout<<"Enter the number to perform addition:";
    cin>>n;
        for(int i=1 ;i<=n;i++)
        {
            sum+= 2*i-1;
        }
        cout<<"The sum of first "<<n<<" odd numbers is:"<<sum<<endl;
    
    return 0;
}