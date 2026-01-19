package chapter16;

public class AA_ExceptionMain_01 {

	public static void main(String[] args) {

		String[] sarr = {"soldesk", "developer", "course"};
		
		for(int i=0; i<sarr.length; i++) {
			try {
				System.out.println(sarr[i]); //정상수행문
				
 			} catch (Exception e) { //혹시나 에러발생 시
				System.out.println("예외 발생");
				System.out.println(e.getMessage());
			}//try
			
		}

	}

}
