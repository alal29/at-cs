import java.util.Stack;
import java.util.*;

public class Deck {
	Stack<Card> deck;
	Stack<Card> delt;
	Stack<Card> dealer;

	public Deck() {
		deck = new Stack<Card>();
		loadDeck();
	}

	public Stack<Card> getDeck() {
		return deck;
	}

// Load the stack with 52 cards in order
	public void loadDeck() {

		for (int j = 1; j <= 4; j++) {
			for (int i = 2; i <= 14; i++) {
				deck.push(new Card(j, i));
			}
		}

	}

// Print the stack - for uniformity,
// make 13 rows in four columns, filling
// in each row from left to right
	public String toString() {
		String message = "";
		int counter = 0;
		for (Card x : deck) {
			if (counter % 4 == 0)
				message += "\n";
			message += x + "\t";
			counter++;
		}
		return message;
	}

// Return and remove the top card
	public Card deal() {
		return deck.pop();
	}

// Take the top half of the deck (26 cards) and alternate card by card with
// the bottom half
	public void bridgeShuffle() {
		Stack<Card> temp = new Stack();
		for (int i = 0; i < 26; i++) {
			temp.push(deck.pop());
		}
		reverse();
		Stack<Card> temp2 = new Stack();
		for (int i = 0; i < 26; i++) {
			if (!deck.isEmpty())
				temp2.push(deck.pop());
			if (!temp.isEmpty())
				temp2.push(temp.pop());
		}
		deck = temp2;

	}

// Split the deck at a random spot. Put the stack of cards above the random
// spot below the other cards
	public void cut() {

		Stack<Card> temp = new Stack();
		Stack<Card> temp2 = new Stack();
		int random = (int) (Math.random() * deck.size());

		for (int i = 0; i < random; i++)
			temp.push(deck.pop());

		while (!deck.isEmpty())
			temp2.push(deck.pop());

		while (!temp.isEmpty())
			deck.push(temp.pop());

		while (!temp2.isEmpty())
			deck.push(temp2.pop());

	}

// Complete a bridge shuffle and then cut the deck. Repeat 7 times
	public void completeShuffle() {
		for (int i = 0; i < 7; i++) {
			bridgeShuffle();
			cut();
		}
	}

// Reverse the order of the cards in the deck
	private void reverse() {

		Stack temp = new Stack();
		while (!deck.isEmpty())
			temp.push(deck.pop());
		deck = temp;
	}

// Given a Stack of cards as an explicit parameter,
// reverse the order of the cards in the deck
	private Stack<Card> reverse(Stack<Card> x) {

		Stack temp = new Stack();
		while (!deck.isEmpty())
			temp.push(x.pop());
		x = temp;
		return x;

	}

// Combine two decks, one as the implicit
// parameter, the other as the explicit parameter
	public void combineDecks(Stack<Card> other) {
		while (!other.isEmpty()) {
			deck.push(other.pop());
		}
	}

	public void bust() {
		
		int total = 1000;
		delt = new Stack();
		dealer = new Stack();
		Scanner in = new Scanner(System.in);
		String answer;
		int wager;
		System.out.println("Current Total: $" + total);
		System.out.println("How much money would you like to wager?");
		wager = in.nextInt();

		int deltsum = 0;
		int dealSum =0;
		completeShuffle();
		deltsum += deck.peek().value();
		delt.push(deck.pop());
		deltsum += deck.peek().value();
		delt.push(deck.pop());
		System.out.println("Your hand is " + delt.toString());
		dealSum +=deck.peek().value();
		dealer.push(deck.pop());
		dealSum +=deck.peek().value();
		dealer.push(deck.pop());
		System.out.println("Dealer hand is " + dealer.toString());
		System.out.println("Would you like to hit or hold");
		answer = in.next();

		while (answer.toLowerCase().equals("hit")) {
			deltsum += deck.peek().value();
			delt.push(deck.pop());
			if(dealSum<17 || dealSum<deltsum) {
			dealSum+=deck.peek().value();
			dealer.push(deck.pop());
			}
			if (deltsum > 21 || dealSum == 21) {
				System.out.println(delt.toString());
				System.out.println(dealer.toString());
				System.out.println("You busted");
				total = total -wager;
				System.out.println("Current Total: $" + total);
				System.out.println();
				return;
			}
			else if (dealSum > 21 || deltsum ==21 ) {
				System.out.println(delt.toString());
				System.out.println(dealer.toString());
				System.out.println("You win!");
				total = total +wager;
				System.out.println("Current Total: $" + total);
				System.out.println();
				return;
			}
			
			
			System.out.println("Your hand is " + delt.toString());
			System.out.println("Dealer hand is " + dealer.toString());
			System.out.println("Would you like to hit or hold");
			answer = in.next();
		}
		
		while (answer.toLowerCase().equals("hold")) {
			if(dealSum<17 || dealSum<deltsum) {
				dealSum+=deck.peek().value();
				dealer.push(deck.pop());
			}

			if (dealSum > 21 || deltsum ==21 ) {
				System.out.println(delt.toString());
				System.out.println(dealer.toString());
				System.out.println("You win!");
				total = total +wager;
				System.out.println("Current Total: $" + total);
				System.out.println();
				return;
			}
			
			
			System.out.println("Your hand is " + delt.toString());
			System.out.println("Dealer hand is " + dealer.toString());
			System.out.println("Would you like to hit or hold");
			answer = in.next();
		}
		
		
	
			System.out.println("Your hand: " + delt.toString());
			System.out.println("Dealer hand: " + dealer.toString());

			if ( deltsum > dealSum) {
				System.out.println("You win");
				total = total +wager;
				System.out.println("Current Total: $" + total);
				System.out.println();
			} else {
				System.out.println("You lose");
				total = total -wager;
				System.out.println("Current Total: $" + total);
				System.out.println();
			}
		}

	

	public static void main(String[] args) {
// example method calls - you should make your own

		Deck a = new Deck();
// System.out.println(a.getDeck());
// System.out.println(a);
// a.bridgeShuffle();
// System.out.println(a);
// a.cut();
// System.out.println(a);
//
// a.completeShuffle();
// System.out.println("After 1 bridge shuffle");
// System.out.println(a);
// a.reverse();
// for (int i = 1; i <= 5; i++)
// System.out.println(a.deal());
// System.out.println(a);
		a.bust();
	}
}