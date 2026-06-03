import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected");

        BufferedReader br = new BufferedReader(
            new InputStreamReader(s.getInputStream())
        );

        System.out.println("Message: " + br.readLine());

        ss.close();
    }
}