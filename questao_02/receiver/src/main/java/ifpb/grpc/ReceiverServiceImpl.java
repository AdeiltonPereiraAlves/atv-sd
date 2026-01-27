package ifpb.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service implementation for the gRPC Receiver.
 * Acts as an intermediary, forwarding messages to Server and storing results.
 */
public class ReceiverServiceImpl extends ReceiverServiceGrpc.ReceiverServiceImplBase {

    private final Map<String, MessageResultResponse> results = new ConcurrentHashMap<>();
    private final ServerServiceGrpc.ServerServiceBlockingStub serverStub;

    /**
     * Constructor initializing the connection to the Server.
     * 
     * @param serverHost The server hostname.
     * @param serverPort The server port.
     */
    public ReceiverServiceImpl(String serverHost, int serverPort) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(serverHost, serverPort)
                .usePlaintext()
                .build();
        serverStub = ServerServiceGrpc.newBlockingStub(channel);
    }

    /**
     * Receives a message, forwards to server, and stores the result.
     * 
     * @param request          The message request.
     * @param responseObserver Observer for empty response.
     */
    @Override
    public void delivery(MessageRequest request, StreamObserver<Empty> responseObserver) {
        System.out.println("Received delivery request: " + request.getId());

        try {
            MessageResultResponse result = serverStub.print(request);
            System.out.println("Got result from server: " + result.getHash());
            results.put(request.getId(), result);
        } catch (Exception e) {
            e.printStackTrace();
        }

        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    /**
     * Retrieves a stored result.
     * 
     * @param request          Request containing the message ID.
     * @param responseObserver Observer to return the result.
     */
    @Override
    public void getResult(MessageIdRequest request, StreamObserver<MessageResultResponse> responseObserver) {
        MessageResultResponse result = results.get(request.getId());
        if (result != null) {
            responseObserver.onNext(result);
            results.remove(request.getId());
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(io.grpc.Status.NOT_FOUND.withDescription("Result not found").asRuntimeException());
        }
    }
}
