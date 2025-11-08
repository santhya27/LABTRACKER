package server;

import java.io.*;
import java.net.*;
import database.DBConnection;

public class RequestServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("🖥 Server started on port 5000...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected!");
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String name = in.readLine();
                String issue = in.readLine();

                DBConnection.insertRequest(name, issue);

                socket.close();
                System.out.println("✅ Request stored successfully!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}