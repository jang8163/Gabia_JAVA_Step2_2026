package chapter08;

public class CB_B {

	public void method() {
		CA_A_03 a = new CA_A_03();
		a.field ="value";
		a.method();
	}
	
	public static void main(String[] args){
	
	CB_B b = new CB_B(); 
	b.method();  
	
	}
		
	
}
