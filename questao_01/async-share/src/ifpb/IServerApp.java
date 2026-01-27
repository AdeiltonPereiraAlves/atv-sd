package ifpb;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface defining the contract for the Server Application.
 * Extending {@link java.rmi.Remote}, it exposes methods available for remote invocation.
 */
public interface IServerApp extends Remote {
    
    /**
     * Processes a message and returns the result.
     * 
     * @param msg The message to be processed.
     * @return The result containing the hash of the message text.
     * @throws RemoteException If a RMI communication error occurs.
     */
	MessageResult print(Message msg) throws RemoteException;
}
