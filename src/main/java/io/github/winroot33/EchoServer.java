package io.github.winroot33;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServer {

    public void start(int portNumber) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(portNumber)) {
            System.out.println("Server started");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                var serverThread = new EchoServerThread(clientSocket);
                serverThread.start();

                System.out.printf("Thread: %s started\n",serverThread.getName());
            }
        }
    }
}
