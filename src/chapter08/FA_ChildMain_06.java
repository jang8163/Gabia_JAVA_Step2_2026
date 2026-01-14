package chapter08;

public class FA_ChildMain_06 {

	public static void main(String[] args) {

		FB_Child child = new FB_Child();
		
		child.method1(); //부모꺼
		child.method2(); //내꺼 (자식꺼)
		child.method3(); //내꺼 (자식꺼)
		System.out.println();
		
		//Parent parent1 = new Child();
		FC_Parent parent1 = child;
		parent1.method1(); //부모꺼
		parent1.method2(); //내꺼 (자식꺼)
		
		//이건 그냥 Parent
		FC_Parent parent2 = new FC_Parent();
		parent2.method1(); //부모꺼
		parent2.method2(); //부모꺼
		

	}

}
