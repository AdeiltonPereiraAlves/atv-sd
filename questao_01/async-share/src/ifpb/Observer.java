package ifpb;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Observer interface for the Observer Pattern.
 * Used for receiving asynchronous notifications about message processing
 * results.
 */
public interface Observer extends Remote {

	/**
	 * Notifies the observer with the result of a processed message.
	 * 
	 * @param result The result of the processing.
	 * @throws RemoteException If a communication error occurs.
	 */
	void notify(MessageResult result) throws RemoteException;
}
