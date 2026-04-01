package Assignment2.FileComapare;

import java.io.*;
import java.net.Socket;

public class FileCompareClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 8083);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        out.println("COMPARE file1.txt file2.txt");
        System.out.println(in.readLine());

        out.println("EXIT");
        System.out.println(in.readLine());

        socket.close();
    }
}