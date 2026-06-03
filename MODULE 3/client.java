import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to server (localhost)
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader console = new BufferedReader(
                    new InputStreamReader(System.in));

            String message;

            while (true) {
                // Send to server
                System.out.print("You: ");
                message = console.readLine();
                output.println(message);

                if (message.equalsIgnoreCase("exit")) break;

                // Receive from server
                String response = input.readLine();
                System.out.println("Server: " + response);
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
