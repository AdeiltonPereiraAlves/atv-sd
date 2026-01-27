package ifpb;

import java.io.Serializable;

/**
 * Represents a message entity in the system.
 * This class acts as a Data Transfer Object (DTO) helping in exchanging data 
 * between the client, sender, server, and receiver components.
 */
public class Message implements Serializable {
    
    /**
     * Unique identifier for the message.
     */
	private String id;
    
    /**
     * Examples of content payload of the message.
     */
	private String text;
	
    /**
     * Default constructor.
     */
	public Message() {}
	
    /**
     * Parameterized constructor to initialize a message.
     * 
     * @param id   The unique identifier of the message.
     * @param text The content text of the message.
     */
	public Message(String id, String text){
		this.id = id;
		this.text = text;
	}
	
    /**
     * Retrieves the message identifier.
     * 
     * @return The message ID.
     */
	public String getId() {
		return id;
	}
	
    /**
     * Retrieves the message content.
     * 
     * @return The message text.
     */
	public String getText() {
		return text;
	}
	
	private static final long serialVersionUID = 2749862336593551561L;
	
}
