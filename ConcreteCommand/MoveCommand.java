package ConcreteCommand;

import Interface_Command.Command;
import Receiver.GameCharacter;
import Snapshot.CharacterState;

public class MoveCommand implements Command {
	private final GameCharacter actor;
	private final int toX;
	private final int toY;
	private CharacterState beforeActor;

	public MoveCommand(GameCharacter actor, int toX, int toY) {
		this.actor = actor;
		this.toX = toX;
		this.toY = toY;
	}

	@Override
	public void execute() {
		this.beforeActor = actor.snapshot();
		actor.moveTo(toX, toY);
	}

	@Override
	public void undo() {
		actor.restore(beforeActor);
		System.out.println("--> Hoan tac MoveCommand cho [" + actor.getId() + "].");
	}
}
