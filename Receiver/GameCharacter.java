package Receiver;

import Snapshot.CharacterState;

public class GameCharacter {
	private static final int ATTACK_DAMAGE = 20;
	private static final int SKILL_DAMAGE = 40;
	private static final int SKILL_MP_COST = 25;

	private final String id;
	private int x;
	private int y;
	private int hp;
	private int mp;

	public GameCharacter(String id, int x, int y, int hp, int mp) {
		this.id = id;
		this.x = x;
		this.y = y;
		this.hp = hp;
		this.mp = mp;
	}

	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;
		System.out.println("[" + id + "] Di chuyen toi vi tri (" + x + ", " + y + ").");
	}

	public void attack(GameCharacter target) {
		int newHp = Math.max(0, target.hp - ATTACK_DAMAGE);
		int actualDamage = target.hp - newHp;
		target.hp = newHp;
		System.out.println("[" + id + "] Tan cong [" + target.id + "] gay " + actualDamage + " sat thuong.");
	}

	public void useSkill(GameCharacter target) {
		if (this.mp < SKILL_MP_COST) {
			System.out.println(
					"[" + id + "] Khong du MP de dung ky nang (can " + SKILL_MP_COST + ", hien co " + this.mp + ").");
			return;
		}
		this.mp -= SKILL_MP_COST;
		int newHp = Math.max(0, target.hp - SKILL_DAMAGE);
		int actualDamage = target.hp - newHp;
		target.hp = newHp;
		System.out.println("[" + id + "] Dung ky nang len [" + target.id + "] ton " + SKILL_MP_COST + " MP, gay "
				+ actualDamage + " sat thuong.");
	}

	public CharacterState snapshot() {
		return new CharacterState(x, y, hp, mp);
	}

	public void restore(CharacterState state) {
		if (state == null) {
			return;
		}
		this.x = state.x;
		this.y = state.y;
		this.hp = state.hp;
		this.mp = state.mp;
	}

	public String getId() {
		return id;
	}

	@Override
	public String toString() {
		return id + " {pos=(" + x + "," + y + "), HP=" + hp + ", MP=" + mp + "}";
	}
}
