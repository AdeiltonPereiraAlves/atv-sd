package ifpb;

import java.io.Serializable;

/**
 * Represents the result of a processed message.
 * This DTO carries the processing outcome (hash) back to the requester.
 */
@SuppressWarnings("serial")
public class MessageResult implements Serializable {
    
    /**
     * The identifier of the original message.
     */
	private String id;
    
    /**
     * The computed hash of the message content.
     */
	private String hash;
	
    /**
     * Constructor to initialize the result.
     * 
     * @param id   The message identifier.
     * @param hash The computed hash.
     */
	public MessageResult(String id, String hash) {
		this.hash = hash;
		this.id = id;
	}
	
    /**
     * Default constructor.
     */
	public MessageResult() {}
	
    /**
     * Retrieves the message identifier.
     * 
     * @return The message ID.
     */
	public String getId() {
		return id;
	}
	
    /**
     * Retrieves the computed hash.
     * 
     * @return The hash string.
     */
	public String getHash() {
		return hash;
	}
}
