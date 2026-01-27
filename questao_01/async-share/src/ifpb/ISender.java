package ifpb;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface defining the operations for the Sender component.
 * The Sender is responsible for dispatching messages to the server.
 */
public interface ISender extends Remote {
    
    /**
     * Sends a message to the server for processing.
     * 
     * @param dto The message DTO to send.
     * @throws RemoteException If a communication error occurs.
     */
	void sendMessage(Message dto) throws RemoteException;
	
    /**
     * Retrieves the result of a previously sent message by its ID.
     * 
     * @param id The identifier of the message.
     * @return The processing result, or null if not yet available.
     * @throws RemoteException If a communication error occurs.
     */
	MessageResult getMessage(String id) throws RemoteException;
}
