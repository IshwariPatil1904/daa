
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
