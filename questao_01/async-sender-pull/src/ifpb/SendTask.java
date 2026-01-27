package ifpb;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.TimerTask;

import ifpb.repositories.MessageRepository;
import ifpb.repositories.SendedMessageRepository;

/**
 * Task responsible for sending messages to the Receiver.
 */
public class SendTask extends TimerTask {
	private final MessageRepository repository;
	private final SendedMessageRepository sendedRepository;

	public SendTask(MessageRepository repository, SendedMessageRepository sendedRepository) {
		this.repository = repository;
		this.sendedRepository = sendedRepository;
	}

	@Override
	public void run() {
		//
		try {
			// localizar as mensagens para serem enviadas
			List<Message> list = repository.list();
			// checar se existe mensagem
			if (list.size() > 0) {
				// Configure Receiver Host/Port
				String receiverHost = System.getenv("RECEIVER_HOST");
				if (receiverHost == null)
					receiverHost = "localhost";

				String receiverPortEnv = System.getenv("RECEIVER_PORT");
				int receiverPort = receiverPortEnv != null ? Integer.parseInt(receiverPortEnv) : 10991;

				Registry registry = LocateRegistry.getRegistry(receiverHost, receiverPort);
				// fazer o lookup
				IReceiver receiver = (IReceiver) registry.lookup("Receiver");
				//
				for (int i = 0; i < list.size(); i++) {
					//
					Message m = list.get(i);
					//
					try {
						receiver.delivery(m);
						repository.remove(m);
						sendedRepository.add(m);
						break;
					} catch (RemoteException e) {
						e.printStackTrace();
					}
				}
			}
		} catch (RemoteException | NotBoundException e) {
			e.printStackTrace();
		}

	}

}
