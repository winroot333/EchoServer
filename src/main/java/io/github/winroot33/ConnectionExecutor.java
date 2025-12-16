package io.github.winroot33;

import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Обертка над ExecutorService для удобного создания новых соединений с клиентами
 */
public class ConnectionExecutor {
    private final ExecutorService threadPool;

    /**
     * Создание пула потоков с указанным количеством
     *
     * @param maxConnections количество потоков для FixedThreadPool
     */
    public ConnectionExecutor(int maxConnections) {
        this.threadPool = Executors.newFixedThreadPool(maxConnections);
    }

    /**
     * Обработка подключения нового клиента, создание и отправка задачи в ExecutorService
     *
     * @param clientSocket сокет с соединением нового клиента
     */
    public void executeConnection(Socket clientSocket) {
        Runnable connectionHandler = new ClientConnectionHandler(clientSocket);
        threadPool.execute(connectionHandler);
    }

    /**
     * Корректная остановка пула потоков
     */
    public void shutdownGracefully() {
        threadPool.shutdown();
        try {
            if (!threadPool.awaitTermination(30, TimeUnit.SECONDS)) {
                threadPool.shutdownNow();
            }
        } catch (InterruptedException e) {
            threadPool.shutdownNow();
        }
    }
}
