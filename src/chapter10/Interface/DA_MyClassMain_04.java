package chapter10.Interface;

public class DA_MyClassMain_04 {

	public static void main(String[] args) {

		DB_MyClass mClass = new DB_MyClass();
		
		//x 클래스 타입
		DD_X a = mClass;
		a.x();
		//y 클래스 타입
		DE_Y b = mClass;
		b.y();
		
		//MyInterface클래스 타입
		DC_MyInterface c = mClass;
		c.myMethod();
		c.x();
		c.y();

	}

}
