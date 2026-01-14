package chapter14.stack;

import java.util.ArrayList;

class MyStack {
	
	//stack을 메서드로 만든다?
	
	
	//멤버변수
	private ArrayList<String> arrayStack = new ArrayList<String>();
	
	//메서드
	public void push(String data) {
		arrayStack.add(data);
		
	}//push
	
	
	public String pop() {
		int len = arrayStack.size();
		
		if(len==0) {
			System.out.println("스택이 비어 있습니다.");
			return null;

		}
		
		return (arrayStack.remove(len-1));
	}//pop


	
	
	
	

}


public class StackTest_02 {
	
	public static void main(String[] args) {
		
		//ArrayList를 stack으로 표현한거
		MyStack stack = new MyStack();
		stack.push("A");
		stack.push("B");
		stack.push("C");
		
		//ArrayList
		System.out.println(stack);
		                                              
		//정보처리기사 A B C 순서대로 넣어야 됨      a넣고 b넣고 b빼고 c넣고 c빼고 a빼면 
 		//C B A / A B C / A C B / B A C    <- > B D A C  (안됨)
		                          
		//pop()
		System.out.println(stack.pop());
		System.out.println(stack.toString());
		System.out.println(stack.pop());
		System.out.println(stack.pop());

		//출력 데이터 모두 삭제되어 자료 없음
		System.out.println(stack.toString());
	}

}
