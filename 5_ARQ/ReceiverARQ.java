import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ReceiverARQ {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(3333);
        System.out.println("Stop-and-Wait ARQ Receiver Started.");
        System.out.println("Waiting for sender...");

        Socket connection = server.accept();
        System.out.println("Sender connected!");

        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        PrintWriter writer = new PrintWriter(connection.getOutputStream(), true);
        Scanner input = new Scanner(System.in);

        int expectedFrame = 0;

        while (true) {
            String received = reader.readLine();
            if (received == null) {
                break;
            }

            String[] tokens = received.split(":");
            if (tokens.length == 2 && tokens[0].equals("Frame")) {
                int frameNumber = Integer.parseInt(tokens[1].trim());
                System.out.println("\n[<-] Received Frame " + frameNumber);
                System.out.print("Action [1 = Accept, 0 = Drop]: ");
                int choice = input.nextInt();

                if (choice == 0) {
                    System.out.println("[!] Frame " + frameNumber + " dropped manually.");
                    continue;
                }

                if (choice == 1) {
                    if (frameNumber == expectedFrame) {
                        System.out.println("[+] Frame " + frameNumber + " accepted.");
                        expectedFrame = 1 - expectedFrame;
                    } else {
                        System.out.println("[-] Duplicate Frame " + frameNumber + " detected. Discarding.");
                    }

                    String acknowledgement = "ACK:" + expectedFrame;
                    writer.println(acknowledgement);
                    System.out.println("[->] Sent " + acknowledgement);
                }
            }
        }
    }
}