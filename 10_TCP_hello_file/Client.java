
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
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
                        Socket s = new Socket("localhost", 5000);
                        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                        while (true) {
                            System.out.print("Client: ");
                            String msg = sc.nextLine();
                            out.println(msg);

                            if (msg.equalsIgnoreCase("stop"))
                                break;

                            String reply = in.readLine();
                            System.out.println("Server: " + reply);

                            if (reply == null || reply.equalsIgnoreCase("stop"))
                                break;
                        }

                        s.close();
                    } catch (Exception e) {
                        System.out.println("Connection error.");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter file name: ");
                        String fileName = sc.nextLine();
                        File file = new File(fileName);

                        if (!file.exists() || !file.isFile()) {
                            System.out.println("File does not exist.");
                            break;
                        }

                        String name = file.getName().toLowerCase();

                        if (!(name.endsWith(".txt") || name.endsWith(".md") ||
                              name.endsWith(".csv") || name.endsWith(".html") ||
                              name.endsWith(".xml") || name.endsWith(".json") ||
                              name.endsWith(".java") || name.endsWith(".c") ||
                              name.endsWith(".cpp") || name.endsWith(".py") ||
                              name.endsWith(".pdf") || name.endsWith(".doc") ||
                              name.endsWith(".docx"))) {
                            System.out.println("File type not permitted.");
                            break;
                        }

                        Socket socket = new Socket("localhost", 5001);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeUTF(file.getName());
                        out.writeLong(file.length());

                        FileInputStream fin = new FileInputStream(file);
                        byte[] buffer = new byte[4096];
                        int n;
                        long total = 0;

                        while ((n = fin.read(buffer)) != -1) {
                            out.write(buffer, 0, n);
                            total += n;
                        }

                        out.flush();
                        fin.close();

                        String response = in.readUTF();

                        if (response.equals("SUCCESS"))
                            System.out.println("File sent successfully: " + total + " bytes.");
                        else
                            System.out.println("Transfer failed.");

                        socket.close();
                    } catch (Exception e) {
                        System.out.println("File transfer error.");
                    }
                    break;

                case 3:
                    System.out.println("Client closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
