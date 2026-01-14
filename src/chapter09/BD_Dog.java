package chapter09;

public class BD_Dog extends BB_Animal{

	public BD_Dog() {
		this.kind = "포유류";
	}
	
	@Override
	public void sound() {
		System.out.println("멍멍~~~~~");
		
	}

	
}
