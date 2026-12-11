package ConcreteCommand;

import Interface_Command.Command;
import Receiver.GameCharacter;
import Snapshot.CharacterState;

public class UseSkillCommand implements Command {
	private final GameCharacter actor;
	private final GameCharacter target;
	private CharacterState beforeActor;
	private CharacterState beforeTarget;

	public UseSkillCommand(GameCharacter actor, GameCharacter target) {
		this.actor = actor;
		this.target = target;
	}

	@Override
	public void execute() {
		this.beforeActor = actor.snapshot();
		this.beforeTarget = target.snapshot();
		actor.useSkill(target);
	}

	@Override
	public void undo() {
		actor.restore(beforeActor);
		target.restore(beforeTarget);
		System.out.println("--> Hoan tac UseSkillCommand giua [" + actor.getId() + "] va [" + target.getId() + "].");
	}
}
