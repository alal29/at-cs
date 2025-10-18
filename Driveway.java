import java.util.*;

public class Driveway {
	private Stack<Integer> dw;
	private Stack<Integer> street;

	public Driveway() {
		dw = new Stack<>();
		street = new Stack<>();
	}

	public void driveway() {
		Scanner keyboard = new Scanner(System.in);
		int val = 1;
		while (val != 0) {
			System.out.println("Enter positive integer to add car and negative to remove");
			val = keyboard.nextInt();

			//adds car
			if (val > 0) {
				dw.push(val);
				System.out.println(dw);
			}
			
			//removes car
			if (val < 0) {
				if(dw.isEmpty()) {
					System.out.println("Driveway is empty");
					break;
				}
				if (!dw.contains(val*-1)) {
					System.out.println("That car does not exist in the driveway."); 
				}
				else if(dw.isEmpty()) {
					System.out.println("that car does not exist in the driveway");
					break;
				}
				
				else if (dw.contains(val*-1)) {
//					if(dw.isEmpty()) {
//						System.out.println("XXXThat car does not exist in the driveway");
//						break;
//					}
					while ((dw.peek() != val) && (!dw.isEmpty())) {
						street.push(dw.pop());
					}
					System.out.println(dw.pop());
					while (!street.isEmpty()) {
						dw.push(street.pop());
					}
				}
			}
		}

		System.out.println("Final driveway: " + dw.toString()); 
	}

	
	public static void main(String[] args) {
		Driveway one = new Driveway();
		one.driveway();
	}

}
