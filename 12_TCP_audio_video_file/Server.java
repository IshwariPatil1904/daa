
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
        }
        else if (choice == 2) {
            receiveFile(5005, "VIDEO", 65536);
        }
        else {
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

            DataInputStream input = new DataInputStream(
                new BufferedInputStream(socket.getInputStream()));

            DataOutputStream output = new DataOutputStream(
                new BufferedOutputStream(socket.getOutputStream()));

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
                (bytesRead = input.read(buffer, 0,
                (int) Math.min(buffer.length, fileSize - totalReceived))) != -1) {

                fileOut.write(buffer, 0, bytesRead);
                totalReceived += bytesRead;
            }

            fileOut.flush();
            fileOut.close();

            if (totalReceived == fileSize) {
                System.out.println("File received successfully.");
                System.out.println("Saved as: " + receivedFile.getName());

                output.writeUTF(type + "_TRANSFER_COMPLETE");
            }
            else {
                System.out.println("File reception incomplete.");

                output.writeUTF(type + "_TRANSFER_FAILED");
            }

            output.flush();

            socket.close();
            serverSocket.close();

            System.out.println("Server connection closed.");

        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
