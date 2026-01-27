package ifpb.repositories;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ifpb.MessageResult;

/**
 * Repository for storing results received back from the Receiver.
 */
public class MessageResultRepository {
	private List<MessageResult> list = new ArrayList<>();

	public void add(MessageResult msg) {
		System.out.println("Adicionando uma mensagem de resultado: " + msg.getHash());
		list.add(msg);
	}

	public void remove(MessageResult msg) {
		System.out.println("Removendo uma mensagem de resultado: " + msg.getHash());
		for (int i = 0; i < list.size(); i++) {
			MessageResult message = list.get(i);
			if (msg.getHash().equals(message.getHash())) {
				list.remove(i);
				break;
			}
		}
	}

	public List<MessageResult> list() {
		return Collections.unmodifiableList(list);
	}

	public MessageResult get(String id) {
		for (int i = 0; i < list().size(); i++) {
			MessageResult message = list.get(i);
			if (id.equals(message.getId())) {
				return message;
			}
		}
		return null;
	}
}
