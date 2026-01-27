package ifpb.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String portEnv = System.getenv("RECEIVER_PORT");
        int port = portEnv != null ? Integer.parseInt(portEnv) : 10991;

        String serverHost = System.getenv("SERVER_HOST");
        if (serverHost == null)
            serverHost = "localhost";
        String serverPortEnv = System.getenv("SERVER_PORT");
        int serverPort = serverPortEnv != null ? Integer.parseInt(serverPortEnv) : 10992;

        String senderHost = System.getenv("SENDER_HOST");
        if (senderHost == null)
            senderHost = "localhost";
        String senderPortEnv = System.getenv("SENDER_PORT");
        int senderPort = senderPortEnv != null ? Integer.parseInt(senderPortEnv) : 10990;

        // Load persistence
        Repository.load();

        System.out.println("Connecting to Server at " + serverHost + ":" + serverPort);
        System.out.println("Connecting to Sender at " + senderHost + ":" + senderPort);

        Server server = ServerBuilder.forPort(port)
                .addService(new ReceiverServiceImpl(serverHost, serverPort, senderHost, senderPort))
                .build();

        System.out.println("Starting Receiver (Q3) on port " + port);
        server.start();
        server.awaitTermination();
    }
}
