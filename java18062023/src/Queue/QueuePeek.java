package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePeek {

	public static void main(String[] args) {
		Queue<Integer> l1 = new LinkedList<>();
		l1.add(10);
		l1.remove(0);
		l1.add(20);

		System.out.println(l1.peek());
	}

}
