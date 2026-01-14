package chapter09;

public class AA_ComputerMain_01 {
	
	public static void main(String[] args) {
		
		//추상클래스는 상속도 받지 못하고, 객체도 만들 수 없다.
		//Computer c1 = new Computer();
		//Computer c2 = new Computer();

		AD_Computer c3 = new AB_DeskTop();
		AD_Computer c4 = new AE_MyNoteBook();
		
		c3.typing();  //Desktop
		c3.display(); //Desktop
		c4.display(); //NoteBook -> mynotebook에서 display가(notebook에 있음) 정의되어 있지 않음.
		c4.typing(); //MyNoteBook
		
	
	}

}
