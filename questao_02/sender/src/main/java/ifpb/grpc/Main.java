package ifpb.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;
import java.util.Timer;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String portEnv = System.getenv("SENDER_PORT");
        int port = portEnv != null ? Integer.parseInt(portEnv) : 10990;

        String receiverHost = System.getenv("RECEIVER_HOST");
        if (receiverHost == null)
            receiverHost = "localhost";

        String receiverPortEnv = System.getenv("RECEIVER_PORT");
        int receiverPort = receiverPortEnv != null ? Integer.parseInt(receiverPortEnv) : 10991;

        // Start Background Tasks
        Timer timer = new Timer();
        timer.schedule(new Tasks.SendTask(receiverHost, receiverPort), 3000, 5000);
        timer.schedule(new Tasks.GetResultTask(receiverHost, receiverPort), 2000, 5000);

        Server server = ServerBuilder.forPort(port)
                .addService(new SenderServiceImpl())
                .build();

        System.out.println("Starting Sender on port " + port);
        server.start();
        server.awaitTermination();
    }
}
