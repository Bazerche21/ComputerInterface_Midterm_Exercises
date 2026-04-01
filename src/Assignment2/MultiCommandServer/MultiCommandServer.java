package Assignment2.MultiCommandServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MultiCommandServer {

    private static final int PORT = 8082;

    public static void main(String[] args) {
        System.out.println("Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected");

                new Thread(() -> handleClient(clientSocket)).start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    public static void handleClient(Socket socket) {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);
        ) {
            String input;

            while ((input = in.readLine()) != null) {
                input = input.trim();

                // EXIT command
                if (input.equalsIgnoreCase("EXIT")) {
                    out.println("Goodbye");
                    break;
                }

                if (input.isEmpty()) {
                    out.println("ERROR: Empty input");
                    continue;
                }

                // 🔥 THIS IS THE KEY (same as your prof style)
                NumberTask task = new NumberTask(input, out);
                new Thread(task).start();
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        } finally {
            try {
                socket.close();
                System.out.println("Client disconnected");
            } catch (IOException ignored) {}
        }
    }
}