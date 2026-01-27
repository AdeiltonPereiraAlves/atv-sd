package ifpb.grpc;

import io.grpc.stub.StreamObserver;

/**
 * Service implementation for the gRPC Sender in Q3.
 * Supports persistence and receiving pushed results.
 */
public class SenderServiceImpl extends SenderServiceGrpc.SenderServiceImplBase {

    /**
     * Queues a message to be sent and persists the state.
     * 
     * @param request          Message Request.
     * @param responseObserver Observer.
     */
    @Override
    public void sendMessage(MessageRequest request, StreamObserver<Empty> responseObserver) {
        System.out.println("Received message to send: " + request.getId());
        Repository.pendingMessages.add(request);
        Repository.save();
        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    /**
     * Retrieves a result from the repository.
     * 
     * @param request          ID Request.
     * @param responseObserver Observer with result.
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
            Repository.save();
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(io.grpc.Status.NOT_FOUND.withDescription("Result not found").asRuntimeException());
        }
    }

    /**
     * Receives a pushed result from the Receiver.
     * Stores it and updates persistence.
     * 
     * @param request          The result object.
     * @param responseObserver Observer.
     */
    @Override
    public void deliverResult(MessageResultResponse request, StreamObserver<Empty> responseObserver) {
        System.out.println("Received PUSH result: " + request.getHash());
        Repository.results.add(request);

        Repository.sentMessages.removeIf(m -> m.getId().equals(request.getId()));
        Repository.save();

        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }
}
