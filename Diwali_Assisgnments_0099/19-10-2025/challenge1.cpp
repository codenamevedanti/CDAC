//to find the  length of longest string in array.
#include <iostream>
#include<string>
using namespace std;

int main() {
    string arr[] = {"Mumbai", "delhi", "banglore", "varanasi"};
    int n = 4;
    int maxLen = 0;
    string longstring;

    for (int i = 0; i < n; ++i) {
        if (arr[i].length() > maxLen)
            maxLen = arr[i].length();
            longstring=arr[i];
    }

    cout << "Longest length of the string is: " << maxLen <<endl<<" \n and the string is :"<<longstring<< endl;
    return 0;
}
