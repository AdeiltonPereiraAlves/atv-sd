package ifpb;

import java.rmi.AccessException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementation of the Receiver component.
 * Receives messages and forwards them to the Server for processing.
 * Also serves as a repository for results.
 */
@SuppressWarnings("serial")
public class Receiver extends UnicastRemoteObject implements IReceiver {
	private final ResponseMessageRepository repository;

	protected Receiver(ResponseMessageRepository repository) throws RemoteException {
		this.repository = repository;
	}

	@Override
	public void delivery(Message msg) throws RemoteException {
		System.out.println("Recebendo uma mensagem e tentando encaminhar para o server.");

		// Configure Server Host/Port from Env
		String serverHost = System.getenv("SERVER_HOST");
		if (serverHost == null)
			serverHost = "localhost";

		String serverPortEnv = System.getenv("SERVER_PORT");
		int serverPort = serverPortEnv != null ? Integer.parseInt(serverPortEnv) : 10992;

		Registry registry = LocateRegistry.getRegistry(serverHost, serverPort);
		try {
			IServerApp serverApp = (IServerApp) registry.lookup("ServerApp");
			MessageResult result = serverApp.print(msg);
			repository.add(result);
		} catch (NotBoundException | AccessException e) {
			throw new RuntimeException("Foi mal!!", e);
		}

	}

	@Override
	public MessageResult result(String id) throws RemoteException {
		return repository.get(id);
	}

}
