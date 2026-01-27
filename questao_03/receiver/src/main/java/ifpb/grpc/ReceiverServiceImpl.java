package ifpb.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

/**
 * Service implementation for the gRPC Receiver in Q3.
 * Supports persistence and pushing results back to Sender.
 */
public class ReceiverServiceImpl extends ReceiverServiceGrpc.ReceiverServiceImplBase {

    private final ServerServiceGrpc.ServerServiceBlockingStub serverStub;
    private final SenderServiceGrpc.SenderServiceBlockingStub senderStub;

    /**
     * Constructor initializing connections to Server and Sender.
     * 
     * @param serverHost Server Hostname.
     * @param serverPort Server Port.
     * @param senderHost Sender Hostname.
     * @param senderPort Sender Port.
     */
    public ReceiverServiceImpl(String serverHost, int serverPort, String senderHost, int senderPort) {
        ManagedChannel serverChannel = ManagedChannelBuilder.forAddress(serverHost, serverPort)
                .usePlaintext()
                .build();
        serverStub = ServerServiceGrpc.newBlockingStub(serverChannel);

        ManagedChannel senderChannel = ManagedChannelBuilder.forAddress(senderHost, senderPort)
                .usePlaintext()
                .build();
        senderStub = SenderServiceGrpc.newBlockingStub(senderChannel);
    }

    /**
     * Receives a message, processes it via Server, persists result, and pushes to
     * Sender.
     * 
     * @param request          The message request.
     * @param responseObserver Observer to confirm delivery.
     */
    @Override
    public void delivery(MessageRequest request, StreamObserver<Empty> responseObserver) {
        System.out.println("Received Q3 delivery request: " + request.getId());

        try {
            // 1. Process with Server
            MessageResultResponse result = serverStub.print(request);
            System.out.println("Got result from server: " + result.getHash());

            // 2. Persist locally (Reliability)
            Repository.results.add(result);
            Repository.save();

            // 3. Push to Sender
            try {
                System.out.println("Pushing result to Sender...");
                senderStub.deliverResult(result);
                System.out.println("Push successful.");
            } catch (Exception e) {
                System.err.println("Failed to push result to Sender: " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    /**
     * Legacy method for polling (disabled in Q3).
     * 
     * @param request          ID Request.
     * @param responseObserver Observer.
     */
    @Override
    public void getResult(MessageIdRequest request, StreamObserver<MessageResultResponse> responseObserver) {
        responseObserver.onError(io.grpc.Status.UNIMPLEMENTED.asRuntimeException());
    }
}
