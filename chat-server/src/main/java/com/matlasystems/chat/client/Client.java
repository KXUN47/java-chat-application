package com.matlasystems.chat.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public final class Client {

    private Client() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static void main(String[] args) {

        try (
                Socket socket = new Socket("localhost", 5000);
                PrintWriter writer = new PrintWriter(
                        socket.getOutputStream(), true);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()))
        ) {

            System.out.println("Connected to server.");

            SenderThread sender = new SenderThread(writer);
            ReceiverThread receiver = new ReceiverThread(reader);

            sender.start();
            receiver.start();

            /*
             * Wait for both threads to complete before closing
             * the socket and associated streams.
             */
            sender.join();
            receiver.join();

        } catch (IOException e) {

            System.out.println("Unable to connect to server.");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Client interrupted.");

        }

        System.out.println("Client terminated.");
    }
}