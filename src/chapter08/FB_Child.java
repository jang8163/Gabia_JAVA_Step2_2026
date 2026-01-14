package chapter08;

public class FB_Child extends FC_Parent{

	
	@Override //덮어씀
	public void method2() {
		System.out.println("Child-method2()");
	}
	
	//이건 오버라이딩 아님
	public void method3() {
		System.out.println("Child-method3()");
	}
	
	

}
