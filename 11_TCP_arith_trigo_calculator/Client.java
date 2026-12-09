
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic Operations");
        System.out.println("2. Trigonometric Operations");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            arithmetic(sc);
        }
        else if (choice == 2) {
            trigonometric(sc);
        }
        else if (choice == 3) {
            System.out.println("Client closed.");
        }
        else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void arithmetic(Scanner sc) {
        try {
            Socket socket = new Socket("127.0.0.1", 5002);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                System.out.print("Enter first number (or bye): ");
                String a = sc.nextLine().trim();

                if (a.equalsIgnoreCase("bye")) {
                    out.println("bye");
                    break;
                }

                System.out.print("Enter second number: ");
                String b = sc.nextLine().trim();

                System.out.print("Enter operator (+, -, *, /): ");
                String op = sc.nextLine().trim();

                out.println(a);
                out.println(b);
                out.println(op);

                System.out.println("Server: " + in.readLine());
            }

            socket.close();
            System.out.println("Arithmetic client disconnected.");
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void trigonometric(Scanner sc) {
        try {
            Socket socket = new Socket("127.0.0.1", 5003);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                System.out.print("Enter function (sin, cos, tan) or bye: ");
                String function = sc.nextLine().trim();

                if (function.equalsIgnoreCase("bye")) {
                    out.println("bye");
                    break;
                }

                if (!function.equalsIgnoreCase("sin") &&
                    !function.equalsIgnoreCase("cos") &&
                    !function.equalsIgnoreCase("tan")) {
                    System.out.println("Invalid function.");
                    continue;
                }

                System.out.print("Enter angle in degrees: ");
                String angle = sc.nextLine().trim();

                out.println(function);
                out.println(angle);

                System.out.println("Server: " + in.readLine());
            }

            socket.close();
            System.out.println("Trigonometric client disconnected.");
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
