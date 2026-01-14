package chapter09;

public class DC_SmartPhone extends DB_Phone{

	//Phone을 가지고 올때 디폴트 생성자를 꺼내놔야 하는데 오버로딩 생성자만 있음. 
	//그래서 만들어줌, super = phone 과 같은 의미
	public DC_SmartPhone(String owner) {
		super(owner);
	}
	//이렇게 안할거면 Phone에다가 기본 생성자를 만들면 됨
	
	public void interseatch() {
		System.out.println("인터넷 검색을 합니다.");
	}

	
}
