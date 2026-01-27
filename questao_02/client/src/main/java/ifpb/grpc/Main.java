package ifpb.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        String senderHost = System.getenv("SENDER_HOST");
        if (senderHost == null)
            senderHost = "localhost";

        String senderPortEnv = System.getenv("SENDER_PORT");
        int senderPort = senderPortEnv != null ? Integer.parseInt(senderPortEnv) : 10990;

        ManagedChannel channel = ManagedChannelBuilder.forAddress(senderHost, senderPort)
                .usePlaintext()
                .build();

        SenderServiceGrpc.SenderServiceBlockingStub stub = SenderServiceGrpc.newBlockingStub(channel);

        String id = "msg-001";
        String text = "Hello gRPC";

        System.out.println("Sending message: " + text);
        stub.sendMessage(MessageRequest.newBuilder().setId(id).setText(text).build());

        while (true) {
            Thread.sleep(2000);
            System.out.println("Polling for result...");
            try {
                MessageResultResponse response = stub.getMessage(MessageIdRequest.newBuilder().setId(id).build());
                System.out.println("Got result: " + response.getHash());
                break;
            } catch (Exception e) {
                // Ignore
            }
        }
    }
}
