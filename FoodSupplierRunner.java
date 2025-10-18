import java.util.*;
import java.io.*;
public class FoodSupplierRunner {

	public static void main(String[] args) throws IOException {

		FoodSupplier one = new FoodSupplier();
		Scanner file = new Scanner(new File("supplyOrders.dat"));
		int count = file.nextInt();
		for(int i = 0; i<=count; i++) {
			String line = file.nextLine();
			one.add(line);
		}
		Scanner keyboard = new Scanner(System.in);
		//int num =1;
		//System.out.println("Welcome! Enter the number for the method you are looking for and 0 to end"
				//+"\n1 - most bugers\n11- Get companies with order on date");
		//while(num!=0) {
		//	if(num ==1) {
				//System.out.println(one.mostBurgers("burgers"));
		//	}
		//}
		
//		System.out.println(one.companyWithMostBurgerOrders("burgers"));
//		//System.out.println(one.storeThatWentLongest());
//		System.out.println(one.mostOrderedInAYear("burgers", 2012));
//		System.out.println(one.mostFinanciallyActiveYear(""));
		
		//System.out.println(one);
		
//		System.out.println(one.mostBurgers("burgers"));
//		System.out.println(one.allOrdersInADay(new Date(115, 3, 2)));
//		System.out.println(one.allOrdersInAMonth(10));

		//one.fileWriterTest();
//		PrintWriter outputFile = new PrintWriter("StudentData.txt");
//		outputFile.println("Jim");
//		outputFile.close();
		
		Date d = new Date(113,02,10);
		Date e = new Date(113,02,15);
		orders o = new orders("McDonalds#19 burgers-1 buns-4 straws-10");
		System.out.println(o.getCompanyName());
		//one.addUserOrder(d, o);	
		
		
		//one.changePrice();	
		System.out.println("On " + d + ", $" + one.moneyOnDate(d) + " was collected");
		System.out.println("Money on the interval " + d + " to " + e + "\t$" +one.moneyOnDateInterval(d, e));
		//System.out.println(one.allTheDates());
		//System.out.println(one.findStoreWithLongestGap(keyboard));
		System.out.println(one.billingStatement("McDonalds", d, e));
		
		one.mostYear();
		one.itemRevenue("cups", 112, "Hardees");
	}

}
