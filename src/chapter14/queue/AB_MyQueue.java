package chapter14.queue;

import java.util.ArrayList;

public class AB_MyQueue {
	

	ArrayList<String> arrayQueue = new ArrayList<String>();
	
	
	public void enQueue(String data) {
		arrayQueue.add(data);
	}

	public String deQueue() {
		int len = arrayQueue.size();
		
		if(len==0) {
			System.out.println("큐이 비어 있습니다.");
			return null;

		}
		
		return (arrayQueue.remove(0));
		//스택은 len -1 제일 마지막거를 가지고 오기 위해 -> 선입후출
		//큐는 제일 첫번째 거 가지고 옴 -> 선입선출
	}

	@Override
	public String toString() {
		return arrayQueue.toString();
		//객체를 .toString() 하면 -> 안에 있는 내용을 보여줘
	}

}
