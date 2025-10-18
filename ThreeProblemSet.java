import java.util.*;

public class ThreeProblemSet {

	public static void reverseDigits(int num) {

		Stack<Integer> myStack = new Stack<>();
		while (!(num < 10)) {
			myStack.push(num % 10);
			num = num / 10;
		}
		myStack.push(num);
		Stack<Integer> revStack = new Stack<>();
		while (!myStack.isEmpty()) {
			revStack.push(myStack.pop());
		}
		while (!revStack.isEmpty()) {
			System.out.print(revStack.pop() + " ");
		}

	}

	public static void reverseSentences(String sent) {
		Stack<String> sentence = new Stack<>();
		Stack<String> newSent = new Stack<>();
		while (sent.length() != 0) {
			System.out.println("j");
			while (sent.substring(0, 1) != ".") {
				System.out.println("h");
				if (sent.indexOf(" ") < sent.indexOf(".")) {
					sentence.push(sent.substring(0, sent.indexOf(" ")));
				} else {
					sentence.push(sent.substring(0, sent.indexOf(".")));
				}
			}
			sent.substring(sent.indexOf("."));
			while (!sentence.isEmpty()) {
				newSent.push(sentence.pop());
			}
		}
		System.out.println(newSent);
	}
	public static void reverseSentences2(String sentence) {
		Stack<String> flip = new Stack<>();
		String fin = "";
		while (sentence.length() != 0) {
			while (sentence.indexOf(".") != 0) {
				if (sentence.indexOf(" ") < sentence.indexOf(".") && sentence.indexOf(" ") != -1) {
					flip.push(sentence.substring(0, sentence.indexOf(" ")));
				}
				if (sentence.indexOf(" ") > sentence.indexOf(".")) {
					flip.push(sentence.substring(0, sentence.indexOf(".")));
				}

				if (sentence.indexOf(" ") < 0) {
					flip.push(sentence);
					break;
				}
				sentence = sentence.substring(sentence.indexOf(" ") + 1);

			}
			while (!flip.isEmpty()) {
				fin += flip.pop() + " ";
			}
			fin += ".";
			if (sentence.length() == 1)
				return;
			sentence = sentence.substring(2);
		}
		System.out.println(fin);
	}

	
	
	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
//
//		System.out.println("Enter a number to reverse");
//		int revInt = keyboard.nextInt();
//		keyboard.nextLine();
//		reverseDigits(revInt);

		reverseSentences2("Mary had a little lamb. Its fleece was white as snow.");
		
		//driveway();
	}

}
