package Assignment2.PrimeServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class PrimeClient {
    public static void main ( String[] args ) throws Exception {
        Socket socket = new Socket("localhost", 8000);

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.println("Enter number: ");
        String number = input.readLine();

        out.println(number);

        System.out.println("Server says: " + in.readLine());

        socket.close();
    }
}
