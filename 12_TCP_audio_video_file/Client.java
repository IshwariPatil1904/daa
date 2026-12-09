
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
        }
        else if (choice == 2) {
            sendFile(sc, 5005, "VIDEO", 65536);
        }
        else if (choice == 3) {
            System.out.println("Client closed.");
        }
        else {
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
                valid = lower.endsWith(".wav") || lower.endsWith(".mp3")
                     || lower.endsWith(".aac") || lower.endsWith(".ogg")
                     || lower.endsWith(".flac") || lower.endsWith(".m4a");
            }
            else {
                valid = lower.endsWith(".mp4") || lower.endsWith(".mkv")
                     || lower.endsWith(".avi") || lower.endsWith(".mov")
                     || lower.endsWith(".flv") || lower.endsWith(".wmv");
            }

            if (!valid) {
                System.out.println("Invalid file format.");
                return;
            }

            Socket socket = new Socket("127.0.0.1", port);

            DataOutputStream output = new DataOutputStream(
                new BufferedOutputStream(socket.getOutputStream()));

            DataInputStream input = new DataInputStream(
                new BufferedInputStream(socket.getInputStream()));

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
            }
            else {
                System.out.println("File transfer failed.");
            }

            socket.close();
            System.out.println("Client connection closed.");

        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
