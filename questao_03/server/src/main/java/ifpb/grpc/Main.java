package ifpb.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String portEnv = System.getenv("SERVER_PORT");
        int port = portEnv != null ? Integer.parseInt(portEnv) : 10992;

        Server server = ServerBuilder.forPort(port)
                .addService(new ServerServiceImpl())
                .build();

        System.out.println("Starting server on port " + port);
        server.start();
        server.awaitTermination();
    }
}
