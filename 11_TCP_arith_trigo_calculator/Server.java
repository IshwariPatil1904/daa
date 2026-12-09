
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("1. Arithmetic Server");
        System.out.println("2. Trigonometric Server");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            arithmeticServer();
        }
        else if (choice == 2) {
            trigonometricServer();
        }
        else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void arithmeticServer() {
        try {
            ServerSocket serverSocket = new ServerSocket(5002);
            System.out.println("Arithmetic Server listening on port 5002...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                String firstNumber = in.readLine();

                if (firstNumber == null || firstNumber.equalsIgnoreCase("bye")) {
                    break;
                }

                double a = Double.parseDouble(firstNumber.trim());
                double b = Double.parseDouble(in.readLine().trim());
                char op = in.readLine().trim().charAt(0);

                double result = 0;
                boolean valid = true;

                switch (op) {
                    case '+':
                        result = a + b;
                        break;

                    case '-':
                        result = a - b;
                        break;

                    case '*':
                        result = a * b;
                        break;

                    case '/':
                        if (b == 0) {
                            out.println("Error: Division by zero");
                            valid = false;
                        }
                        else {
                            result = a / b;
                        }
                        break;

                    default:
                        out.println("Error: Invalid operator");
                        valid = false;
                }

                if (valid) {
                    System.out.println("Computed: " + a + " " + op + " " + b + " = " + result);
                    out.println("Result = " + result);
                }
            }

            System.out.println("Client disconnected.");
            socket.close();
            serverSocket.close();
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void trigonometricServer() {
        try {
            ServerSocket serverSocket = new ServerSocket(5003);
            System.out.println("Trigonometric Server listening on port 5003...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                String function = in.readLine();

                if (function == null || function.equalsIgnoreCase("bye")) {
                    break;
                }

                function = function.trim();

                String angleInput = in.readLine();

                if (angleInput == null) {
                    break;
                }

                double angle = Double.parseDouble(angleInput.trim());
                double radians = Math.toRadians(angle);

                double result = 0;
                boolean valid = true;

                if (function.equalsIgnoreCase("sin")) {
                    result = Math.sin(radians);
                }
                else if (function.equalsIgnoreCase("cos")) {
                    result = Math.cos(radians);
                }
                else if (function.equalsIgnoreCase("tan")) {
                    double cosVal = Math.cos(radians);

                    if (Math.abs(cosVal) < 1e-10) {
                        out.println("Error: Tan is undefined for " + angle + " degrees");
                        valid = false;
                    }
                    else {
                        result = Math.tan(radians);
                    }
                }
                else {
                    out.println("Error: Invalid trigonometric function");
                    valid = false;
                }

                if (valid) {
                    if (Math.abs(result) < 1e-10) {
                        result = 0.0;
                    }

                    System.out.println("Computed: " + function + "(" + angle + ") = " + result);
                    out.println("Result = " + result);
                }
            }

            System.out.println("Client disconnected.");
            socket.close();
            serverSocket.close();
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
