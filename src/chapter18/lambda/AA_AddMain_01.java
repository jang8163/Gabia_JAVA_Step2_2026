package chapter18.lambda;

public class AA_AddMain_01 {

	public static void main(String[] args) {
		
		// Lambda : 메서드 이름이 없음 -> 매개변수를 활용한 수행문만 존재
		AB_Add addf = (x, y) -> x+y;

		//이것도 생략
		//AB_Add addf = new AB_Add();
		System.out.println(addf.add(3, 5));
		//원래는 이렇게
//		public int addf(int x, int y) {
//			return x+y;
//		}
		
	}

}
