package Assignment2.EchoServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class EchoClient {
    public static void main ( String[] args ) throws Exception {
        Socket socket = new Socket("localhost", 8081);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        out.println("Echo hello world");
        System.out.println(in.readLine());

        out.println("TIME");
        System.out.println(in.readLine());

        out.println("INVALID");
        System.out.println(in.readLine());

        out.println("EXIT");
        System.out.println(in.readLine());

        socket.close();
    }
}
