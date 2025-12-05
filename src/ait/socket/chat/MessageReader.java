package ait.socket.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.Socket;

public class MessageReader implements Runnable {
    private final BufferedReader reader;
    private final Socket socket;

    public MessageReader(BufferedReader reader, Socket socket) {
        this.reader = reader;
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            String response = reader.readLine();

            while (response != null) {
                System.out.println(response);
                response = reader.readLine();
            }

            System.out.println(
                    "Connection: " + socket.getInetAddress() + ":" + socket.getPort() + ", closed by client");

        } catch (IOException error) {
            error.printStackTrace();
        }


    }
}
