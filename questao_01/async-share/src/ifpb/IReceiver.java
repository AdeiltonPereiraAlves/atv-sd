package ifpb;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface for the Receiver component.
 * The Receiver acts as an intermediary or endpoint for getting message results.
 */
public interface IReceiver extends Remote {
    
    /**
     * Delivers a message to the receiver.
     * 
     * @param msg The message to delivery.
     * @throws RemoteException If a communication error occurs.
     */
	void delivery(Message msg) throws RemoteException;
	
    /**
     * Retrieves the result for a specific message ID.
     * 
     * @param id The unique identifier of the message.
     * @return The MessageResult if available.
     * @throws RemoteException If a communication error occurs.
     */
	MessageResult result(String id) throws RemoteException;
}
