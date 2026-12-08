#include <iostream>
#include <string>
using namespace std;
 
string divideCRC(string bits, const string& generator) {
    int n = generator.length();
    for (int i = 0; i <= (int)bits.length() - n; i++) {
        if (bits[i] == '1') {
            for (int j = 0; j < n; j++)
                bits[i+j] = (bits[i+j] == generator[j]) ? '0' : '1';
        }
    }
    return bits.substr(bits.length() - n + 1);
}
 
int main() {
    string data, generator;
    cout << "Enter data bits: ";
    cin >> data;
    cout << "Enter generator bits: ";
    cin >> generator;
 
    if (generator.length() < 2 || generator[0] != '1') {
        cout << "Invalid generator.\n";
        return 0;
    }
 
    string padded = data + string(generator.length()-1, '0');
    string remainder = divideCRC(padded, generator);
    string codeword = data + remainder;
 
    cout << "CRC remainder: " << remainder << "\n";
    cout << "Transmitted codeword: " << codeword << "\n";
 
    string received;
    cout << "Enter received codeword: ";
    cin >> received;
    if (received.length() < generator.length()) {
        cout << "Received word is too short.\n";
        return 0;
    }
 
    string check = divideCRC(received, generator);
    bool error = false;
    for (char bit : check) if (bit == '1') error = true;
 
    if (error) cout << "Error detected.\n";
    else cout << "No error detected (zero remainder).\n";
    return 0;
}