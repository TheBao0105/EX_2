package Client;

import java.util.ArrayList;
import java.util.List;

import ConcreteCommand.AttackCommand;
import ConcreteCommand.MoveCommand;
import ConcreteCommand.UseSkillCommand;
import Interface_Command.ComboCommand;
import Interface_Command.Command;
import Invoker.Controller;
import Receiver.GameCharacter;

public class GameClient {
	private final GameCharacter hero;
	private final GameCharacter goblin;
	private final List<Command> commands = new ArrayList<>();

	public GameClient() {
		this.hero = new GameCharacter("Hero", 0, 0, 100, 50);
		this.goblin = new GameCharacter("Goblin", 5, 3, 100, 30);
	}

	public void createCommands() {
		commands.clear();
		commands.add(new MoveCommand(hero, 4, 3));
		commands.add(new AttackCommand(hero, goblin));
		commands.add(new UseSkillCommand(hero, goblin));
	}

	private void printStatus(String label, Controller controller) {
		System.out.println("  " + label + " | " + hero + " | " + goblin + " | History=" + controller.getHistorySize());
	}

	public static void main(String[] args) {
		GameClient client = new GameClient();
		Controller controller = new Controller();

		System.out.println("=== TRANG THAI BAN DAU ===");
		client.printStatus("Init", controller);

		client.createCommands();

		System.out.println("\n=== THUC THI 3 LENH LIEN TIEP ===");
		int step = 1;
		for (Command cmd : client.commands) {
			controller.executeCommand(cmd);
			client.printStatus("Sau lenh " + step++, controller);
		}

		System.out.println("\n=== KIEM THU HOAN TAC (UNDO) ===");
		for (int i = 1; i <= 4; i++) {
			controller.undoLast();
			client.printStatus("Sau undo " + i, controller);
		}

		System.out.println("\n=== KIEM THU COMBO COMMAND ===");
		Command combo = new ComboCommand("Tan cong lien hoan", List.of(new MoveCommand(client.hero, 4, 3),
				new AttackCommand(client.hero, client.goblin), new UseSkillCommand(client.hero, client.goblin)));

		controller.executeCommand(combo); // Chay tron bo 3 thao tac
		client.printStatus("Sau combo", controller);

		controller.undoLast(); // Hoan tac toan bo 3 thao tac theo thu tu nguoc
		client.printStatus("Sau undo combo", controller);
	}
}