package Interface_Command;

import java.util.ArrayList;
import java.util.List;

public class ComboCommand implements Command {
	private final String name;
	private final List<Command> commands;
	private final List<Command> executedCommands = new ArrayList<>();

	public ComboCommand(String name, List<Command> commands) {
		this.name = name;
		this.commands = new ArrayList<>(commands);
	}

	@Override
	public void execute() {
		executedCommands.clear();
		System.out.println("  >>> [COMBO] Bat dau: " + name);
		for (Command cmd : commands) {
			cmd.execute();
			executedCommands.add(cmd);
		}
		System.out.println("  <<< [COMBO] Hoan tat: " + name);
	}

	@Override
	public void undo() {
		System.out.println("  >>> [UNDO COMBO] Hoan tac nguoc: " + name);
		for (int i = executedCommands.size() - 1; i >= 0; i--) {
			executedCommands.get(i).undo();
		}
		executedCommands.clear();
		System.out.println("  <<< [UNDO COMBO] Hoan tat undo: " + name);
	}
}