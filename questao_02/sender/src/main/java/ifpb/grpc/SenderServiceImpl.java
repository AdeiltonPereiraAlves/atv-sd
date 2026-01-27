package ifpb.grpc;

import io.grpc.stub.StreamObserver;

/**
 * Service implementation for the gRPC Sender.
 * Buffers received messages and serves results.
 */
public class SenderServiceImpl extends SenderServiceGrpc.SenderServiceImplBase {

    /**
     * Receives a message to be sent asynchronously.
     * Adds the message to a pending queue.
     * 
     * @param request          The message request.
     * @param responseObserver Observer to return empty response.
     */
    @Override
    public void sendMessage(MessageRequest request, StreamObserver<Empty> responseObserver) {
        System.out.println("Received message to send: " + request.getId());
        Repository.pendingMessages.add(request);
        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    /**
     * Retrieves a result if available in the repository.
     * 
     * @param request          Request containing the message ID.
     * @param responseObserver Observer to return the result.
     */
    @Override
    public void getMessage(MessageIdRequest request, StreamObserver<MessageResultResponse> responseObserver) {
        MessageResultResponse found = null;
        for (MessageResultResponse r : Repository.results) {
            if (r.getId().equals(request.getId())) {
                found = r;
                break;
            }
        }

        if (found != null) {
            responseObserver.onNext(found);
            Repository.results.remove(found);
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(io.grpc.Status.NOT_FOUND.withDescription("Result not found").asRuntimeException());
        }
    }
}
