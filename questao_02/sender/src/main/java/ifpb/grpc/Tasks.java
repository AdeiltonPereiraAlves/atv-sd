package ifpb.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.util.TimerTask;

/**
 * Container for background tasks executed by the Sender.
 */
public class Tasks {

    /**
     * Task to forward pending messages to the Receiver.
     */
    public static class SendTask extends TimerTask {
        private final ReceiverServiceGrpc.ReceiverServiceBlockingStub receiverStub;

        /**
         * Constructor.
         * 
         * @param host Receiver host.
         * @param port Receiver port.
         */
        public SendTask(String host, int port) {
            ManagedChannel channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
            receiverStub = ReceiverServiceGrpc.newBlockingStub(channel);
        }

        @Override
        public void run() {
            for (MessageRequest msg : Repository.pendingMessages) {
                try {
                    System.out.println("Forwarding message to receiver: " + msg.getId());
                    receiverStub.delivery(msg);
                    Repository.pendingMessages.remove(msg);
                    Repository.sentMessages.add(msg);
                } catch (Exception e) {
                    System.err.println("Failed to send message: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Task to polling results from the Receiver.
     */
    public static class GetResultTask extends TimerTask {
        private final ReceiverServiceGrpc.ReceiverServiceBlockingStub receiverStub;

        /**
         * Constructor.
         * 
         * @param host Receiver host.
         * @param port Receiver port.
         */
        public GetResultTask(String host, int port) {
            ManagedChannel channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
            receiverStub = ReceiverServiceGrpc.newBlockingStub(channel);
        }

        @Override
        public void run() {
            for (MessageRequest msg : Repository.sentMessages) {
                try {
                    MessageIdRequest req = MessageIdRequest.newBuilder().setId(msg.getId()).build();
                    MessageResultResponse res = receiverStub.getResult(req);
                    if (res != null) {
                        System.out.println("Got result from receiver: " + res.getHash());
                        Repository.results.add(res);
                        Repository.sentMessages.remove(msg);
                    }
                } catch (Exception e) {
                    // Ignore NOT_FOUND or connection errors
                }
            }
        }
    }
}
