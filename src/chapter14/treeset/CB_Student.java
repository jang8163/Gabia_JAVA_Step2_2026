package chapter14.treeset;

public class CB_Student implements Comparable<CB_Student>{
	//Comparable 은 자기 자신과 비교
	//멤버변수
	
	private String name;
	private int score;
	
	//오버로딩 생성자
	public CB_Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	
	


	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getCore() {
		return score;
	}
	public void setCore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "CB_Student [name=" + name + ", score=" + score + "]";
	}

	@Override
	public int compareTo(CB_Student other) {
		return Integer.compare(this.score, other.score); //오름차순
		//return Integer.compare(this.score, other.score)* -1; //내림차순
	}
	
	
}
