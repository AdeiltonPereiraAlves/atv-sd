package ifpb.grpc;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * In-memory repository for the Sender service.
 * Stores pending messages, sent messages, and received results.
 */
public class Repository {
    /** List of messages waiting to be sent to Receiver. */
    public static final List<MessageRequest> pendingMessages = new CopyOnWriteArrayList<>();

    /** List of messages already sent to Receiver, waiting for results. */
    public static final List<MessageRequest> sentMessages = new CopyOnWriteArrayList<>();

    /** List of results received from Receiver, available for Client. */
    public static final List<MessageResultResponse> results = new CopyOnWriteArrayList<>();
}
