package ifpb;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Entry point for the Server application.
 * Starts the RMI Registry and binds the ServerApp instance.
 */
public class Main {

	/**
	 * Main method to start the server.
	 * 
	 * @param args Command line arguments.
	 * @throws RemoteException       If RMI fails.
	 * @throws AlreadyBoundException If "ServerApp" is already bound.
	 */
	public static void main(String[] args) throws RemoteException, AlreadyBoundException {
		System.out.println("Servidor inicializado");

		// Use port from Environment or default to 10992
		String portEnv = System.getenv("SERVER_PORT");
		int port = portEnv != null ? Integer.parseInt(portEnv) : 10992;

		Registry registry = LocateRegistry.createRegistry(port);
		registry.bind("ServerApp", new ServerApp());
		System.out.println("ServerApp bound at port " + port);
	}

}
