package client;

import java.io.*;
import java.net.*;

public class Client{
    private static final String host = "localhost";
    private static final int port = 5000;

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private MessageListener listener;
    private boolean running = false;

    public boolean connect(){
        try {
            socket = new Socket(host, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            running = true;
            new Thread(this::receiveLoop).start();
            return true;
        } catch(IOException e){
            System.err.println("Cannot connect to server: " + e.getMessage());
            return false;
        }
    }

    public void disconnect() {
        running = false;
        try{
            if (socket != null) socket.close();
        } catch(IOException ignored) {}
    }

    private void receiveLoop(){
        try{
            String line;
            while (running && (line = in.readLine()) != null){
                if (listener != null) listener.onMessage(line);
            }
        } catch(IOException e){
            if (running) listener.onMessage("Error: Connection lost. ");
        }
    }
}