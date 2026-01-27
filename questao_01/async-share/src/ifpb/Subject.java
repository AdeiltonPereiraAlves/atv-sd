package ifpb;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Subject interface for the Observer Pattern.
 * Allows observers to register themselves to receive notifications.
 */
public interface Subject extends Remote {

	/**
	 * Registers an observer to receive notifications.
	 * 
	 * @param obj The observer to register.
	 * @throws RemoteException If a communication error occurs.
	 */
	void registry(Observer obj) throws RemoteException;
}
