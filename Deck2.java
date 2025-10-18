import java.util.Stack;
import java.util.*;

public class Deck2 {
	Stack<Card> deck;
	Stack<Card> delt;
	Stack<Card> dealer;

	public Deck2() {
		deck = new Stack<Card>();
		loadDeck();
	}

	public Stack<Card> getDeck() {
		return deck;
	}

// Load the stack with 52 cards in order
	public void loadDeck() {

		for (int j = 1; j <= 4; j++) {
			for (int i = 2; i <= 13; i++) {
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

	public void playBlackJack() {
	    int total = 1000;
	    Scanner in = new Scanner(System.in);

	    while (true) {
	        deck = new Stack<Card>();
	        loadDeck();
	        delt = new Stack<>();
	        dealer = new Stack<>();

	        System.out.println("Would you like to take a seat at the table? (yes/no)");
	        String entry = in.next().toLowerCase();

	        if (entry.equals("no")) {
	            System.out.println("Thank you for playing. Goodbye!");
	            break;
	        }

	        System.out.println("Current Total: $" + total);
	        System.out.println("How much money would you like to wager?");
	        int wager = in.nextInt();

	        int deltsum = 0;
	        int dealSum = 0;
	        completeShuffle();

	        // Deal two cards to the player
	        delt.push(deck.pop());
	        delt.push(deck.pop());

	        // Deal two cards to the dealer
	        dealer.push(deck.pop());
	        dealer.push(deck.pop());

	        deltsum = calculateHandValue(delt);
	        dealSum = calculateHandValue(dealer);

	        System.out.println("Your hand is " + delt.toString());
	        System.out.println("Dealer hand is " + dealer.toString());

	        boolean roundEnded = false;

	        while (true) {
	            System.out.println("Would you like to hit or hold?");
	            String answer = in.next().toLowerCase();

	            if (answer.equals("hit")) {
	                delt.push(deck.pop());
	                deltsum = calculateHandValue(delt);

	                // Dealer's turn
	                while (dealSum < 17) {
	                    dealer.push(deck.pop());
	                    dealSum = calculateHandValue(dealer);
	                }

	                System.out.println("Your hand is " + delt.toString());
	                System.out.println("Dealer hand is " + dealer.toString());
	                System.out.println("Your hand value: " + deltsum);
	                System.out.println("Dealer hand value: " + dealSum);

	                if (deltsum > 21 || dealSum == 21) {
	                    System.out.println("You busted!");
	                    total -= wager;
	                    roundEnded = true;
	                    break;
	                } else if (dealSum > 21 || deltsum == 21) {
	                    System.out.println("You win!");
	                    total += wager;
	                    roundEnded = true;
	                    break;
	                }
	            } else if (answer.equals("hold")) {
	                // Dealer's turn
	                while (dealSum < 17) {
	                    dealer.push(deck.pop());
	                    dealSum = calculateHandValue(dealer);
	                }

	                System.out.println("Your hand is " + delt.toString());
	                System.out.println("Dealer hand is " + dealer.toString());
	                System.out.println("Your hand value: " + deltsum);
	                System.out.println("Dealer hand value: " + dealSum);

	                if (dealSum > 21 || deltsum == 21) {
	                    System.out.println("You win!");
	                    total += wager;
	                } else {
	                    System.out.println("You lose!");
	                    total -= wager;
	                }
	                roundEnded = true;
	                break;
	            } else {
	                System.out.println("Invalid input. Please enter 'hit' or 'hold'.");
	            }
	        }

	        System.out.println("Current Total: $" + total);

	        if (!roundEnded) {
	            System.out.println("Would you like to keep your seat at the table? (yes/no)");
	            entry = in.next().toLowerCase();

	            if (entry.equals("no")) {
	                System.out.println("Thank you for playing. Goodbye!");
	                break;
	            }
	        }
	    }
	}

	// Helper method to calculate hand value considering Aces
	private int calculateHandValue(Stack<Card> hand) {
	    int value = 0;
	    int numAces = 0;

	    for (Card card : hand) {
	        if (card.value() >= 2 && card.value() <= 10) {
	            value += card.value();
	        } else if (card.value() >= 11 && card.value() <= 13) {
	            value += 10;
	        } else if (card.value() == 14) {
	            value += 11;
	            numAces++;
	        }
	    }

	    // Adjust for Aces
	    while (numAces > 0 && value > 21) {
	        value -= 10;
	        numAces--;
	    }

	    return value;
	}

		


	

	public static void main(String[] args) {
// example method calls - you should make your own

		Deck2 a = new Deck2();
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
		a.playBlackJack();
	}
}