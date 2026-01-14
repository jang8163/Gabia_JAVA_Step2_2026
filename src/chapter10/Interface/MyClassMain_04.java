package chapter10.Interface;

public class MyClassMain_04 {

	public static void main(String[] args) {

		MyClass mClass = new MyClass();
		
		//x 클래스 타입
		X a = mClass;
		a.x();
		//y 클래스 타입
		Y b = mClass;
		b.y();
		
		//MyInterface클래스 타입
		MyInterface c = mClass;
		c.myMethod();
		c.x();
		c.y();

	}

}
