package chapter14.queue;

public class AA_QueueMain_01 {

	public static void main(String[] args) {
		AB_MyQueue queue = new AB_MyQueue();

		queue.enQueue("A");
		queue.enQueue("B");
		queue.enQueue("C");

		System.out.println(queue);

		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());

		System.out.println(queue);
	}

}
