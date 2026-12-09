#include <iostream> 
#include <string> 
using namespace std; 
 
bool isBinary(string s) 
{ 
    if (s.length() == 0) 
        return false; 
 
    for (int i = 0; i < s.length(); i++) 
    { 
        if (s[i] != '0' && s[i] != '1') 
            return false; 
    } 
 
    return true; 
} 
 
string mod2Division(string dividend, string divisor) 
{ 
    string temp = dividend; 
 
    int divisorLength = divisor.length(); 
 
    for (int i = 0; i <= temp.length() - divisorLength; i++) 
    { 
        if (temp[i] == '1') 
        { 
            for (int j = 0; j < divisorLength; j++) 
            { 
                if (temp[i + j] == divisor[j]) 
                    temp[i + j] = '0'; 
                else 
                    temp[i + j] = '1'; 
            } 
        } 
    } 
 
    return temp.substr(temp.length() - divisorLength + 1); 
} 
 
bool isZero(string remainder) 
{ 
    for (int i = 0; i < remainder.length(); i++) 
    { 
        if (remainder[i] == '1') 
            return false; 
    } 
 
    return true; 
} 
 
int main() 
{ 
    string data; 
    string polynomial; 
    string appendedData; 
    string crc; 
    string transmittedData; 
    string receivedData; 
    string receiverRemainder; 
 
    cout << "CRC ERROR DETECTION\n"; 
 
    cout << "Enter binary data: "; 
    cin >> data; 
 
    while (!isBinary(data)) 
    { 
        cout << "\nInvalid input!"; 
        cout << "\nEnter only binary data (0 and 1): "; 
        cin >> data; 
    } 
 
    cout << "Enter generator polynomial: "; 
    cin >> polynomial; 
 
    while (!isBinary(polynomial) || 
           polynomial.length() < 2 || 
           polynomial[0] != '1' || 
           polynomial[polynomial.length() - 1] != '1' || 
           polynomial.length() > data.length()) 
    { 
        cout << "\nInvalid generator polynomial!"; 
        cout << "\nEnter a valid binary polynomial: "; 
        cin >> polynomial; 
    } 
 
    int crcLength = polynomial.length() - 1; 
 
    appendedData = data; 
 
    for (int i = 0; i < crcLength; i++) 
    { 
        appendedData += '0'; 
    } 
 
    crc = mod2Division(appendedData, polynomial); 
 
    transmittedData = data + crc; 
 
    cout << "TRANSMITTER SIDE\n"; 
 
    cout << "Original Data        : " << data << endl; 
    cout << "Generator Polynomial : " << polynomial << endl; 
    cout << "CRC Length           : " << crcLength << endl; 
    cout << "Appended Data         : " << appendedData << endl; 
    cout << "CRC Remainder         : " << crc << endl; 
    cout << "Transmitted Data      : " << transmittedData << endl; 
 
    cout << "RECEIVER SIDE\n"; 
 
    cout << "Enter received data: "; 
    cin >> receivedData; 
 
    while (!isBinary(receivedData)) 
    { 
        cout << "\nInvalid input!"; 
        cout << "\nEnter only binary data (0 and 1): "; 
        cin >> receivedData; 
    } 
 
    receiverRemainder = mod2Division(receivedData, polynomial); 
 
    cout << "\nReceived Data         : " << receivedData << endl; 
    cout << "Generator Polynomial  : " << polynomial << endl; 
    cout << "Receiver Remainder    : " << receiverRemainder << endl; 
 
    if (isZero(receiverRemainder)) 
    { 
        cout << "\nSTATUS: NO ERROR DETECTED\n"; 
        cout << "The received data is error-free.\n"; 
    } 
    else 
    { 
        cout << "\nSTATUS: ERROR DETECTED\n"; 
        cout << "The received data contains an error.\n"; 
    } 
 
    return 0; 
}