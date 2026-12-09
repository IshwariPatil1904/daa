# Computer Networks Lab Manual (Experiments 1–19)

## Table of Contents

1. [Experiment 1 – Line Encoding (C++)](#experiment-1--line-encoding-c)
2. [Experiment 2 – Small Wired Network, VLAN, Switch & Router Configuration](#experiment-2--small-wired-network-vlan-switch--router-configuration)
3. [Experiment 3 – Hamming Code Error Detection and Correction (C++)](#experiment-3--hamming-code-error-detection-and-correction-c)
4. [Experiment 4 – CRC Error Detection (C++)](#experiment-4--crc-error-detection-c)
5. [Experiment 5 – One-Bit / Stop-and-Wait ARQ (Java)](#experiment-5--one-bit--stop-and-wait-arq-java)
6. [Experiment 6 – Go-Back-N Sliding Window Protocol (Java)](#experiment-6--go-back-n-sliding-window-protocol-java)
7. [Experiment 7 – Selective Repeat Sliding Window Protocol (Java)](#experiment-7--selective-repeat-sliding-window-protocol-java)
8. [Experiment 8 – Single-Area OSPFv2 Dynamic Routing](#experiment-8--single-area-ospfv2-dynamic-routing)
9. [Experiment 9 – RIPv2 Dynamic Routing](#experiment-9--ripv2-dynamic-routing)
10. [Experiment 10 – TCP Text Communication and File Transfer (Java)](#experiment-10--tcp-text-communication-and-file-transfer-java)
11. [Experiment 11 – TCP Arithmetic and Trigonometric Calculator (Java)](#experiment-11--tcp-arithmetic-and-trigonometric-calculator-java)
12. [Experiment 12 – TCP Audio and Video File Transfer (Java)](#experiment-12--tcp-audio-and-video-file-transfer-java)
13. [Experiment 13 – UDP File Transfer (Java)](#experiment-13--udp-file-transfer-java)
14. [Experiment 14 – Wireshark Packet Format Analysis Notes](#experiment-14--wireshark-packet-format-analysis-notes)
15. [Experiment 15 – Subnetting and IP Addressing (Cisco Packet Tracer)](#experiment-15--subnetting-and-ip-addressing-cisco-packet-tracer)
16. [Experiment 16 – DNS Lookup (Java)](#experiment-16--dns-lookup-java)
17. [Experiment 17 – Wireshark Hex-Dump Packet Analyzer (Java)](#experiment-17--wireshark-hex-dump-packet-analyzer-java)
18. [Experiment 18 – TCP Multithreaded Group Chat (Java)](#experiment-18--tcp-multithreaded-group-chat-java)
19. [Experiment 19 – UDP Multithreaded Group Chat (Java)](#experiment-19--udp-multithreaded-group-chat-java)

---

## Experiment 1 – Line Encoding (C++)

Implements **Unipolar NRZ**, **Polar NRZ-L**, **Polar NRZ-I**, **Bipolar AMI**, **Manchester**, and **Differential Manchester** line encoding visualizations.

```cpp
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
        } else {
            cout << "    ";
        }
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
        } else {
            cout << "    ";
        }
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
            cout << "Invalid binary input!\n";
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
```

---

## Experiment 2 – Small Wired Network, VLAN, Switch & Router Configuration

### Devices
- 1 × Cisco `2911` Router (`Router0`)
- 1 × Cisco `2960` Switch (`Switch0`)
- 3 × PCs (`PC0`, `PC1`, `PC2`)

### Connections
| From Device & Port | To Device & Port | Cable Type |
| :--- | :--- | :--- |
| `PC0 (FastEthernet0)` | `Switch0 (FastEthernet0/1)` | Copper Straight-Through |
| `PC1 (FastEthernet0)` | `Switch0 (FastEthernet0/2)` | Copper Straight-Through |
| `Switch0 (GigabitEthernet0/1)` | `Router0 (GigabitEthernet0/0)` | Copper Straight-Through |
| `PC2 (FastEthernet0)` | `Router0 (GigabitEthernet0/1)` | Copper Cross-Over |

### Switch0 Configuration
```cisco
enable
configure terminal
hostname LabSwitch
enable secret cisco123
vlan 10
name Students
exit
interface fastEthernet 0/1
switchport mode access
switchport access vlan 10
exit
interface fastEthernet 0/2
switchport mode access
switchport access vlan 10
exit
interface gigabitEthernet 0/1
switchport mode access
switchport access vlan 10
end
write memory
```

**Verify VLAN:**
```cisco
show vlan brief
```

### Router0 Configuration
```cisco
enable
configure terminal
hostname LabRouter
interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface gigabitEthernet 0/1
ip address 192.168.2.1 255.255.255.0
no shutdown
end
write memory
```

**Verify Router Interfaces:**
```cisco
show ip interface brief
```

### PC Addressing
| Device | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| **PC0** | `192.168.1.2` | `255.255.255.0` | `192.168.1.1` |
| **PC1** | `192.168.1.3` | `255.255.255.0` | `192.168.1.1` |
| **PC2** | `192.168.2.2` | `255.255.255.0` | `192.168.2.1` |

### Test (from PC0 Command Prompt)
```cmd
ping 192.168.1.3
ping 192.168.2.2
```

---

## Experiment 3 – Hamming Code Error Detection and Correction (C++)

```cpp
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

    for (char b : data) {
        if (b != '0' && b != '1') {
            cout << "Invalid binary data.\n";
            return 0;
        }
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
    for (int i = 1; i <= 7; i++) {
        if (received[i - 1] != '0' && received[i - 1] != '1') {
            cout << "Invalid binary data.\n";
            return 0;
        }
        r[i] = received[i - 1] - '0';
    }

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
    cout << r[3] << r[5] << r[6] << r[7] << "\n";

    return 0;
}
```

---

## Experiment 4 – CRC Error Detection (C++)

```cpp
#include <iostream>
#include <string>
using namespace std;

bool isBinary(string s) {
    if (s.length() == 0)
        return false;
    for (int i = 0; i < (int)s.length(); i++) {
        if (s[i] != '0' && s[i] != '1')
            return false;
    }
    return true;
}

string mod2Division(string dividend, string divisor) {
    string temp = dividend;
    int divisorLength = divisor.length();

    for (int i = 0; i <= (int)temp.length() - divisorLength; i++) {
        if (temp[i] == '1') {
            for (int j = 0; j < divisorLength; j++) {
                if (temp[i + j] == divisor[j])
                    temp[i + j] = '0';
                else
                    temp[i + j] = '1';
            }
        }
    }
    return temp.substr(temp.length() - divisorLength + 1);
}

bool isZero(string remainder) {
    for (int i = 0; i < (int)remainder.length(); i++) {
        if (remainder[i] == '1')
            return false;
    }
    return true;
}

int main() {
    string data, polynomial, appendedData, crc;
    string transmittedData, receivedData, receiverRemainder;

    cout << "CRC ERROR DETECTION\n";
    cout << "Enter binary data: ";
    cin >> data;

    while (!isBinary(data)) {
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
           polynomial.length() > data.length()) {
        cout << "\nInvalid generator polynomial!";
        cout << "\nEnter a valid binary polynomial: ";
        cin >> polynomial;
    }

    int crcLength = polynomial.length() - 1;
    appendedData = data;
    for (int i = 0; i < crcLength; i++) {
        appendedData += '0';
    }

    crc = mod2Division(appendedData, polynomial);
    transmittedData = data + crc;

    cout << "\nTRANSMITTER SIDE\n";
    cout << "Original Data        : " << data << endl;
    cout << "Generator Polynomial : " << polynomial << endl;
    cout << "CRC Length           : " << crcLength << endl;
    cout << "Appended Data        : " << appendedData << endl;
    cout << "CRC Remainder        : " << crc << endl;
    cout << "Transmitted Data     : " << transmittedData << endl;

    cout << "\nRECEIVER SIDE\n";
    cout << "Enter received data: ";
    cin >> receivedData;

    while (!isBinary(receivedData)) {
        cout << "\nInvalid input!";
        cout << "\nEnter only binary data (0 and 1): ";
        cin >> receivedData;
    }

    receiverRemainder = mod2Division(receivedData, polynomial);

    cout << "\nReceived Data        : " << receivedData << endl;
    cout << "Generator Polynomial : " << polynomial << endl;
    cout << "Receiver Remainder   : " << receiverRemainder << endl;

    if (isZero(receiverRemainder)) {
        cout << "\nSTATUS: NO ERROR DETECTED\n";
        cout << "The received data is error-free.\n";
    } else {
        cout << "\nSTATUS: ERROR DETECTED\n";
        cout << "The received data contains an error.\n";
    }

    return 0;
}
```

---

## Experiment 5 – One-Bit / Stop-and-Wait ARQ (Java)

### `ReceiverARQ.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ReceiverARQ {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(3333);
        System.out.println("Receiver started. Waiting for sender...");

        Socket connection = server.accept();
        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        PrintWriter writer = new PrintWriter(connection.getOutputStream(), true);
        Scanner input = new Scanner(System.in);

        int expectedFrame = 0;

        while (true) {
            String received = reader.readLine();
            if (received == null)
                break;

            String[] tokens = received.split(":");
            if (tokens.length == 2 && tokens[0].equals("Frame")) {
                int frameNumber = Integer.parseInt(tokens[1]);
                System.out.println("\nReceived Frame: " + frameNumber);
                System.out.print("Enter 1 to accept or 0 to drop: ");
                int choice = input.nextInt();

                if (choice == 0) {
                    System.out.println("Frame dropped.");
                    continue;
                }

                if (frameNumber == expectedFrame) {
                    System.out.println("Frame accepted.");
                    expectedFrame = 1 - expectedFrame;
                } else {
                    System.out.println("Duplicate frame discarded.");
                }

                String ack = "ACK:" + expectedFrame;
                writer.println(ack);
                System.out.println("Sent " + ack);
            }
        }

        connection.close();
        server.close();
    }
}
```

### `SenderARQ.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SenderARQ {
    public static void main(String[] args) throws Exception {
        Socket client = new Socket("localhost", 3333);
        client.setSoTimeout(10000);

        BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
        PrintWriter writer = new PrintWriter(client.getOutputStream(), true);
        Scanner input = new Scanner(System.in);

        int sequence = 0;

        while (true) {
            System.out.print("\nPress Enter to send Frame " + sequence + ": ");
            input.nextLine();
            boolean success = false;

            while (!success) {
                writer.println("Frame:" + sequence);
                System.out.println("Sent Frame: " + sequence);

                try {
                    String response = reader.readLine();
                    if (response == null)
                        return;

                    System.out.println("Received " + response);
                    int nextSequence = 1 - sequence;

                    if (response.equals("ACK:" + nextSequence)) {
                        System.out.println("Frame transmitted successfully.");
                        sequence = nextSequence;
                        success = true;
                    } else {
                        System.out.println("Wrong ACK. Retransmitting...");
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("Timeout. Retransmitting Frame " + sequence);
                }
            }
        }
    }
}
```

---

## Experiment 6 – Go-Back-N Sliding Window Protocol (Java)

### `ReceiverGBN.java`
```java
import java.net.*;
import java.io.*;
import java.util.Random;

public class ReceiverGBN {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(3333);
        System.out.println("Receiver is running...");

        Socket socket = serverSocket.accept();
        System.out.println("Sender Connected...");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        int expectedSeq = 0;
        Random rand = new Random();

        while (true) {
            try {
                String data = in.readUTF();
                String[] parts = data.split(":");

                if (parts.length == 3 && parts[0].equals("Frame")) {
                    int receivedAbs = Integer.parseInt(parts[1].trim());
                    int receivedSeqNo = Integer.parseInt(parts[2].trim());

                    System.out.println("Arrived: Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");

                    if (rand.nextInt(10) < 3) {
                        System.out.println("Simulated Drop for Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");
                        continue;
                    }

                    if (receivedAbs == expectedSeq) {
                        out.writeUTF("ACK:" + expectedSeq + ":" + receivedSeqNo);
                        System.out.println("Sent ACK:" + expectedSeq + " (SeqNo:" + receivedSeqNo + ")");
                        expectedSeq++;
                    } else {
                        System.out.println("Out of order! Discarding Frame " + receivedAbs);
                        if (expectedSeq > 0) {
                            int lastAcked = expectedSeq - 1;
                            out.writeUTF("ACK:" + lastAcked + ":CUMULATIVE");
                            System.out.println("Resent cumulative ACK:" + lastAcked);
                        }
                    }
                }
            } catch (EOFException e) {
                System.out.println("Sender finished transmitting. Closing receiver.");
                break;
            }
        }

        socket.close();
        serverSocket.close();
    }
}
```

### `SenderGBN.java`
```java
import java.net.*;
import java.io.*;
import java.util.Scanner;

public class SenderGBN {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of bits for sequence number (r): ");
        int r = scanner.nextInt();

        int ASN = (int) Math.pow(2, r);
        int windowSize = ASN - 1;

        System.out.println("Available Sequence Numbers: 0 to " + (ASN - 1));
        System.out.println("Sender Window Size: " + windowSize);

        System.out.print("Enter total number of frames to send: ");
        int totalFrames = scanner.nextInt();

        Socket socket = new Socket("localhost", 3333);
        socket.setSoTimeout(2000);

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        DataInputStream in = new DataInputStream(socket.getInputStream());

        int base = 0;
        int nextSeqNum = 0;

        while (base < totalFrames) {
            while (nextSeqNum < base + windowSize && nextSeqNum < totalFrames) {
                int seqNo = nextSeqNum % ASN;
                out.writeUTF("Frame:" + nextSeqNum + ":" + seqNo);
                System.out.println("Sent Frame " + nextSeqNum + " (SeqNo: " + seqNo + ")");
                nextSeqNum++;
            }

            try {
                String ack = in.readUTF();
                System.out.println("Received: " + ack);

                if (ack.startsWith("ACK:")) {
                    int ackNum = Integer.parseInt(ack.split(":")[1]);
                    if (ackNum >= base) {
                        base = ackNum + 1;
                    }
                }
            } catch (SocketTimeoutException e) {
                System.out.println("Timeout! Retransmitting window from Frame " + base + " (SeqNo: " + (base % ASN) + ")");
                nextSeqNum = base;
            }
        }

        System.out.println("All frames sent successfully!");
        socket.close();
        scanner.close();
    }
}
```

---

## Experiment 7 – Selective Repeat Sliding Window Protocol (Java)

### `ReceiverSR.java`
```java
import java.net.*;
import java.io.*;
import java.util.Random;

public class ReceiverSR {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(3333);
        System.out.println("Selective Repeat Receiver is running...");

        Socket socket = serverSocket.accept();
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        int base = 0;
        boolean[] received = new boolean[1000];
        Random rand = new Random();

        while (true) {
            try {
                String data = in.readUTF();
                String[] parts = data.split(":");

                if (parts.length == 3 && parts[0].equals("Frame")) {
                    int receivedAbs = Integer.parseInt(parts[1].trim());
                    int receivedSeqNo = Integer.parseInt(parts[2].trim());

                    System.out.println("\nArrived: Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");

                    if (rand.nextInt(10) < 3) {
                        System.out.println("Simulated Drop for Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");
                        continue;
                    }

                    String ackMsg = "ACK:" + receivedAbs + ":" + receivedSeqNo;
                    out.writeUTF(ackMsg);

                    if (receivedAbs >= base && receivedAbs < received.length) {
                        received[receivedAbs] = true;
                        System.out.println("Accepted & Buffered Frame " + receivedAbs + ". Sent " + ackMsg);

                        while (base < received.length && received[base]) {
                            System.out.println("--> Delivering Frame " + base + " to Application Layer.");
                            base++;
                        }
                    } else {
                        System.out.println("Duplicate/Old Frame " + receivedAbs + ". Resent " + ackMsg);
                    }
                }
            } catch (EOFException e) {
                System.out.println("\nSender disconnected. All frames received successfully!");
                break;
            }
        }

        socket.close();
        serverSocket.close();
    }
}
```

### `SenderSR.java`
```java
import java.net.*;
import java.io.*;
import java.util.Scanner;

public class SenderSR {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of bits for sequence number (r): ");
        int r = scanner.nextInt();

        int windowSize = (int) Math.pow(2, r - 1);
        int ASN = (int) Math.pow(2, r);
        System.out.println("Calculated Selective Repeat Window Size: " + windowSize);

        System.out.print("Enter total number of frames to send: ");
        int totalFrames = scanner.nextInt();

        Socket socket = new Socket("localhost", 3333);
        socket.setSoTimeout(2000);

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        DataInputStream in = new DataInputStream(socket.getInputStream());

        int base = 0;
        int nextSeqNum = 0;
        boolean[] acked = new boolean[totalFrames];

        while (base < totalFrames) {
            while (nextSeqNum < base + windowSize && nextSeqNum < totalFrames) {
                int seqNo = nextSeqNum % ASN;
                out.writeUTF("Frame:" + nextSeqNum + ":" + seqNo);
                System.out.println("Sent Frame " + nextSeqNum + " (SeqNo: " + seqNo + ")");
                nextSeqNum++;
            }

            try {
                String ack = in.readUTF();
                System.out.println("Received: " + ack);

                if (ack.startsWith("ACK:")) {
                    int ackNum = Integer.parseInt(ack.split(":")[1]);
                    if (ackNum >= base && ackNum < totalFrames) {
                        acked[ackNum] = true;
                    }
                    while (base < totalFrames && acked[base]) {
                        base++;
                    }
                }
            } catch (SocketTimeoutException e) {
                System.out.println("Timeout! Selectively retransmitting unacknowledged frames...");
                for (int i = base; i < nextSeqNum; i++) {
                    if (!acked[i]) {
                        int seqNo = i % ASN;
                        out.writeUTF("Frame:" + i + ":" + seqNo);
                        System.out.println("Resent Frame " + i + " (SeqNo: " + seqNo + ")");
                    }
                }
            }
        }

        System.out.println("All frames sent successfully!");
        socket.close();
        scanner.close();
    }
}
```

---

## Experiment 8 – Single-Area OSPFv2 Dynamic Routing

### Devices
- 4 × Cisco `1841` Routers (`Router0`, `Router1`, `Router2`, `Router3`) *(Add `WIC-2T` on R0, R2, R3)*
- 2 × Cisco `2960` Switches (`Switch0`, `Switch1`)
- 2 × PCs (`PC0`, `PC1`)

### Cables
| From Device & Port | To Device & Port | Cable Type | Path |
| :--- | :--- | :--- | :--- |
| `PC0 (Fa0)` | `Switch0 (Fa0/1)` | Copper Straight-Through | LAN 1 |
| `Switch0 (Fa0/2)` | `Router0 (Fa0/0)` | Copper Straight-Through | LAN 1 |
| `Router0 (Fa0/1)` | `Router1 (Fa0/0)` | Copper Cross-Over | Top Path |
| `Router1 (Fa0/1)` | `Router3 (Fa0/1)` | Copper Cross-Over | Top Path |
| `Router0 (S0/0/0)` | `Router2 (S0/0/0)` | Serial DCE *(clock on R0)* | Bottom Path |
| `Router2 (S0/0/1)` | `Router3 (S0/0/0)` | Serial DCE *(clock on R2)* | Bottom Path |
| `Router3 (Fa0/0)` | `Switch1 (Fa0/1)` | Copper Straight-Through | LAN 2 |
| `Switch1 (Fa0/2)` | `PC1 (Fa0)` | Copper Straight-Through | LAN 2 |

### PC Addressing
| Device | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| **PC0** | `192.168.10.2` | `255.255.255.0` | `192.168.10.1` |
| **PC1** | `192.168.20.2` | `255.255.255.0` | `192.168.20.1` |

### Router0
```cisco
enable
configure terminal
hostname Router0
interface FastEthernet0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 10.1.1.1 255.255.255.0
ip ospf cost 150
no shutdown
interface Serial0/0/0
ip address 10.2.1.1 255.255.255.0
ip ospf cost 50
clock rate 64000
no shutdown
router ospf 1
router-id 1.1.1.1
network 192.168.10.0 0.0.0.255 area 0
network 10.1.1.0 0.0.0.255 area 0
network 10.2.1.0 0.0.0.255 area 0
end
write memory
```

### Router1
```cisco
enable
configure terminal
hostname Router1
interface FastEthernet0/0
ip address 10.1.1.2 255.255.255.0
ip ospf cost 150
no shutdown
interface FastEthernet0/1
ip address 10.1.2.1 255.255.255.0
ip ospf cost 10
no shutdown
router ospf 1
router-id 2.2.2.2
network 10.1.1.0 0.0.0.255 area 0
network 10.1.2.0 0.0.0.255 area 0
end
write memory
```

### Router2
```cisco
enable
configure terminal
hostname Router2
interface Serial0/0/0
ip address 10.2.1.2 255.255.255.0
ip ospf cost 50
no shutdown
interface Serial0/0/1
ip address 10.2.2.1 255.255.255.0
ip ospf cost 50
clock rate 64000
no shutdown
router ospf 1
router-id 3.3.3.3
network 10.2.1.0 0.0.0.255 area 0
network 10.2.2.0 0.0.0.255 area 0
end
write memory
```

### Router3
```cisco
enable
configure terminal
hostname Router3
interface FastEthernet0/0
ip address 192.168.20.1 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 10.1.2.2 255.255.255.0
ip ospf cost 10
no shutdown
interface Serial0/0/0
ip address 10.2.2.2 255.255.255.0
ip ospf cost 50
no shutdown
router ospf 1
router-id 4.4.4.4
network 192.168.20.0 0.0.0.255 area 0
network 10.1.2.0 0.0.0.255 area 0
network 10.2.2.0 0.0.0.255 area 0
end
write memory
```

### Verification
```cisco
show ip ospf neighbor
show ip route ospf
```
```cmd
ping 192.168.20.2
tracert 192.168.20.2
```

---

## Experiment 9 – RIPv2 Dynamic Routing

### Devices
- 3 × Cisco `1841` Routers (`Router0`, `Router1`, `Router2`) *(Add `WIC-2T` on R0 and R2)*
- 2 × Cisco `2960` Switches (`Switch0`, `Switch1`)
- 2 × PCs (`PC0`, `PC1`)

### Cables
| From Device & Port | To Device & Port | Cable Type | Network |
| :--- | :--- | :--- | :--- |
| `PC0 (Fa0)` | `Switch0 (Fa0/1)` | Copper Straight-Through | `192.168.10.0/24` |
| `Switch0 (Fa0/2)` | `Router0 (Fa0/0)` | Copper Straight-Through | `192.168.10.0/24` |
| `Router0 (Fa0/1)` | `Router1 (Fa0/0)` | Copper Cross-Over | `10.1.1.0/24` |
| `Router1 (Fa0/1)` | `Router2 (Fa0/1)` | Copper Cross-Over | `10.1.2.0/24` |
| `Router0 (S0/0/0)` | `Router2 (S0/0/0)` | Serial DCE *(clock on R0)* | `10.1.3.0/24` |
| `Router2 (Fa0/0)` | `Switch1 (Fa0/1)` | Copper Straight-Through | `192.168.20.0/24` |
| `Switch1 (Fa0/2)` | `PC1 (Fa0)` | Copper Straight-Through | `192.168.20.0/24` |

### PC Addressing
| Device | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| **PC0** | `192.168.10.2` | `255.255.255.0` | `192.168.10.1` |
| **PC1** | `192.168.20.2` | `255.255.255.0` | `192.168.20.1` |

### Router0
```cisco
enable
configure terminal
hostname Router0
interface FastEthernet0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 10.1.1.1 255.255.255.0
no shutdown
interface Serial0/0/0
ip address 10.1.3.1 255.255.255.0
clock rate 64000
no shutdown
router rip
version 2
no auto-summary
network 192.168.10.0
network 10.1.1.0
network 10.1.3.0
end
write memory
```

### Router1
```cisco
enable
configure terminal
hostname Router1
interface FastEthernet0/0
ip address 10.1.1.2 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 10.1.2.1 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 10.1.1.0
network 10.1.2.0
end
write memory
```

### Router2
```cisco
enable
configure terminal
hostname Router2
interface FastEthernet0/0
ip address 192.168.20.1 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 10.1.2.2 255.255.255.0
no shutdown
interface Serial0/0/0
ip address 10.1.3.2 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 192.168.20.0
network 10.1.2.0
network 10.1.3.0
end
write memory
```

### Verification
```cisco
show ip route rip
```
```cmd
ping 192.168.20.2
tracert 192.168.20.2
```

---

## Experiment 10 – TCP Text Communication and File Transfer (Java)

### `Client.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Text Communication");
            System.out.println("2. File Transfer");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        Socket s = new Socket("localhost", 5000);
                        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                        while (true) {
                            System.out.print("Client: ");
                            String msg = sc.nextLine();
                            out.println(msg);

                            if (msg.equalsIgnoreCase("stop"))
                                break;

                            String reply = in.readLine();
                            System.out.println("Server: " + reply);

                            if (reply == null || reply.equalsIgnoreCase("stop"))
                                break;
                        }
                        s.close();
                    } catch (Exception e) {
                        System.out.println("Connection error.");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter file name: ");
                        String fileName = sc.nextLine();
                        File file = new File(fileName);

                        if (!file.exists() || !file.isFile()) {
                            System.out.println("File does not exist.");
                            break;
                        }

                        String name = file.getName().toLowerCase();
                        if (!(name.endsWith(".txt") || name.endsWith(".md") ||
                              name.endsWith(".csv") || name.endsWith(".html") ||
                              name.endsWith(".xml") || name.endsWith(".json") ||
                              name.endsWith(".java") || name.endsWith(".c") ||
                              name.endsWith(".cpp") || name.endsWith(".py") ||
                              name.endsWith(".pdf") || name.endsWith(".doc") ||
                              name.endsWith(".docx"))) {
                            System.out.println("File type not permitted.");
                            break;
                        }

                        Socket socket = new Socket("localhost", 5001);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeUTF(file.getName());
                        out.writeLong(file.length());

                        FileInputStream fin = new FileInputStream(file);
                        byte[] buffer = new byte[4096];
                        int n;
                        long total = 0;

                        while ((n = fin.read(buffer)) != -1) {
                            out.write(buffer, 0, n);
                            total += n;
                        }

                        out.flush();
                        fin.close();

                        String response = in.readUTF();
                        if (response.equals("SUCCESS"))
                            System.out.println("File sent successfully: " + total + " bytes.");
                        else
                            System.out.println("Transfer failed.");

                        socket.close();
                    } catch (Exception e) {
                        System.out.println("File transfer error.");
                    }
                    break;

                case 3:
                    System.out.println("Client closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
```

### `Server.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Text Communication");
            System.out.println("2. File Transfer");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        ServerSocket ss = new ServerSocket(5000);
                        System.out.println("Server waiting...");
                        Socket s = ss.accept();

                        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                        while (true) {
                            String msg = in.readLine();
                            System.out.println("Client: " + msg);

                            if (msg == null || msg.equalsIgnoreCase("stop"))
                                break;

                            System.out.print("Server: ");
                            String reply = sc.nextLine();
                            out.println(reply);

                            if (reply.equalsIgnoreCase("stop"))
                                break;
                        }

                        s.close();
                        ss.close();
                    } catch (Exception e) {
                        System.out.println("Connection error.");
                    }
                    break;

                case 2:
                    try {
                        ServerSocket ss = new ServerSocket(5001);
                        System.out.println("File Server waiting...");
                        Socket s = ss.accept();

                        DataInputStream in = new DataInputStream(s.getInputStream());
                        DataOutputStream out = new DataOutputStream(s.getOutputStream());

                        String fileName = in.readUTF();
                        long fileSize = in.readLong();

                        FileOutputStream fout = new FileOutputStream("received_" + new File(fileName).getName());
                        byte[] buffer = new byte[4096];
                        long total = 0;
                        int n;

                        while (total < fileSize &&
                               (n = in.read(buffer, 0, (int) Math.min(buffer.length, fileSize - total))) != -1) {
                            fout.write(buffer, 0, n);
                            total += n;
                        }

                        fout.close();

                        if (total == fileSize) {
                            System.out.println("File received successfully: " + total + " bytes.");
                            out.writeUTF("SUCCESS");
                        } else {
                            System.out.println("Transfer incomplete.");
                            out.writeUTF("FAILURE");
                        }

                        out.flush();
                        s.close();
                        ss.close();
                    } catch (Exception e) {
                        System.out.println("File transfer error.");
                    }
                    break;

                case 3:
                    System.out.println("Server closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
```

---

## Experiment 11 – TCP Arithmetic and Trigonometric Calculator (Java)

### `Client.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic");
        System.out.println("2. Trigonometric");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            arithmetic(sc);
        } else if (choice == 2) {
            trigonometric(sc);
        } else {
            System.out.println("Invalid choice or Exit.");
        }

        sc.close();
    }

    static void arithmetic(Scanner sc) throws IOException {
        Socket socket = new Socket("127.0.0.1", 5002);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        while (true) {
            System.out.print("Enter first number (or bye): ");
            String a = sc.nextLine();
            if (a.equalsIgnoreCase("bye")) {
                out.println("bye");
                break;
            }

            System.out.print("Enter second number: ");
            String b = sc.nextLine();
            System.out.print("Enter operator (+, -, *, /): ");
            String op = sc.nextLine();

            out.println(a);
            out.println(b);
            out.println(op);
            System.out.println("Server: " + in.readLine());
        }
        socket.close();
    }

    static void trigonometric(Scanner sc) throws IOException {
        Socket socket = new Socket("127.0.0.1", 5003);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        while (true) {
            System.out.print("Enter function (sin, cos, tan) or bye: ");
            String function = sc.nextLine();
            if (function.equalsIgnoreCase("bye")) {
                out.println("bye");
                break;
            }

            if (!function.equalsIgnoreCase("sin") &&
                !function.equalsIgnoreCase("cos") &&
                !function.equalsIgnoreCase("tan")) {
                System.out.println("Invalid function.");
                continue;
            }

            System.out.print("Enter angle in degrees: ");
            String angle = sc.nextLine();
            out.println(function);
            out.println(angle);
            System.out.println("Server: " + in.readLine());
        }
        socket.close();
    }
}
```

### `Server.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic Server");
        System.out.println("2. Trigonometric Server");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            arithmeticServer();
        } else if (choice == 2) {
            trigonometricServer();
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void arithmeticServer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(5002);
        System.out.println("Arithmetic Server waiting...");
        Socket socket = serverSocket.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        while (true) {
            String first = in.readLine();
            if (first == null || first.equalsIgnoreCase("bye"))
                break;

            double a = Double.parseDouble(first);
            double b = Double.parseDouble(in.readLine());
            char op = in.readLine().charAt(0);

            double result = 0;
            boolean valid = true;

            switch (op) {
                case '+': result = a + b; break;
                case '-': result = a - b; break;
                case '*': result = a * b; break;
                case '/':
                    if (b == 0) {
                        out.println("Error: Division by zero");
                        valid = false;
                    } else {
                        result = a / b;
                    }
                    break;
                default:
                    out.println("Error: Invalid operator");
                    valid = false;
            }

            if (valid) {
                System.out.println("Computed: " + result);
                out.println("Result = " + result);
            }
        }

        socket.close();
        serverSocket.close();
    }

    static void trigonometricServer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(5003);
        System.out.println("Trigonometric Server waiting...");
        Socket socket = serverSocket.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        while (true) {
            String function = in.readLine();
            if (function == null || function.equalsIgnoreCase("bye"))
                break;

            String angleInput = in.readLine();
            if (angleInput == null)
                break;

            double angle = Double.parseDouble(angleInput);
            double radians = Math.toRadians(angle);
            double result = 0;
            boolean valid = true;

            if (function.equalsIgnoreCase("sin")) {
                result = Math.sin(radians);
            } else if (function.equalsIgnoreCase("cos")) {
                result = Math.cos(radians);
            } else if (function.equalsIgnoreCase("tan")) {
                if (Math.abs(Math.cos(radians)) < 1e-10) {
                    out.println("Error: Tan is undefined");
                    valid = false;
                } else {
                    result = Math.tan(radians);
                }
            } else {
                out.println("Error: Invalid function");
                valid = false;
            }

            if (valid) {
                if (Math.abs(result) < 1e-10)
                    result = 0;
                System.out.println("Computed: " + result);
                out.println("Result = " + result);
            }
        }

        socket.close();
        serverSocket.close();
    }
}
```

---

## Experiment 12 – TCP Audio and Video File Transfer (Java)

### `Client.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Send Audio File");
        System.out.println("2. Send Video File");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            sendFile(sc, 5004, "AUDIO", 8192);
        } else if (choice == 2) {
            sendFile(sc, 5005, "VIDEO", 65536);
        } else if (choice == 3) {
            System.out.println("Client closed.");
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void sendFile(Scanner sc, int port, String type, int bufferSize) {
        try {
            System.out.print("Enter " + type + " file path/name: ");
            String fileName = sc.nextLine().trim();
            File file = new File(fileName);

            if (!file.exists() || file.isDirectory()) {
                System.out.println("File does not exist.");
                return;
            }

            String lower = file.getName().toLowerCase();
            boolean valid = false;

            if (type.equals("AUDIO")) {
                valid = lower.endsWith(".wav") || lower.endsWith(".mp3") ||
                        lower.endsWith(".aac") || lower.endsWith(".ogg") ||
                        lower.endsWith(".flac") || lower.endsWith(".m4a");
            } else {
                valid = lower.endsWith(".mp4") || lower.endsWith(".mkv") ||
                        lower.endsWith(".avi") || lower.endsWith(".mov") ||
                        lower.endsWith(".flv") || lower.endsWith(".wmv");
            }

            if (!valid) {
                System.out.println("Invalid file format.");
                return;
            }

            Socket socket = new Socket("127.0.0.1", port);
            DataOutputStream output = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
            DataInputStream input = new DataInputStream(new BufferedInputStream(socket.getInputStream()));

            output.writeUTF(file.getName());
            output.writeLong(file.length());
            output.flush();

            System.out.println("Sending " + type + " file...");
            FileInputStream fileInput = new FileInputStream(file);
            byte[] buffer = new byte[bufferSize];
            int bytesRead;
            long totalSent = 0;

            while ((bytesRead = fileInput.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                totalSent += bytesRead;
            }

            output.flush();
            fileInput.close();

            String response = input.readUTF();
            if (response.equals(type + "_TRANSFER_COMPLETE")) {
                System.out.println("File transferred successfully.");
                System.out.println("Total bytes sent: " + totalSent);
            } else {
                System.out.println("File transfer failed.");
            }

            socket.close();
            System.out.println("Client connection closed.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### `Server.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Receive Audio File");
        System.out.println("2. Receive Video File");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            receiveFile(5004, "AUDIO", 8192);
        } else if (choice == 2) {
            receiveFile(5005, "VIDEO", 65536);
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void receiveFile(int port, String type, int bufferSize) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println(type + " Server listening on port " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            DataInputStream input = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
            DataOutputStream output = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));

            String fileName = input.readUTF();
            long fileSize = input.readLong();

            System.out.println("Receiving file: " + fileName);
            System.out.println("File size: " + fileSize + " bytes");

            File receivedFile = new File("received_" + fileName);
            FileOutputStream fileOut = new FileOutputStream(receivedFile);
            byte[] buffer = new byte[bufferSize];
            int bytesRead;
            long totalReceived = 0;

            while (totalReceived < fileSize &&
                   (bytesRead = input.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalReceived))) != -1) {
                fileOut.write(buffer, 0, bytesRead);
                totalReceived += bytesRead;
            }

            fileOut.flush();
            fileOut.close();

            if (totalReceived == fileSize) {
                System.out.println("File received successfully.");
                System.out.println("Saved as: " + receivedFile.getName());
                output.writeUTF(type + "_TRANSFER_COMPLETE");
            } else {
                System.out.println("File reception incomplete.");
                output.writeUTF(type + "_TRANSFER_FAILED");
            }

            output.flush();
            socket.close();
            serverSocket.close();
            System.out.println("Server connection closed.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Experiment 13 – UDP File Transfer (Java)

### `UDPFileServer.java`
```java
import java.io.*;
import java.net.*;

public class UDPFileServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(4000, InetAddress.getByName("127.0.0.1"));
        System.out.println("UDP Server listening on port 4000...");

        while (true) {
            byte[] metaBuffer = new byte[1024];
            DatagramPacket metaPacket = new DatagramPacket(metaBuffer, metaBuffer.length);
            serverSocket.receive(metaPacket);

            String metadata = new String(metaPacket.getData(), 0, metaPacket.getLength()).trim();

            if (metadata.equalsIgnoreCase("EXIT")) {
                System.out.println("Server shutting down.");
                break;
            }

            String[] parts = metadata.split("::");
            if (parts.length != 2)
                continue;

            String fileName = new File(parts[0]).getName();
            long fileSize = Long.parseLong(parts[1]);

            System.out.println("\nReceiving: " + fileName);
            System.out.println("File size: " + fileSize + " bytes");

            FileOutputStream fos = new FileOutputStream("received_" + fileName);
            byte[] buffer = new byte[4096];
            long totalReceived = 0;

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(packet);
                int length = packet.getLength();

                if (length == 7) {
                    String marker = new String(packet.getData(), 0, length);
                    if (marker.equals("__EOF__"))
                        break;
                }

                fos.write(packet.getData(), 0, length);
                totalReceived += length;
            }

            fos.close();

            String response;
            if (totalReceived == fileSize) {
                response = "SUCCESS";
                System.out.println("File received successfully.");
            } else {
                response = "INCOMPLETE";
                System.out.println("File reception incomplete.");
            }

            System.out.println("Total bytes received: " + totalReceived);

            byte[] ack = response.getBytes();
            DatagramPacket ackPacket = new DatagramPacket(
                ack, ack.length, metaPacket.getAddress(), metaPacket.getPort());
            serverSocket.send(ackPacket);
        }

        serverSocket.close();
    }
}
```

### `UDPFileClient.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class UDPFileClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        InetAddress serverIP = InetAddress.getByName("127.0.0.1");
        int serverPort = 4000;

        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(5000);

        System.out.print("Enter file name to send: ");
        String filePath = sc.nextLine().trim();
        File file = new File(filePath);

        if (!file.exists() || file.isDirectory()) {
            System.out.println("File does not exist.");
            socket.close();
            sc.close();
            return;
        }

        String fileName = file.getName();
        String lower = fileName.toLowerCase();
        String category = "Unknown";

        if (lower.endsWith(".py") || lower.endsWith(".sh") ||
            lower.endsWith(".js") || lower.endsWith(".cpp")) {
            category = "Script";
        } else if (lower.endsWith(".txt") || lower.endsWith(".csv") ||
                   lower.endsWith(".md")) {
            category = "Text";
        } else if (lower.endsWith(".mp3") || lower.endsWith(".wav") ||
                   lower.endsWith(".aac")) {
            category = "Audio";
        } else if (lower.endsWith(".mp4") || lower.endsWith(".mkv") ||
                   lower.endsWith(".avi")) {
            category = "Video";
        }

        if (category.equals("Unknown")) {
            System.out.println("Unsupported file format.");
            socket.close();
            sc.close();
            return;
        }

        System.out.println("File Category: " + category);
        System.out.println("File Size: " + file.length() + " bytes");

        String metadata = fileName + "::" + file.length();
        byte[] metaBytes = metadata.getBytes();
        DatagramPacket metaPacket = new DatagramPacket(metaBytes, metaBytes.length, serverIP, serverPort);
        socket.send(metaPacket);

        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[4096];
        int bytesRead;
        long totalSent = 0;

        while ((bytesRead = fis.read(buffer)) != -1) {
            DatagramPacket packet = new DatagramPacket(buffer, bytesRead, serverIP, serverPort);
            socket.send(packet);
            totalSent += bytesRead;
            Thread.sleep(1);
        }

        fis.close();

        byte[] eof = "__EOF__".getBytes();
        DatagramPacket eofPacket = new DatagramPacket(eof, eof.length, serverIP, serverPort);
        socket.send(eofPacket);

        System.out.println("Total bytes sent: " + totalSent);

        try {
            byte[] ackBuffer = new byte[128];
            DatagramPacket ackPacket = new DatagramPacket(ackBuffer, ackBuffer.length);
            socket.receive(ackPacket);
            String response = new String(ackPacket.getData(), 0, ackPacket.getLength());
            System.out.println("Server Response: " + response);
        } catch (SocketTimeoutException e) {
            System.out.println("Server response timeout.");
        }

        socket.close();
        sc.close();
        System.out.println("Client closed.");
    }
}
```

---

## Experiment 14 – Wireshark Packet Format Analysis Notes

### Ethernet Header Fields
- Destination MAC Address
- Source MAC Address
- EtherType

### IPv4 Header Fields
- Version
- Header Length
- Total Length
- Identification
- Flags and Fragment Offset
- Time to Live (TTL)
- Protocol
- Header Checksum
- Source IP Address
- Destination IP Address

### TCP Header Fields
- Source Port
- Destination Port
- Sequence Number
- Acknowledgment Number
- Header Length
- Flags (`SYN`, `ACK`, `FIN`, `RST`, `PSH`, `URG`)
- Window Size
- Checksum
- Urgent Pointer

### UDP Header Fields
- Source Port
- Destination Port
- Length
- Checksum

### Common Wireshark Display Filters
```text
arp
icmp
ip
tcp
udp
dns
tcp.port == 5000
udp.port == 4000
ip.addr == 192.168.1.2
```

---

## Experiment 15 – Subnetting and IP Addressing (Cisco Packet Tracer)

### Devices
- 1 × Cisco `2911` Router (`Router0`)
- 2 × Cisco `2960` Switches (`Switch0`, `Switch1`)
- 4 × PCs (`PC0`, `PC1`, `PC2`, `PC3`)

### Subnet Details
| Parameter | Subnet A (Left LAN) | Subnet B (Right LAN) |
| :--- | :--- | :--- |
| **Network Address** | `192.168.1.0/25` | `192.168.1.128/25` |
| **Subnet Mask** | `255.255.255.128` | `255.255.255.128` |
| **Usable IP Range** | `192.168.1.1 – 192.168.1.126` | `192.168.1.129 – 192.168.1.254` |
| **Broadcast Address** | `192.168.1.127` | `192.168.1.255` |
| **Default Gateway** | `192.168.1.1 (Gig0/0)` | `192.168.1.129 (Gig0/1)` |

### Connections (Copper Straight-Through)
- `PC0 (FastEthernet0)` → `Switch0 (FastEthernet0/1)`
- `PC1 (FastEthernet0)` → `Switch0 (FastEthernet0/2)`
- `Switch0 (GigabitEthernet0/1)` → `Router0 (GigabitEthernet0/0)`
- `PC2 (FastEthernet0)` → `Switch1 (FastEthernet0/1)`
- `PC3 (FastEthernet0)` → `Switch1 (FastEthernet0/2)`
- `Switch1 (GigabitEthernet0/1)` → `Router0 (GigabitEthernet0/1)`

### Router0 Configuration
```cisco
enable
configure terminal
hostname Router0
interface GigabitEthernet0/0
ip address 192.168.1.1 255.255.255.128
no shutdown
exit
interface GigabitEthernet0/1
ip address 192.168.1.129 255.255.255.128
no shutdown
exit
end
write memory
```

**Verify:**
```cisco
show ip interface brief
show ip route
```

### PC Addressing
| Device | Subnet | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- | :--- |
| **PC0** | Subnet A | `192.168.1.2` | `255.255.255.128` | `192.168.1.1` |
| **PC1** | Subnet A | `192.168.1.3` | `255.255.255.128` | `192.168.1.1` |
| **PC2** | Subnet B | `192.168.1.130` | `255.255.255.128` | `192.168.1.129` |
| **PC3** | Subnet B | `192.168.1.131` | `255.255.255.128` | `192.168.1.129` |

### Test (from PC0 Command Prompt)
```cmd
ping 192.168.1.3
ping 192.168.1.1
ping 192.168.1.130
tracert 192.168.1.130
```

---

## Experiment 16 – DNS Lookup (Java)

### `DNSLookup.java`
```java
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. URL to IP (Forward DNS)");
            System.out.println("2. IP to URL/Host (Reverse DNS)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 3)
                break;

            try {
                if (choice == 1) {
                    System.out.print("Enter Host/URL (e.g., google.com): ");
                    String host = sc.nextLine().trim();
                    host = host.replace("http://", "").replace("https://", "").split("/")[0];

                    InetAddress[] addresses = InetAddress.getAllByName(host);
                    for (InetAddress addr : addresses) {
                        System.out.println("IP Address: " + addr.getHostAddress());
                    }
                } else if (choice == 2) {
                    System.out.print("Enter IP Address (e.g., 8.8.8.8): ");
                    String ip = sc.nextLine().trim();

                    InetAddress addr = InetAddress.getByName(ip);
                    System.out.println("Host Name: " + addr.getHostName());
                } else {
                    System.out.println("Invalid choice.");
                }
            } catch (UnknownHostException e) {
                System.out.println("Error: Unable to resolve address.");
            }
        }
        sc.close();
    }
}
```

---

## Experiment 17 – Wireshark Hex-Dump Packet Analyzer (Java)

### `WiresharkAnalyzer.java`
```java
import java.util.Scanner;
import java.util.ArrayList;

public class WiresharkAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> bytes = new ArrayList<>();

        System.out.println("Paste Wireshark Hex Dump:");
        System.out.println("Enter END when finished:");

        while (true) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("END"))
                break;

            String[] parts = line.split("\\s+");
            for (String part : parts) {
                if (part.matches("[0-9A-Fa-f]{2}")) {
                    bytes.add(Integer.parseInt(part, 16));
                }
            }
        }

        int[] data = new int[bytes.size()];
        for (int i = 0; i < data.length; i++) {
            data[i] = bytes.get(i);
        }

        if (data.length < 24) {
            System.out.println("Invalid or incomplete packet.");
            sc.close();
            return;
        }

        System.out.println("\n--- PACKET ANALYSIS ---");
        int ipStart = 4;

        System.out.println("\n1. PACKET TYPE:");
        System.out.println("Windows Loopback Capture");

        if ((data[ipStart] >> 4) != 4) {
            System.out.println("IPv4 packet not found.");
            sc.close();
            return;
        }

        int ipHeaderLength = (data[ipStart] & 15) * 4;
        if (data.length < ipStart + ipHeaderLength) {
            System.out.println("Incomplete IP header.");
            sc.close();
            return;
        }

        System.out.println("\n2. IP LAYER:");
        System.out.printf("Source IP       : %d.%d.%d.%d\n",
                data[ipStart + 12], data[ipStart + 13],
                data[ipStart + 14], data[ipStart + 15]);
        System.out.printf("Destination IP  : %d.%d.%d.%d\n",
                data[ipStart + 16], data[ipStart + 17],
                data[ipStart + 18], data[ipStart + 19]);

        int protocol = data[ipStart + 9];
        String protocolName;
        if (protocol == 6)
            protocolName = "TCP";
        else if (protocol == 17)
            protocolName = "UDP";
        else
            protocolName = "Other";

        System.out.println("Protocol Number : " + protocol + " (" + protocolName + ")");

        int transportStart = ipStart + ipHeaderLength;

        if (protocol == 6) {
            System.out.println("\n3. TCP LAYER:");
            if (data.length < transportStart + 20) {
                System.out.println("Incomplete TCP header.");
            } else {
                int sourcePort = (data[transportStart] << 8) | data[transportStart + 1];
                int destinationPort = (data[transportStart + 2] << 8) | data[transportStart + 3];
                System.out.println("Source Port      : " + sourcePort);
                System.out.println("Destination Port : " + destinationPort);
            }
        } else if (protocol == 17) {
            System.out.println("\n3. UDP LAYER:");
            if (data.length < transportStart + 8) {
                System.out.println("Incomplete UDP header.");
            } else {
                int sourcePort = (data[transportStart] << 8) | data[transportStart + 1];
                int destinationPort = (data[transportStart + 2] << 8) | data[transportStart + 3];
                System.out.println("Source Port      : " + sourcePort);
                System.out.println("Destination Port : " + destinationPort);
            }
        }

        sc.close();
    }
}
```

---

## Experiment 18 – TCP Multithreaded Group Chat (Java)

### `TCPGroupClient.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPGroupClient {
    static volatile boolean isWaiting = false;

    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to Server!");

        Thread receiveThread = new Thread(new Runnable() {
            public void run() {
                try {
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                    while (true) {
                        String incomingMsg = in.readLine();
                        if (incomingMsg == null)
                            break;

                        if (incomingMsg.equals("SERVER_ACK")) {
                            isWaiting = false;
                            System.out.println("ACK received. You can send next message:");
                        } else {
                            System.out.println(incomingMsg);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Connection closed.");
                }
            }
        });
        receiveThread.start();

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String myMsg = scanner.nextLine();

            if (isWaiting) {
                System.out.println("Locked! Waiting for Server ACK...");
            } else {
                out.println(myMsg);
                isWaiting = true;
                System.out.println("Message sent. Waiting for Server ACK...");
            }
        }
    }
}
```

### `TCPGroupServer.java`
```java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPGroupServer {
    static PrintWriter[] clientWriters = new PrintWriter[10];
    static int clientCounter = 1;

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);

        System.out.println("TCP Server Started!");
        System.out.println("Waiting for clients...");
        System.out.println("Type 'ack <id>' to unlock a client.");
        System.out.println("Type any other message to broadcast.");

        Thread broadcastThread = new Thread(new Runnable() {
            public void run() {
                Scanner serverScanner = new Scanner(System.in);

                while (true) {
                    String serverMsg = serverScanner.nextLine();

                    if (serverMsg.startsWith("ack ")) {
                        int targetId = Integer.parseInt(serverMsg.substring(4).trim());

                        if (targetId >= 1 &&
                            targetId < clientWriters.length &&
                            clientWriters[targetId] != null) {
                            clientWriters[targetId].println("SERVER_ACK");
                            System.out.println("ACK sent to Client " + targetId);
                        } else {
                            System.out.println("Client " + targetId + " not found.");
                        }
                    } else {
                        for (int i = 1; i < clientWriters.length; i++) {
                            if (clientWriters[i] != null) {
                                clientWriters[i].println("Server: " + serverMsg);
                            }
                        }
                    }
                }
            }
        });
        broadcastThread.start();

        while (true) {
            Socket socket = serverSocket.accept();
            int myId = clientCounter++;

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            if (myId >= clientWriters.length) {
                out.println("Server full.");
                socket.close();
                continue;
            }

            clientWriters[myId] = out;
            out.println("Welcome! You are Client " + myId);
            System.out.println("Client " + myId + " joined the server!");

            Thread clientListener = new Thread(new Runnable() {
                public void run() {
                    try {
                        while (true) {
                            String msg = in.readLine();
                            if (msg == null)
                                break;
                            System.out.println("Client " + myId + ": " + msg);
                        }
                    } catch (Exception e) {
                        System.out.println("Client " + myId + " disconnected.");
                    }
                }
            });
            clientListener.start();
        }
    }
}
```

---

## Experiment 19 – UDP Multithreaded Group Chat (Java)

### `UDPGroupClient.java`
```java
import java.net.*;
import java.util.Scanner;

public class UDPGroupClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(0);
        InetAddress serverIP = InetAddress.getByName("localhost");
        int serverPort = 5000;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String myName = scanner.nextLine();

        System.out.println("Welcome to UDP Group Chat, " + myName);
        System.out.println("Start typing messages...");

        Thread receiveThread = new Thread(new Runnable() {
            public void run() {
                try {
                    byte[] buffer = new byte[1024];

                    while (true) {
                        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
                        socket.receive(receivePacket);

                        String incomingMsg = new String(
                            receivePacket.getData(), 0, receivePacket.getLength());
                        System.out.println(incomingMsg);
                    }
                } catch (Exception e) {
                    System.out.println("Connection closed.");
                }
            }
        });
        receiveThread.start();

        while (true) {
            String typedMsg = scanner.nextLine();
            String finalMsg = myName + ": " + typedMsg;
            byte[] sendData = finalMsg.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                sendData, sendData.length, serverIP, serverPort);
            socket.send(sendPacket);
        }
    }
}
```

### `UDPGroupServer.java`
```java
import java.net.*;
import java.util.ArrayList;

public class UDPGroupServer {
    static ArrayList<SocketAddress> allClients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(5000);
        System.out.println("UDP Group Server Started!");
        System.out.println("Waiting for messages...");

        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
            serverSocket.receive(receivePacket);

            String msg = new String(receivePacket.getData(), 0, receivePacket.getLength());
            SocketAddress senderAddress = receivePacket.getSocketAddress();

            if (!allClients.contains(senderAddress)) {
                allClients.add(senderAddress);
                System.out.println("New Client Joined: " + senderAddress);
            }

            System.out.println("Received: " + msg);
            byte[] sendData = msg.getBytes();

            for (SocketAddress clientAddr : allClients) {
                if (!clientAddr.equals(senderAddress)) {
                    DatagramPacket sendPacket = new DatagramPacket(
                        sendData, sendData.length, clientAddr);
                    serverSocket.send(sendPacket);
                }
            }
        }
    }
}
```