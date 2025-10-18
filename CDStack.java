import java.util.*;

public class CDStack {

	Stack<String> myStack;

	public CDStack() {

		myStack = new Stack<>();

		myStack.push("Journey");
		myStack.push("Iggy Pop");
		myStack.push("Hall & Oats");
		myStack.push("Genesis");
		myStack.push("Foreigner");
		myStack.push("Eagles");
		myStack.push("Deep Purple");
		myStack.push("Cheap Trick");
		myStack.push("Beatles");
		myStack.push("Aerosmith");

	}

	public void printCDs() {
		while (!myStack.isEmpty()) {
			System.out.println(myStack.pop());
		}
	}

	public void printCDs2() {
		Iterator<String> iter = myStack.iterator();
		while(iter.hasNext())
			System.out.println(iter.next());
	}

	public void printCDs3() {
		for(String x: myStack)
			System.out.println(x);
	}

	public static void main(String[] args) {
		CDStack one = new CDStack();
//		System.out.println(one.myStack);
//		one.printCDs();
//		
//		one.printCDs2();
//		
		one.printCDs3();
		
	}

}
