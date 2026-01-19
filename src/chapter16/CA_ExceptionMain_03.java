package chapter16;

public class CA_ExceptionMain_03 {

	public static void main(String[] args) {
		
		
		String[] sarr = { "soldesk", "developer", "course" };

		for (int i = 0; i < 5; i++) {
			try {
				System.out.println(sarr[i]); // 정상수행문

			} catch (Exception e) { // 혹시나 에러발생 시
				System.out.println("예외 발생");
				System.out.println(e); //코딩할때 좋음
				System.out.println(e.getMessage()); //백용
				
			} finally {
				//에러가 나든지 말든지
				//에러 상황과 상관없이 무조건 실행
				//데이터 베이스 연동 시 close를 해줘야 하거나, 연동은 해야 하거나 이럴때 사용..?
				System.out.println("무조건 실행");
			}

		}//for
		
		System.out.println("program end!!");

	}

}
