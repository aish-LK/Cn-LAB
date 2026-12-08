
#include <iostream>
#include <string>
using namespace std;

int main() {
    string bits;
    int choice;

    cout << "Enter binary data: ";
    cin >> bits;

    
    for (char bit : bits) {
        if (bit != '0' && bit != '1') {
            cout << "Invalid binary data!";
            return 0;
        }
    }

    do {
        cout << "\n\n1. Unipolar NRZ";
        cout << "\n2. Polar NRZ";
        cout << "\n3. NRZ Inverted";
        cout << "\n4. Bipolar Encoding";
        cout << "\n5. Manchester Encoding";
        cout << "\n6. Differential Manchester Encoding";
        cout << "\n0. Exit";

        cout << "\nEnter your choice: ";
        cin >> choice;

        switch (choice) {

            case 1:
                cout << "\nUnipolar NRZ:\n";
                for (char bit : bits)
                    cout << (bit == '1' ? "+V " : "0 ");
                break;

            case 2:
                cout << "\nPolar NRZ:\n";
                for (char bit : bits)
                    cout << (bit == '1' ? "+V " : "-V ");
                break;

            case 3: {
                cout << "\nNRZ Inverted:\n";
                int level = -1;

                for (char bit : bits) {
                    if (bit == '1')
                        level = -level;

                    cout << (level == 1 ? "+V " : "-V ");
                }
                break;
            }

            case 4: {
                cout << "\nBipolar Encoding:\n";
                int level = -1;

                for (char bit : bits) {
                    if (bit == '0') {
                        cout << "0 ";
                    } else {
                        level = -level;
                        cout << (level == 1 ? "+V " : "-V ");
                    }
                }
                break;
            }

            case 5:
                cout << "\nManchester Encoding:\n";

                for (char bit : bits) {
                    if (bit == '0')
                        cout << "[+V,-V] ";
                    else
                        cout << "[-V,+V] ";
                }
                break;

            case 6: {
                cout << "\nDifferential Manchester Encoding:\n";

                int first = 1;
                int second = -1;

                for (char bit : bits) {
                    if (bit == '0') {
                        first = -first;
                        second = -second;
                    }

                    cout << "[";
                    cout << (first == 1 ? "+V" : "-V");
                    cout << ",";
                    cout << (second == 1 ? "+V" : "-V");
                    cout << "] ";

                    int temp = first;
                    first = second;
                    second = temp;
                }
                break;
            }

            case 0:
                cout << "\nProgram ended.";
                break;

            default:
                cout << "\nInvalid choice!";
        }

    } while (choice != 0);

    return 0;
}
