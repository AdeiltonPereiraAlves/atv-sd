package ifpb.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.util.TimerTask;

/**
 * Background tasks for Sender (Q3).
 */
public class Tasks {

    /**
     * Task to forward pending messages to Receiver.
     */
    public static class SendTask extends TimerTask {
        private final ReceiverServiceGrpc.ReceiverServiceBlockingStub receiverStub;

        /**
         * Constructor.
         * 
         * @param host Receiver Host.
         * @param port Receiver Port.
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
                    Repository.save();
                } catch (Exception e) {
                    System.err.println("Failed to send message: " + e.getMessage());
                }
            }
        }
    }
}
