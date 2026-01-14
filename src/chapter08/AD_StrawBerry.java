package chapter08;
              //자식              부모
public class AD_StrawBerry extends AC_Berry {
	
	private String color; 
	private int price; 

	//set
	public void Set3(String a, int b) {
		color = a;
		price = b;
	}

	//get
	public void Disp3() {
		System.out.println("색깔: " + color);
		System.out.println("가격: " + price);
	}

}
