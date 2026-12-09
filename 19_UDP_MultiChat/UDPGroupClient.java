
import java.net.*;
import java.util.Scanner;

public class UDPGroupClient {

    public static void main(String[] args) throws Exception {

        // Create socket with a random available port
        DatagramSocket socket = new DatagramSocket(0);

        InetAddress serverIP = InetAddress.getByName("localhost");
        int serverPort = 5000;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your Name: ");
        String myName = scanner.nextLine();

        System.out.println("Welcome to UDP Group Chat, " + myName);
        System.out.println("Start typing messages...");

        // THREAD 1: Receive broadcast messages from Server
        Thread receiveThread = new Thread(new Runnable() {

            public void run() {

                try {
                    byte[] buffer = new byte[1024];

                    while (true) {

                        DatagramPacket receivePacket =
                            new DatagramPacket(buffer, buffer.length);

                        socket.receive(receivePacket);

                        String incomingMsg = new String(
                            receivePacket.getData(),
                            0,
                            receivePacket.getLength()
                        );

                        System.out.println(incomingMsg);
                    }

                } catch (Exception e) {
                    System.out.println("Connection closed.");
                }
            }
        });

        receiveThread.start();

        // MAIN THREAD: Send messages to Server
        while (true) {

            String typedMsg = scanner.nextLine();

            // Attach client name to message
            String finalMsg = myName + ": " + typedMsg;

            byte[] sendData = finalMsg.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                sendData,
                sendData.length,
                serverIP,
                serverPort
            );

            socket.send(sendPacket);
        }
    }
}
