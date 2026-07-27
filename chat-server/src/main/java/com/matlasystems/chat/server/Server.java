package com.matlasystems.chat.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import java.util.Map;

public final class Server {

    // Connected clients

    public static final List<ClientHandler> clients = 
        new CopyOnWriteArrayList<>();

    // Logged-in users
    public static final Map<String, ClientHandler> users =
        new ConcurrentHashMap<>();

    private Server() {
        throw new UnsupportedOperationException("Utility class");
    }

    @SuppressWarnings("PMD.CloseResource")
    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            System.out.println(
                    ConsoleColors.BOLD_GREEN
                            + "================================");

            System.out.println("    CHAT SERVER STARTED");
            System.out.println("    WAITING FOR CLIENTS");
            System.out.println();
            System.out.println(
                    "Commands: /users /count /broadcast /kick /shutdown");

            System.out.println(
                    "================================="
                            + ConsoleColors.RESET);

            ServerConsole console = new ServerConsole();
            console.start();

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println(
                        "New client connected: "
                                + socket.getInetAddress()
                                + ":"
                                + socket.getPort());

                ClientHandler handler = new ClientHandler(socket);

                clients.add(handler);

                System.out.println(
                        "Connected clients: "
                                + clients.size());

                handler.start();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}