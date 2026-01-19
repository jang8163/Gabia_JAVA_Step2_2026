package chapter10.MultiInterface;

public interface CB_Inter_Menu1 {
	
	abstract String jajang();
	
	String jjambbong(); //그냥 생략한거지 암묵적으로 
	
	default void show() {
		System.out.println("맛집~~~~");
	}

}
