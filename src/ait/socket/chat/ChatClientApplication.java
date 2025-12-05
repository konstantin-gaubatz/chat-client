package ait.socket.chat;

import java.io.*;
import java.net.Socket;

public class ChatClientApplication {

    public static void main(String[] args) {

        String serverIp = "127.0.0.1"; // localhost
        int serverPort = 9000;

        try (Socket socket = new Socket(serverIp, serverPort);) {

            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();

            PrintWriter socketWriter = new PrintWriter(outputStream, true);
            BufferedReader socketReader = new BufferedReader(new InputStreamReader(inputStream));

            Thread senderThread = new Thread(new MessageSender(socketWriter));
            senderThread.start();

            Thread readerThread = new Thread(new MessageReader(socketReader, socket));
            readerThread.setDaemon(true);
            readerThread.start();

            senderThread.join();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}