package chapter08;

import java.util.Scanner;

public class LB_Example_03 {

public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.print("기본 공격력을 입력하세요: ");
		int power = Integer.parseInt(s.next());
		
		//방법 2
		System.out.println("Warrior : " + useSkill(new LD_Warrior(),power));
		System.out.println("Mage : " + useSkill(new LC_Mage(),power));
		
		
	}
	//방법 2 메서드(다형성 핵심)
    public static int useSkill(Character c1, int power) {
		
    return c1.attack(power);
    }
	
}
