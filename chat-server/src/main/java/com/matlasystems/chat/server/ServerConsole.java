package com.matlasystems.chat.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ServerConsole extends Thread {

    @Override
    @SuppressWarnings("PMD.CloseResource")
    public void run() {

        /*
         * Do not close this reader because it wraps System.in,
         * which is a shared JVM resource.
         */
        BufferedReader console =
                new BufferedReader(new InputStreamReader(System.in));

        try {

            while (true) {

                String command = console.readLine();

                if (command == null) {
                    continue;
                }

                if ("/users".equalsIgnoreCase(command)) {

                    System.out.println("\n====== ONLINE USERS =======");

                    for (String username : Server.users.keySet()) {
                        System.out.println("- " + username);
                    }

                    System.out.println("===========================\n");
                }

                else if (command.startsWith("/broadcast ")) {

                    String message = command.substring(11).trim();

                    for (ClientHandler client : Server.clients) {
                        client.sendMessage("[SERVER] " + message);
                    }

                    System.out.println("Broadcast sent.");
                }

                else if (command.startsWith("/kick ")) {

                    String username = command.substring(6).trim();

                    boolean found = false;

                    for (ClientHandler client : Server.clients) {

                        if (username.equals(client.getUsername())) {

                            client.sendMessage(
                                    "[SERVER] You have been kicked.");

                            client.disconnect();

                            found = true;
                            break;
                        }
                    }

                    if (found) {

                        System.out.println(username + " disconnected.");

                    } else {

                        System.out.println("User not found.");
                    }
                }

                else if ("/shutdown".equalsIgnoreCase(command)) {

                    System.out.println("Shutting down server...");

                    for (ClientHandler client : Server.clients) {
                        client.disconnect();
                    }

                    try {

                        sleep(1000);

                    } catch (InterruptedException e) {

                        currentThread().interrupt();
                    }

                    System.out.println("Server stopped");

                    System.exit(0);
                }

                else if ("/count".equalsIgnoreCase(command)) {

                    System.out.println(
                            "Logged In Users: " + Server.users.size());

                } else {

                    System.out.println("Unknown server command.");
                }
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}