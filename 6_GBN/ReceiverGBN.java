import java.net.*;
import java.io.*;
import java.util.Random;

public class ReceiverGBN {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(3333);
        System.out.println("Receiver is running...");

        Socket socket = serverSocket.accept();
        System.out.println("Sender Connected...");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        int expectedSeq = 0;
        Random rand = new Random();

        while (true) {
            try {
                String data = in.readUTF();
                String[] parts = data.split(":");

                if (parts.length == 3 && parts[0].equals("Frame")) {
                    int receivedAbs = Integer.parseInt(parts[1].trim());
                    int receivedSeqNo = Integer.parseInt(parts[2].trim());

                    System.out.println("Arrived: Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");

                    // 30% chance to drop the packet
                    if (rand.nextInt(10) < 3) {
                        System.out.println("Simulated Drop for Frame " + receivedAbs + " (SeqNo: " + receivedSeqNo + ")");
                        continue;
                    }

                    if (receivedAbs == expectedSeq) {
                        String ackMsg = "ACK:" + expectedSeq + " (SeqNo:" + receivedSeqNo + ")";
                        out.writeUTF("ACK:" + expectedSeq + ":" + receivedSeqNo);
                        System.out.println("Sent " + ackMsg);
                        expectedSeq++;
                    } else {
                        System.out.println("Out of order! Discarding Frame " + receivedAbs);
                        if (expectedSeq > 0) {
                            int lastAcked = expectedSeq - 1;
                            out.writeUTF("ACK:" + lastAcked + ":CUMULATIVE");
                            System.out.println("Resent cumulative ACK:" + lastAcked);
                        }
                    }
                }
            } catch (EOFException e) {
                System.out.println("Sender finished transmitting. Closing receiver.");
                break;
            }
        }

        socket.close();
        serverSocket.close();
    }
}