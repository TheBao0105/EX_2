package Invoker;

import java.util.ArrayDeque;
import java.util.Deque;

import Interface_Command.Command;

public class Controller {
	private final Deque<Command> history = new ArrayDeque<>();

	public void executeCommand(Command command) {
		if (command == null) {
			return;
		}
		command.execute();
		history.push(command);
	}

	public void undoLast() {
		if (history.isEmpty()) {
			System.out.println("--> Lich su rong, khong co lenh de hoan tac.");
			return;
		}
		Command lastCommand = history.pop();
		lastCommand.undo();
	}

	public int getHistorySize() {
		return history.size();
	}
}
