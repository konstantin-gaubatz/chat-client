package ait.socket.chat;

import java.io.PrintWriter;
import java.util.Scanner;

public class MessageSender implements Runnable {

    private final PrintWriter writer;


    public MessageSender(PrintWriter writer) {
        this.writer = writer;
    }

    @Override
    public void run() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your message, or 'exit' to quit: ");
        String message = scanner.nextLine();
        while (!"exit".equalsIgnoreCase(message)) {
            writer.println(message);
            message = scanner.nextLine();
        }
    }
}
