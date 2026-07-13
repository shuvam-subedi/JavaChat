package client;

@FunctionalInterface
public interface MessageListener{
    void onMessage(String message);
}
