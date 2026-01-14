package chapter08;

import java.util.Scanner;

public class LA_Example_02 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.print("기본 공격력을 입력하세요: ");
		int power = Integer.parseInt(s.next());
		
		Character[] role = {new LD_Warrior(), new LC_Mage()};
		
		for(Character r : role) {
			System.out.println(r.getClass().getSimpleName() + " : " + r.attack(power));
		}
		
		//방법 2
		System.out.println("Warrior : " + role1(new LD_Warrior(),power));
		System.out.println("Mage : " + role1(new LC_Mage(),power));
		
		
	}
	//방법 2
    public static int role1(Character c1, int power) {
		
    return c1.attack(power);
    }
	
}
