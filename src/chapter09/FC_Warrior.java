package chapter09;

public class FC_Warrior extends FB_GameCharacter {

	@Override
	protected void attack() {
		System.out.println("전사가 공격합니다.");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("베기");
		
	}

}
