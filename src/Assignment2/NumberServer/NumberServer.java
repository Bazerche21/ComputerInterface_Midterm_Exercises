package Assignment2.NumberServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class NumberServer {

    private static final int PORT = 8082;

    public static void main ( String[] args ) {
        System.out.println("Server started on port " + PORT);

        try(ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true){
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected");

                new Thread(() -> handleClient(clientSocket)).start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    public static void handleClient(Socket socket){
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                ) {
            String input;

            while ((input = in.readLine()) != null){
                input = input.trim();

                if(input.equalsIgnoreCase("EXIT")){
                    out.println("Goodbye");
                    break;
                }

            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}

