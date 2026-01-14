package chapter14.queue;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

public class BA_MessageMain_02 {

	public static void main(String[] args) {

		// Que는 linkedList랑 주로 쓰임 -> 비번하게 삭제가 많이 일어날때
		Queue<BB_Message> messageQueue = new LinkedList<BB_Message>();

		BB_Message lee = new BB_Message("sendMail", "이호준");
		messageQueue.offer(lee); // -> 큐에서의 add
		messageQueue.offer(new BB_Message("sendSNS", "김지영"));
		messageQueue.offer(new BB_Message("sendKaKaotalk", "김민주"));

		while (!messageQueue.isEmpty()) {
			BB_Message message = messageQueue.poll(); // Queue 출력 -> 선입선출

			switch (message.command) {
			case "sendMail": {
				System.out.println(message.to + "님에게 메일을 보냈습니다.");
				break;

			}
			case "sendSNS": {
				System.out.println(message.to + "님에게 SNS을 보냈습니다.");
				break;
			}
			case "sendKaKaotalk" : {
				System.out.println(message.to + "님에게 카카오톡을 보냈습니다.");
				break;
			}

			}//switch

		}//while

	}//main

}
