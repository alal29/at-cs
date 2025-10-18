import java.util.LinkedList;
import java.util.ListIterator;

public class Fruits {

	LinkedList<String> bowl;

	public Fruits() {
		bowl = new LinkedList<String>();
		bowl.addLast("apple");
		bowl.addLast("banana");
		bowl.addLast("cherry");
		bowl.addLast("lemon");
		bowl.addLast("lime");
		bowl.addLast("orange");
		bowl.addLast("papaya");
		bowl.addLast("strawberry");
		bowl.addLast("watermelon");
	}

	public void display01() {
		System.out.println(bowl);
	}

	public void display02() {
		for (String t : bowl)
			System.out.println(t);
	}

	public void display03() {
		// Uses ListIterator
		ListIterator<String> iter = bowl.listIterator();
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
	}

	public void insert(String fru) {
		ListIterator<String> iter = bowl.listIterator();
		while(iter.hasNext()) {
			if(iter.next().compareTo(fru) > 0) {
				iter.previous();
				iter.add(fru);
				return;
			}
		}
		iter.add(fru);
	}
	
	public void removeFruit(String let) {
		ListIterator<String> iter = bowl.listIterator();
		while(iter.hasNext()) {
			if(iter.next().substring(0, 1).equals(let)){
				iter.remove();
			}
		}
	}
	
	public String fruitChecker(String fru) {
		ListIterator<String> iter = bowl.listIterator();
		while(iter.hasNext()) {
			if(iter.next().equals(fru)) return fru + " is indeed in the list";
		}
		return fru + " is not in the list";
	}
	
//	public LinkedList reverse(LinkedList<String> old) {
//		LinkedList<String> reverse = new LinkedList<>();
//		
//	}
	
	public static void main(String[] args) {
		Fruits one = new Fruits();
//		System.out.println(one.bowl);
		one.display01();
//		one.display03();
		one.insert("coconut");
		one.insert("zebra");
		one.removeFruit("l");
		one.display01();
		System.out.println(one.fruitChecker("plum"));
	}

}
