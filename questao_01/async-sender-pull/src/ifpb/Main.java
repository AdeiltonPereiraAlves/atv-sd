package ifpb;

import java.rmi.AccessException;
import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import ifpb.repositories.MessageRepository;
import ifpb.repositories.MessageResultRepository;
import ifpb.repositories.SendedMessageRepository;

/**
 * Entry point for the Sender application.
 * Initializes repositories, background tasks, and the RMI registry.
 */
public class Main {

	/**
	 * Main method.
	 * 
	 * @param args Command line arguments.
	 * @throws AccessException
	 * @throws RemoteException
	 * @throws AlreadyBoundException
	 */
	public static void main(String[] args) throws AccessException, RemoteException, AlreadyBoundException {
		System.out.println("Inicializado o serviço de Sender");
		// inicializar o repositorio
		MessageRepository repository = new MessageRepository();
		SendedMessageRepository sendedMessageRepository = new SendedMessageRepository();
		MessageResultRepository resultRepository = new MessageResultRepository();
		// inicializar o gerenciador de tarefas
		TaskManager.runTask(repository, sendedMessageRepository, resultRepository);

		// Configure Port
		String portEnv = System.getenv("SENDER_PORT");
		int port = portEnv != null ? Integer.parseInt(portEnv) : 10990;

		// inicializar o serviço para client app
		Registry registry = LocateRegistry.createRegistry(port);
		registry.bind("Sender", new SenderImpl(repository, resultRepository));
		System.out.println("Sender bound at port " + port);
	}
}
