#include <iostream>
#include <string>
using namespace std;
 
int main() {
    string data, received;
    int h[8] = {0};
 
    cout << "Enter 4 data bits: ";
    cin >> data;
    if (data.length() != 4) {
        cout << "Enter exactly 4 bits.\n";
        return 0;
    }
 
    // Data positions: 3, 5, 6, 7
    h[3] = data[0] - '0';
    h[5] = data[1] - '0';
    h[6] = data[2] - '0';
    h[7] = data[3] - '0';
 
    // Even parity positions: 1, 2, 4
    h[1] = h[3] ^ h[5] ^ h[7];
    h[2] = h[3] ^ h[6] ^ h[7];
    h[4] = h[5] ^ h[6] ^ h[7];
 
    cout << "Generated code: ";
    for (int i = 1; i <= 7; i++) cout << h[i];
 
    cout << "\nEnter received 7-bit code: ";
    cin >> received;
    if (received.length() != 7) {
        cout << "Enter exactly 7 bits.\n";
        return 0;
    }
    for (int i = 1; i <= 7; i++) h[i] = received[i-1] - '0';
 
    int s1 = h[1] ^ h[3] ^ h[5] ^ h[7];
    int s2 = h[2] ^ h[3] ^ h[6] ^ h[7];
    int s4 = h[4] ^ h[5] ^ h[6] ^ h[7];
    int errorPosition = s1 + 2*s2 + 4*s4;
 
    if (errorPosition == 0) {
        cout << "No error detected.\n";
    } else {
        cout << "Error at bit position: " << errorPosition << "\n";
        h[errorPosition] = 1 - h[errorPosition];
        cout << "Corrected code: ";
        for (int i = 1; i <= 7; i++) cout << h[i];
        cout << "\n";
    }
    return 0;
}