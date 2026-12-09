#include <iostream> 
#include <string> 
using namespace std; 
 
int main() { 
    string data; 
     
    cout << "Enter 4-bit data: "; 
    cin >> data; 
 
    if (data.length() != 4) { 
        cout << "Enter exactly 4 bits.\n"; 
        return 0; 
    } 
 
    int h[8]; 
 
    int d1 = data[0] - '0'; 
    int d2 = data[1] - '0'; 
    int d3 = data[2] - '0'; 
    int d4 = data[3] - '0'; 
 
    h[3] = d1; 
    h[5] = d2; 
    h[6] = d3; 
    h[7] = d4; 
 
    h[1] = h[3] ^ h[5] ^ h[7]; 
    h[2] = h[3] ^ h[6] ^ h[7]; 
    h[4] = h[5] ^ h[6] ^ h[7]; 
 
    cout << "Generated Hamming Code: "; 
    for (int i = 1; i <= 7; i++) 
        cout << h[i]; 
 
    string received; 
    cout << "\nEnter received 7-bit code: "; 
    cin >> received; 
 
    if (received.length() != 7) { 
        cout << "Enter exactly 7 bits.\n"; 
        return 0; 
    } 
 
    int r[8]; 
 
    for (int i = 1; i <= 7; i++) 
        r[i] = received[i - 1] - '0'; 
 
    int s1 = r[1] ^ r[3] ^ r[5] ^ r[7]; 
    int s2 = r[2] ^ r[3] ^ r[6] ^ r[7]; 
    int s4 = r[4] ^ r[5] ^ r[6] ^ r[7]; 
 
    int errorPosition = s1 + 2 * s2 + 4 * s4; 
 
    if (errorPosition == 0) { 
        cout << "\nNo error detected."; 
    } else { 
        cout << "\nError detected at position: " << errorPosition; 
 
        r[errorPosition] ^= 1; 
 
        cout << "\nCorrected Hamming Code: "; 
        for (int i = 1; i <= 7; i++) 
            cout << r[i]; 
    } 
 
    cout << "\nOriginal 4-bit data: "; 
    cout << r[3] << r[5] << r[6] << r[7]; 
 
    return 0; 
}