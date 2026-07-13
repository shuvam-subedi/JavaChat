package server;

import java.io.*;
import java.net.*;
import java.util.Map;

public class ClientHandler implements Runnable{
    private final Socket socket;
    private final Map<String, ClientHandler> onlineClients;

    private PrintWriter out;
    private BufferedReader in;
    private String username;

    public ClientHandler(Socket socket, Map<String, ClientHandler> onlineClients){
        this.socket = socket;
        this.onlineClients = onlineClients;
    }
}
