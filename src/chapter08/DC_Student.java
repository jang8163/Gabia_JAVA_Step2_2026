package chapter08;

public class DC_Student extends DB_People{

	public int stuentNo;
	
	//People에 디폴트 생성자가 없으면 에러뜸 -> 근데 안꺼내놓고 싶으면?
	public DC_Student(String name, String phone, int studentNo) {
		super(name, phone); // People에 오버로딩 생성자를 읽음
		this.stuentNo =studentNo;
		
		
	}
	
}
