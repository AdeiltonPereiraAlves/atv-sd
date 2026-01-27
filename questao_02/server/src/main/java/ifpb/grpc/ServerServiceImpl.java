package ifpb.grpc;

import io.grpc.stub.StreamObserver;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.math.BigInteger;

/**
 * Service implementation for the gRPC Server.
 * Processes messages by calculating MD5 hash.
 */
public class ServerServiceImpl extends ServerServiceGrpc.ServerServiceImplBase {

    /**
     * Receives a message request, computes hash, and returns the result.
     * 
     * @param request          The message request containing text.
     * @param responseObserver The observer to send response back to client.
     */
    @Override
    public void print(MessageRequest request, StreamObserver<MessageResultResponse> responseObserver) {
        try {
            MessageDigest msd = MessageDigest.getInstance("MD5");
            byte[] bhash = msd.digest(request.getText().getBytes());
            BigInteger bi = new BigInteger(bhash);
            String hash = bi.toString(16);

            System.out.println("Processed: " + request.getText() + " -> " + hash);

            MessageResultResponse response = MessageResultResponse.newBuilder()
                    .setId(request.getId())
                    .setHash(hash)
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (NoSuchAlgorithmException e) {
            responseObserver.onError(e);
        }
    }
}
