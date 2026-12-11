package ConcreteCommand;

import Interface_Command.Command;
import Receiver.GameCharacter;
import Snapshot.CharacterState;

public class AttackCommand implements Command {
	private final GameCharacter actor;
	private final GameCharacter target;
	private CharacterState beforeActor;
	private CharacterState beforeTarget;

	public AttackCommand(GameCharacter actor, GameCharacter target) {
		this.actor = actor;
		this.target = target;
	}

	@Override
	public void execute() {
		this.beforeActor = actor.snapshot();
		this.beforeTarget = target.snapshot();
		actor.attack(target);
	}

	@Override
	public void undo() {
		actor.restore(beforeActor);
		target.restore(beforeTarget);
		System.out.println("--> Hoan tac AttackCommand giua [" + actor.getId() + "] va [" + target.getId() + "].");
	}
}
