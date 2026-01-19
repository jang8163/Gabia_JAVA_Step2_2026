package chapter18.lambda;


interface MyFunctionIterface{
	void showMsg(String message);
}


public class CA_LambdaMain_03 {

	public static void main(String[] args) {
	

//		//일반적
//		MyFunctionIterface a =new MyFunctionIterface() {
//			
//			@Override
//			public void showMsg(String message) {
//				// TODO Auto-generated method stub
//				
//			}
//		};
		
		
		MyFunctionIterface f = s -> System.out.println(s);
		//#1
		f.showMsg("람다식 생성");
		
		//#2
		showMyMsg(f);
	}//main
	
	public static void showMyMsg(MyFunctionIterface f) {
		f.showMsg("매개변수로 사용되는 람다식");
	}

}
