package chapter09;

public class FA_GameMain_06 {

	public static void main(String[] args) {
		
		System.out.println("====전사 전투====");
		FB_GameCharacter warrir = new FC_Warrior();
		warrir.fight();
		System.out.println("\n====마법사 전투====");
		FB_GameCharacter wizard = new FD_Wizard();
		wizard.fight();
	}
	


}
