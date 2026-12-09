
import java.net.*;
import java.util.ArrayList;

public class UDPGroupServer {

    // Store IP address and port of all clients
    static ArrayList<SocketAddress> allClients = new ArrayList<>();

    public static void main(String[] args) throws Exception {

        DatagramSocket serverSocket = new DatagramSocket(5000);

        System.out.println("UDP Group Server Started!");
        System.out.println("Waiting for messages...");

        byte[] buffer = new byte[1024];

        // MAIN THREAD: Receive and broadcast messages
        while (true) {

            // Receive packet from any client
            DatagramPacket receivePacket =
                new DatagramPacket(buffer, buffer.length);

            serverSocket.receive(receivePacket);

            String msg = new String(
                receivePacket.getData(),
                0,
                receivePacket.getLength()
            );

            SocketAddress senderAddress =
                receivePacket.getSocketAddress();

            // Add new client to the list
            if (!allClients.contains(senderAddress)) {

                allClients.add(senderAddress);

                System.out.println(
                    "New Client Joined: " + senderAddress
                );
            }

            System.out.println("Received: " + msg);

            // Broadcast message to all clients except sender
            byte[] sendData = msg.getBytes();

            for (SocketAddress clientAddr : allClients) {

                if (!clientAddr.equals(senderAddress)) {

                    DatagramPacket sendPacket = new DatagramPacket(
                        sendData,
                        sendData.length,
                        clientAddr
                    );

                    serverSocket.send(sendPacket);
                }
            }
        }
    }
}
