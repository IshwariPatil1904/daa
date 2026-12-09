import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. URL to IP (Forward DNS)");
            System.out.println("2. IP to URL/Host (Reverse DNS)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 3) {
                break;
            }

            try {
                if (choice == 1) {
                    System.out.print("Enter Host/URL (e.g., google.com): ");
                    String host = sc.nextLine().trim();
                    host = host.replace("http://", "").replace("https://", "").split("/")[0];

                    InetAddress[] addresses = InetAddress.getAllByName(host);
                    for (InetAddress addr : addresses) {
                        System.out.println("IP Address: " + addr.getHostAddress());
                    }
                } else if (choice == 2) {
                    System.out.print("Enter IP Address (e.g., 8.8.8.8): ");
                    String ip = sc.nextLine().trim();

                    InetAddress addr = InetAddress.getByName(ip);
                    System.out.println("Host Name: " + addr.getHostName());
                } else {
                    System.out.println("Invalid choice.");
                }
            } catch (UnknownHostException e) {
                System.out.println("Error: Unable to resolve address.");
            }
        }
        sc.close();
    }
}