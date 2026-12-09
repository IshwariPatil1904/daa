
#include <iostream>
#include <string>
using namespace std;

void unipolar(string bits) {
    cout << "\nUnipolar NRZ\n";
    for (char b : bits) {
        if (b == '1')
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
    for (char b : bits) {
        if (b == '0')
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
}

void nrzl(string bits) {
    cout << "\nPolar NRZ-L\n";
    for (char b : bits) {
        if (b == '0')
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
    for (char b : bits) {
        if (b == '1')
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
}

void nrzi(string bits) {
    cout << "\nPolar NRZ-I\n";
    bool high = true;
    for (char b : bits) {
        if (b == '1')
            high = !high;
        if (high)
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
    high = true;
    for (char b : bits) {
        if (b == '1')
            high = !high;
        if (!high)
            cout << "___ ";
        else
            cout << "    ";
    }
    cout << "\n";
}

void bipolarAMI(string bits) {
    cout << "\nBipolar AMI\n";
    bool pos = true;
    for (char b : bits) {
        if (b == '1') {
            if (pos)
                cout << "___ ";
            else
                cout << "    ";
            pos = !pos;
        }
        else
            cout << "    ";
    }
    cout << "\n";
    pos = true;
    for (char b : bits) {
        if (b == '1') {
            if (!pos)
                cout << "___ ";
            else
                cout << "    ";
            pos = !pos;
        }
        else
            cout << "    ";
    }
    cout << "\n";
}

void manchester(string bits) {
    cout << "\nManchester Encoding\n";
    for (char b : bits) {
        if (b == '0')
            cout << "__  ";
        else
            cout << "  __";
    }
    cout << "\n";
    for (char b : bits) {
        if (b == '0')
            cout << "  __";
        else
            cout << "__  ";
    }
    cout << "\n";
}

void diffManchester(string bits) {
    cout << "\nDifferential Manchester\n";
    bool high = false;
    for (char b : bits) {
        if (b == '0')
            high = !high;
        if (high)
            cout << "__  ";
        else
            cout << "  __";
        high = !high;
    }
    cout << "\n";
    high = false;
    for (char b : bits) {
        if (b == '0')
            high = !high;
        if (!high)
            cout << "__  ";
        else
            cout << "  __";
        high = !high;
    }
    cout << "\n";
}

int main() {
    string bits;
    cout << "Enter binary data: ";
    cin >> bits;

    for (char b : bits) {
        if (b != '0' && b != '1') {
            cout << "Invalid binary input!";
            return 0;
        }
    }

    cout << "\nInput Data: " << bits << "\n";
    unipolar(bits);
    nrzl(bits);
    nrzi(bits);
    bipolarAMI(bits);
    manchester(bits);
    diffManchester(bits);

    return 0;
}
