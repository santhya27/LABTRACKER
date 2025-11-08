package client;

import java.io.*;
import java.net.*;

public class RequestClient {
    public static void sendRequest(String name, String issue) {
        try (Socket socket = new Socket("localhost", 5000)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(name);
            out.println(issue);
            System.out.println("Request sent to server!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}