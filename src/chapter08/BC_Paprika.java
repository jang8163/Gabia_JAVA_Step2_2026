package chapter08;

public class BC_Paprika extends BB_Vegetable{

	private String color;
	private int price;
	private String name;
	
	//생성자
	
	//set2
	public void set2(String a, int b, String c) {
		color =a;
		price = b;
		name = c;
		
	}	
	//최상위 클래스는 lang
	public void Disp1() {
		System.out.println("----Paprika-------");
		System.out.println("분류 : " + sort);
		System.out.println("계절 : " + season);
		//super.name  부모 클래스의 기본 생성자를 이용하여 선언
		System.out.println("이름 : " + super.name); //부모에 있는 name
		
		System.out.println();
	}
	
	public void Disp2() {
		System.out.println("----Paprika-------");
		System.out.println("색깔 : " + color);
		System.out.println("가격 : " + price);
		System.out.println("이름 : " + name); 
		
		System.out.println();
	}
	
}
