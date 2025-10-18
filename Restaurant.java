import java.util.*;
import java.util.ListIterator;
import java.util.LinkedList;

import static java.lang.System.*;

public class Restaurant
{
	//this method will print the entire list on the screen
   public static void print(ListNode list)
   {
	  while(list.getNext()!=null) {
		  System.out.println(list.getValue());
		  list = list.getNext();
	  }
	  System.out.println(list.getValue());
	   //ListIterator<String> iter = bowl.listIterator();
   }		
	
	//this method will return the number of nodes present in list
	public static int nodeCount(ListNode list)
	{
   	int count=0;
   	if(list.getValue()!=null)count++;
   	while(list.getNext()!=null) {
   		count++;
   		list = list.getNext();
   	}
		return count;
	}
		
	//this method will create a new node with the same value as the first node and add this
	//new node to the list.  Once finished, the first node will occur twice.
	public static void doubleFirst(ListNode list)
	{
		ListNode first = new ListNode(list.getValue(), list.getNext());
		list.setNext(first);
	}

	//this method will create a new node with the same value as the last node and add this
	//new node at the end.  Once finished, the last node will occur twice.
	public static void doubleLast(ListNode list)
	{
		while(list.getNext()!=null) {
			list = list.getNext();
		}
   	ListNode prev= new ListNode(list.getValue(), null);
   	list.setNext(prev);
	}
		
	//method skipEveryOther will remove every other node
	public static void skipEveryOther(ListNode list)
	{
		while(list.getNext()!=null) {
			list.setNext(list.getNext().getNext());
			list = list.getNext();
		}
	}

	//this method will set the value of every xth node in the list
	public static void setXthNode(ListNode list, int x, Comparable value)
	{
		int count=0;
		while(list.getNext()!=null) {
			if(count == x-1) {
				list.setNext(new ListNode(value, list));
				list = list.getNext();
				count = 0;
			}
			else {
				count++;
				list = list.getNext();
			}
		}
	}	

	//this method will remove every xth node in the list
	public static void removeXthNode(ListNode list, int x)
	{
		int count=1;
	}		
}