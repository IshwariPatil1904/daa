import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SenderARQ {
    public static void main(String[] args) throws Exception {
        Socket client = new Socket("localhost", 3333);
        client.setSoTimeout(20000);
        System.out.println("Stop-and-Wait ARQ Sender Started.");

        BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
        PrintWriter writer = new PrintWriter(client.getOutputStream(), true);
        Scanner input = new Scanner(System.in);

        int sequence = 0;

        while (true) {
            System.out.print("\nPress Enter to send Frame " + sequence + ": ");
            input.nextLine();
            boolean success = false;
            while (!success) {
                String frame = "Frame:" + sequence;
                writer.println(frame);
                System.out.println("[->] Sent Frame " + sequence);

                try {
                    String response = reader.readLine();
                    if (response == null) {
                        break;
                    }
                    System.out.println("[<-] Received: " + response);

                    int nextSequence = 1 - sequence;
                    if (response.equals("ACK:" + nextSequence)) {
                        System.out.println("[+] Frame successfully transmitted.");
                        sequence = nextSequence;
                        success = true;
                    } else {
                        System.out.println("[-] Wrong ACK received. Waiting for timeout...");
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("[!] Timeout! Sending Frame " + sequence + " again...");
                }
            }
        }
    }
}