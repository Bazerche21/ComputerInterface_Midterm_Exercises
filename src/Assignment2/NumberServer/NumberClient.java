package Assignment2.NumberServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class NumberClient {
    public static void main ( String[] args ) throws Exception{

        Socket socket = new Socket("localhsot", 8082);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        out.println("PRIME 17");
        System.out.println(in.readLine());

        out.println("EVEN 10");
        System.out.println(in.readLine());

        out.println("FACT 5");
        System.out.println(in.readLine());

        out.println("EXIT");
        System.out.println(in.readLine());

        socket.close();
    }
}
