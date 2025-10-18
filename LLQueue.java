
public class LLQueue implements MyQueue {

	private ListNode front; 
	private ListNode last;

	public LLQueue() {
	    front = null;
	    last = null;
	}

	public LLQueue(ListNode front) {
		this.front = front;
		this.last = front;
	}

	public boolean empty() {
		return front == null;
	}

	public boolean offer(Object item) {
	    ListNode node = new ListNode((Comparable)item, null);
	    if (empty()) {
	        front = node;
	        last = node;
	    } else {
	        last.setNext(node);
	        last = node;
	    }
	    return true;
	}

	public Object poll() {
	    if (empty()) return null;
	    Object val = front.getData();
	    front = front.getNext();
	    if (front == null) last = null;
	    return val;
	}

	public Object peek() {
	    if (empty()) return null;
	    return front.getData();
	}

	public String toString() {
		if(empty()) {
			return "[]";
		}

		String out = "[";
		ListNode copy = front;

		while(copy.getNext() != null) {
			out += copy.getData() + ", ";
			copy = copy.getNext();
		}

		out += copy.getData() + "]";
		return out;
	}
}
