package server;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Server{
    private static final int port = 5000;
    private static final Map<String, ClientHandler> onlineClients = new ConcurrentHashMap<>();

    public static void main(String[] args){
        System.out.println("JavaChat-Server");
        System.out.println("Starting server on port: " + port);
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Server started. Waiting for clients. ");
            while(true){
                Socket clientSocket = serverSocket.accept();
                System.out.println("New connection from: " + clientSocket.getInetAddress().getHostAddress());
                ClientHandler clientHandler = new ClientHandler(clientSocket, onlineClients);
                new Thread(clientHandler).start();
            }
        } catch(IOException e){
            System.err.println("Server erro: " + e.getMessage());
        }
    }
}