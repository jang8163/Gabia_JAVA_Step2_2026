package chapter08;

public class CC_C extends CA_A_03{

	
		
		public CC_C() {
			super(); //A클래스의 생성자
			this.field ="value";
			this.method();
		}
	
		public static void main(String[] args){
		
		CC_C c = new CC_C(); //자식 
		c.method();   //부모 클래스
		
		
	}
}
