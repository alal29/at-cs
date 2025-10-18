
public class ArrayQueue {

	private int read;
	private int write;
	private int[] arr;
	private int N;
	
	public ArrayQueue() {
		N = 16;
		arr = new int[N];
	}
	
	public ArrayQueue(int N) {
		arr = new int[N];
		this.N = N;
	}
	
	public void offer(int x) {
		arr[write] = x;
		write = (write + 1) % N;
		
		if (write == read) {
			resize();
		}
	}
	
	public int poll() {
		int val = arr[read];
		read = (read + 1) % N;
		
		return val;
	}

	public void resize() {
		int[] newArr = new int[2 * N];
		int curr = 0;
		do {
			newArr[curr] = poll();
			curr++;
		} while (curr < N);
		
		arr = newArr;
		write = N;
		N *= 2;
		read = 0;
	}
	@Override
	public String toString() {
		String s = "[";
		int ptr = read;
		while (ptr < write) {
			s += arr[ptr] + ", ";
			ptr = (ptr + 1) % N;
		}
		if (s.length() != 1) {
			s = s.substring(0, s.length() - 2) + "]";
		}
		
		return s;
	}
}
