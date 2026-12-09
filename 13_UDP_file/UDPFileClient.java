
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
        }
        else if (lower.endsWith(".txt") || lower.endsWith(".csv") ||
                 lower.endsWith(".md")) {
            category = "Text";
        }
        else if (lower.endsWith(".mp3") || lower.endsWith(".wav") ||
                 lower.endsWith(".aac")) {
            category = "Audio";
        }
        else if (lower.endsWith(".mp4") || lower.endsWith(".mkv") ||
                 lower.endsWith(".avi")) {
            category = "Video";
        }

        System.out.println("File Category: " + category);
        System.out.println("File Size: " + file.length() + " bytes");

        String metaData = fileName + "::" + file.length();
        byte[] metaBytes = metaData.getBytes();

        DatagramPacket metaPacket = new DatagramPacket(
            metaBytes, metaBytes.length, serverIP, serverPort);

        socket.send(metaPacket);

        System.out.println("Sent metadata: " + metaData);

        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[4096];
        int bytesRead;
        long totalSent = 0;

        while ((bytesRead = fis.read(buffer)) != -1) {
            DatagramPacket dataPacket = new DatagramPacket(
                buffer, bytesRead, serverIP, serverPort);

            socket.send(dataPacket);
            totalSent += bytesRead;
            Thread.sleep(1);
        }

        fis.close();

        byte[] eofBytes = "__EOF__".getBytes();

        DatagramPacket eofPacket = new DatagramPacket(
            eofBytes, eofBytes.length, serverIP, serverPort);

        socket.send(eofPacket);

        System.out.println("Total bytes sent: " + totalSent);

        try {
            byte[] ackBuffer = new byte[128];

            DatagramPacket ackPacket = new DatagramPacket(
                ackBuffer, ackBuffer.length);

            socket.receive(ackPacket);

            String response = new String(
                ackPacket.getData(), 0, ackPacket.getLength()).trim();

            System.out.println("Server Response: " + response);
        }
        catch (SocketTimeoutException e) {
            System.out.println("Server response timeout.");
        }

        socket.close();
        sc.close();

        System.out.println("Client socket closed.");
    }
}
