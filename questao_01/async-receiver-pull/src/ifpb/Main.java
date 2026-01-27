package ifpb;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Entry point for the Receiver application.
 * Starts the RMI Registry and binds the Receiver instance.
 */
public class Main {

	/**
	 * Main method to start the receiver.
	 * 
	 * @param args Command line arguments.
	 * @throws RemoteException       If RMI fails.
	 * @throws AlreadyBoundException If Receiver is already bound.
	 */
	public static void main(String[] args) throws RemoteException, AlreadyBoundException {
		System.out.println("Inicializando o receiver");

		ResponseMessageRepository repository = new ResponseMessageRepository();

		// Configure Port from Env or default 10991
		String portEnv = System.getenv("RECEIVER_PORT");
		int port = portEnv != null ? Integer.parseInt(portEnv) : 10991;

		Registry registry = LocateRegistry.createRegistry(port);
		registry.bind("Receiver", new Receiver(repository));
		System.out.println("Receiver bound at port " + port);
	}

}
