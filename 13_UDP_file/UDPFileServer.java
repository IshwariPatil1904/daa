
import java.io.*;
import java.net.*;

public class UDPFileServer {
    public static void main(String[] args) throws Exception {
        int port = 4000;

        InetAddress bindAddress = InetAddress.getByName("127.0.0.1");

        DatagramSocket serverSocket = new DatagramSocket(port, bindAddress);

        System.out.println("UDP File Server listening on port " + port);

        while (true) {
            System.out.println("\nWaiting for file transmission...");

            byte[] metaBuffer = new byte[1024];

            DatagramPacket metaPacket = new DatagramPacket(
                metaBuffer, metaBuffer.length);

            serverSocket.receive(metaPacket);

            String metaString = new String(
                metaPacket.getData(), 0, metaPacket.getLength()).trim();

            if (metaString.equalsIgnoreCase("EXIT")) {
                System.out.println("Server shutting down.");
                break;
            }

            String[] metaParts = metaString.split("::");

            String fileName = metaParts[0];
            long expectedSize = Long.parseLong(metaParts[1]);

            System.out.println("Incoming file: " + fileName);
            System.out.println("Expected size: " + expectedSize + " bytes");

            File outFile = new File("received_" + fileName);

            FileOutputStream fos = new FileOutputStream(outFile);

            byte[] dataBuffer = new byte[4096];
            long totalReceived = 0;

            while (true) {
                DatagramPacket dataPacket = new DatagramPacket(
                    dataBuffer, dataBuffer.length);

                serverSocket.receive(dataPacket);

                int length = dataPacket.getLength();

                if (length == 7) {
                    String marker = new String(
                        dataPacket.getData(), 0, length);

                    if (marker.equals("__EOF__")) {
                        break;
                    }
                }

                fos.write(dataPacket.getData(), 0, length);
                totalReceived += length;
            }

            fos.flush();
            fos.close();

            System.out.println("File saved as: " + outFile.getName());
            System.out.println("Bytes received: " + totalReceived + " / " + expectedSize);

            String ackMsg;

            if (totalReceived == expectedSize) {
                ackMsg = "SUCCESS";
            }
            else {
                ackMsg = "INCOMPLETE";
            }

            byte[] ackBytes = ackMsg.getBytes();

            DatagramPacket ackPacket = new DatagramPacket(
                ackBytes, ackBytes.length,
                metaPacket.getAddress(), metaPacket.getPort());

            serverSocket.send(ackPacket);

            System.out.println("Confirmation: " + ackMsg);
        }

        serverSocket.close();

        System.out.println("Server socket closed.");
    }
}
