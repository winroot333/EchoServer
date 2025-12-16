package io.github.winroot33;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Класс для запуска эхо сервера
 */
public class EchoServer {

    private final ConnectionExecutor connectionExecutor;
    private final int port;

    /**
     * Создание эхо сервера
     *
     * @param port           номер порта для сервера
     * @param maxConnections количество потоков для FixedThreadPool
     */
    public EchoServer(int port, int maxConnections) {
        this.port = port;
        this.connectionExecutor = new ConnectionExecutor(maxConnections);
    }

    /**
     * Запуск эхо сервера
     */
    public void start() throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                connectionExecutor.executeConnection(clientSocket);
            }
        } finally {
            connectionExecutor.shutdownGracefully();
        }
    }
}
