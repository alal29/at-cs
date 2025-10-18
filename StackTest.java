import java.util.Stack;
import static java.lang.System.*;

public class StackTest {
	private Stack<String> myStack;

	public StackTest() {
		myStack = new Stack();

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

	public StackTest(String l) {
		System.out.println(myStack);
	}

	
//	public Stack StackTester(String line) {
//
//	}

	public void setStack(String line) {
	}

	public void popEmAll() {
		while(!myStack.isEmpty()) {
			System.out.println(myStack.pop());
		}
	}
	
	public String toString() {
		String ret = myStack.toString();
		return ret;
	}

	public static void main(String[]args) {
		StackTest one = new StackTest();
		System.out.println(one);;
		one.popEmAll();
		
	}
	
}