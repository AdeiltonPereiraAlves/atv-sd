package ifpb.grpc;

import java.io.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Repository for Sender (Q3) with file-based persistence.
 */
public class Repository {
    /** Pending messages to be sent. */
    public static final List<MessageRequest> pendingMessages = new CopyOnWriteArrayList<>();
    /** Messages sent to Receiver. */
    public static final List<MessageRequest> sentMessages = new CopyOnWriteArrayList<>();
    /** Results ready for client. */
    public static final List<MessageResultResponse> results = new CopyOnWriteArrayList<>();

    private static final String PENDING_FILE = "pending.dat";
    private static final String RESULTS_FILE = "results.dat";

    /**
     * Loads state from disk.
     */
    public static void load() {
        try {
            if (Files.exists(Paths.get(PENDING_FILE))) {
                try (InputStream in = new FileInputStream(PENDING_FILE)) {
                    while (in.available() > 0) {
                        pendingMessages.add(MessageRequest.parseDelimitedFrom(in));
                    }
                }
            }
            if (Files.exists(Paths.get(RESULTS_FILE))) {
                try (InputStream in = new FileInputStream(RESULTS_FILE)) {
                    while (in.available() > 0) {
                        results.add(MessageResultResponse.parseDelimitedFrom(in));
                    }
                }
            }
            System.out.println(
                    "Loaded " + pendingMessages.size() + " pending and " + results.size() + " results from disk.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves state to disk.
     */
    public static synchronized void save() {
        try {
            try (OutputStream out = new FileOutputStream(PENDING_FILE)) {
                for (MessageRequest msg : pendingMessages) {
                    msg.writeDelimitedTo(out);
                }
            }
            try (OutputStream out = new FileOutputStream(RESULTS_FILE)) {
                for (MessageResultResponse res : results) {
                    res.writeDelimitedTo(out);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
