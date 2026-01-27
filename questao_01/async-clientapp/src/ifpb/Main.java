package ifpb;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Entry point for the Client application.
 * Sends asynchronous messages to the Sender and polls for results.
 */
public class Main {

	/**
	 * Sends a message and polls for the result.
	 * 
	 * @param id     The message ID.
	 * @param text   The message content.
	 * @param sender The Sender remote interface.
	 * @throws RemoteException      If communication fails.
	 * @throws InterruptedException If thread sleep is interrupted.
	 */
	private static void sendAndResultMessage(String id, String text, ISender sender)
			throws RemoteException, InterruptedException {
		//
		sender.sendMessage(new Message(id, text));
		// recuperar uma resposta
		while (true) {
			//
			Thread.sleep(2000);
			//
			System.out.println("Verificando se há resposta.");
			MessageResult result = sender.getMessage(id);
			if (result == null) {
				continue;
			} else {
				System.out.println("Recebido resultado para mensagem " + id + ": " + result.getHash());
				break;
			}
		}
	}

	/**
	 * Main method to start the client.
	 * 
	 * @param args Command line arguments.
	 * @throws RemoteException
	 * @throws NotBoundException
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws RemoteException, NotBoundException, InterruptedException {
		// log
		System.out.println("Acionado o clientapp");
		// recuperação do Sender

		String senderHost = System.getenv("SENDER_HOST");
		if (senderHost == null)
			senderHost = "localhost";

		String senderPortEnv = System.getenv("SENDER_PORT");
		int senderPort = senderPortEnv != null ? Integer.parseInt(senderPortEnv) : 10990;

		System.out.println("Connecting to Sender at " + senderHost + ":" + senderPort);
		Registry registry = LocateRegistry.getRegistry(senderHost, senderPort);
		ISender sender = (ISender) registry.lookup("Sender");
		//
		String id = "askjdlkasjd";
		String text = "Hello World!";
		//
		for (int i = 0; i < 100; i++) {
			//
			final String ix = id + "#" + i;
			final String mx = text + "#" + i;
			//
			Thread t = new Thread() {
				public void run() {
					try {
						sendAndResultMessage(ix, mx, sender);
					} catch (RemoteException | InterruptedException e) {
						e.printStackTrace();
					}
				};
			};
			t.start();
		}

	}

}
