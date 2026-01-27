package ifpb;

import java.util.Timer;

import ifpb.repositories.MessageRepository;
import ifpb.repositories.MessageResultRepository;
import ifpb.repositories.SendedMessageRepository;

/**
 * Manager for background tasks in the Sender.
 * Schedules periodic tasks for sending messages and retrieving results.
 */
public class TaskManager {

	/**
	 * Starts the background tasks.
	 * 
	 * @param repository       Repository of messages to send.
	 * @param sendedRepository Repository of sent messages.
	 * @param resultRepository Repository of results.
	 */
	public static void runTask(MessageRepository repository, SendedMessageRepository sendedRepository,
			MessageResultRepository resultRepository) {
		Timer timer = new Timer();
		timer.schedule(new SendTask(repository, sendedRepository), 3000, 10000);
		timer.schedule(new GetResultTask(sendedRepository, resultRepository), 2000, 2000);
	}

}
