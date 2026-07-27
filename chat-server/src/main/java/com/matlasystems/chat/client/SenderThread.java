package com.matlasystems.chat.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class SenderThread extends Thread {

    private final PrintWriter writer;

    public SenderThread(PrintWriter writer) {
        this.writer = writer;
    }

    /**
     * Reads commands from the console and sends them to the server.
     * <p>
     * The BufferedReader intentionally wraps {@code System.in} and is not
     * closed, because closing it would also close the JVM's standard input.
     */
    @Override
    @SuppressWarnings("PMD.CloseResource")
    public void run() {

        BufferedReader keyboard =
                new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Type commands.");

        try {

            while (ClientState.RUNNING.get()) {

                String input = keyboard.readLine();

                if (input == null) {
                    break;
                }

                writer.println(input);

                if ("QUIT".equalsIgnoreCase(input)) {

                    ClientState.RUNNING.set(false);

                    writer.println("QUIT");

                    break;
                }

            }

            System.out.println("Sender thread stopped.");

        } catch (IOException e) {

            if (ClientState.RUNNING.get()) {
                System.out.println("Sender thread terminated.");
            }
        }
    }
}