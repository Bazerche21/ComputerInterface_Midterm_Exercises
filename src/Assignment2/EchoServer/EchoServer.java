package Assignment2.EchoServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;

public class EchoServer {

    private static final int PORT = 8081;

    public static void main ( String[] args ) {
        System.out.println("Server started on port " + PORT);

        try(ServerSocket socket = new ServerSocket(PORT)) {
            while (true){
                Socket clientSocket = socket.accept();
                System.out.println("Cliend connected");

                new Thread(() -> handleClient(clientSocket)).start();
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket){
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            String input;

        while ((input = in.readLine()) != null){
            input = input.trim();

            if(input.equalsIgnoreCase("EXIT")){
                out.println("Goodbye!");
                return;
            }

            EchoTask task = new EchoTask(input,out);
            new Thread(task).start();
        }
        }catch (IOException e){
            e.printStackTrace();
        }finally {
            try {
                socket.close();
                System.out.println("Cliend disconnected");
            }catch (Exception ignored){}
        }
    }

    static class EchoTask implements Runnable{

        private final String input;
        private final PrintWriter out;

        public EchoTask(String input, PrintWriter out){
            this.input = input;
            this.out = out;
        }


        @Override
        public void run () {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + ": Received -> " + input);

            String response = processCommand(input);

            out.println(response);
        }

        private String processCommand(String input){
            if(input.equalsIgnoreCase("TIME")){
                return "Current time: " + LocalDateTime.now();
            }

            if(input.startsWith("ECHO ")){
                return input.substring(5);
            }

            return "ERROR: Unknown command";
        }
    }
}
