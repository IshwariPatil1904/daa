
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPGroupClient {

    static volatile boolean isWaiting = false;

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to Server!");

        // THREAD 1: Receive messages and ACK from Server
        Thread receiveThread = new Thread(new Runnable() {
            public void run() {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                    );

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

        // MAIN THREAD: Send messages to Server
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );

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
