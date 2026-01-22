// Check if a number is an Armstrong number
#include <iostream>
#include <cmath>
using namespace std;

int main() {
    int n, sum = 0, original, temp, digits = 0;

    cout << "Enter the number: ";
    cin >> n;

    original = n;
    temp = n;

    
    while (temp != 0) {
        temp = temp / 10;
        digits++;
    }

    temp = n;

    while (temp != 0) {
        int digit = temp % 10;
        sum += pow(digit, digits);
        temp = temp / 10;
    }

    
    if (sum == original)
        cout << original << " is an Armstrong number." << endl;
    else
        cout << original << " is not an Armstrong number." << endl;

    return 0;
}
