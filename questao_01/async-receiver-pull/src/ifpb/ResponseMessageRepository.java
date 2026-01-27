package ifpb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Repository for storing message results in the Receiver.
 */
public class ResponseMessageRepository {
	private volatile List<MessageResult> list = new ArrayList<>();

	/**
	 * Adds a result to the repository.
	 * 
	 * @param msg The result to add.
	 */
	public void add(MessageResult msg) {
		System.out.println("Adicionando uma mensagem de resposta: " + msg.getId());
		list.add(msg);
	}

	/**
	 * Removes a result from the repository.
	 * 
	 * @param msg The result to remove.
	 */
	public void remove(MessageResult msg) {
		System.out.println("Removendo uma mensagem de resposta: " + msg.getId());
		for (int i = 0; i < list.size(); i++) {
			MessageResult message = list.get(i);
			if (msg.getId().equals(message.getId())) {
				list.remove(i);
				break;
			}
		}
	}

	/**
	 * Lists all stored results.
	 * 
	 * @return Unmodifiable list of results.
	 */
	public List<MessageResult> list() {
		return Collections.unmodifiableList(list);
	}

	/**
	 * Retrieves a result by ID.
	 * 
	 * @param id The message ID.
	 * @return The result or null if not found.
	 */
	public MessageResult get(String id) {
		for (MessageResult messageResult : list) {
			if (messageResult.getId().equals(id)) {
				return messageResult;
			}
		}
		return null;
	}
}
