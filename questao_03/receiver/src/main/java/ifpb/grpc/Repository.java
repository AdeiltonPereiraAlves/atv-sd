package ifpb.grpc;

import java.io.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Repository for Receiver (Q3) with file-based persistence.
 */
public class Repository {
    
    /** List of stored results. */
    public static final List<MessageResultResponse> results = new CopyOnWriteArrayList<>();
    private static final String RESULTS_FILE = "receiver_results.dat";

    /**
     * Loads state from disk.
     */
    public static void load() {
        try {
            if (Files.exists(Paths.get(RESULTS_FILE))) {
                try (InputStream in = new FileInputStream(RESULTS_FILE)) {
                    while (in.available() > 0) {
                        results.add(MessageResultResponse.parseDelimitedFrom(in));
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves state to disk.
     */
    public static synchronized void save() {
        try {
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
