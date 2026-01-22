#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;
    cout << "Enter n: ";
    cin >> n;

    vector<int> arr(n); 
    cout << "Enter elements: ";
    for(int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    int totalSum = (n * (n + 1)) / 2; 
    int arraySum = 0;

    for(int i = 0; i < n; i++) {
        arraySum += arr[i];
    }

    int missingNumber = totalSum - arraySum;

    cout << "Missing Number is: " << missingNumber << endl;
    return 0;
}
