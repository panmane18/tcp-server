import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class MultiThreadedTCPServer {

    public static void main(String[] args) throws IOException {
        int port = 1729;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server started on port " + port);

        ExecutorService threadPool = Executors.newCachedThreadPool();

        while (true) {
            System.out.println("Waiting for a client to connect...");
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected");

            threadPool.execute(() -> handleClient(clientSocket));
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (InputStream input = clientSocket.getInputStream();
             OutputStream output = clientSocket.getOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead = input.read(buffer);

            if (bytesRead == -1) {
                System.out.println("No data received");
                return;
            }

            System.out.println("Processing the request...");
            Thread.sleep(8000); // simulate 8 seconds of processing

            String httpResponse = "HTTP/1.1 200 OK\r\n\r\nHello, World!\r\n";
            output.write(httpResponse.getBytes());
            output.flush();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
