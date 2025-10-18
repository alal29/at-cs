import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.io.*;

public class FoodSupplier {

	private Map<Date, LinkedList<orders>> food;
	private Map<String, Double> prices;

	static String pattern = "MM-dd-yyyy";
	static SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);

	public FoodSupplier() throws IOException {
		food = new TreeMap<>();
		prices = new HashMap<>();

		Scanner file = new Scanner(new File("priceList.dat"));
		// for(int i = 0; i<=8; i++) {
		while (file.hasNext()) {
			String line = file.nextLine();
			if (line.contains("-")) {
				String[] itemAndPrice = line.split("-");
				prices.put(itemAndPrice[0], Double.parseDouble(itemAndPrice[1]));
			}
		}
	}

	public void add(String line) {
		if (line.contains("-")) {
			int month = Integer.parseInt(line.substring(0, line.indexOf("-"))) - 1;
			int day = Integer.parseInt(line.substring(line.indexOf("-") + 1, line.indexOf("-") + 3));
			int year = Integer.parseInt(line.substring(line.indexOf("-") + 4, line.indexOf("-") + 8)) - 1900;
			Date newD = new Date(year, month, day);

			LinkedList<orders> order = new LinkedList<orders>();
			if (!(food.containsKey(newD))) {
				order.add(new orders(line.substring(line.indexOf(" ")) + 1));
				food.put(newD, order);
			} else {
				LinkedList<orders> temp = new LinkedList<orders>();
				temp.add(new orders(line.substring(line.indexOf(" "))));
			}
		}
	}

	// method 1/10
	public String mostBurgers(String prod) {
		int max = 0;
		Date maxDate = new Date();
		for (Date x : food.keySet()) {
			int items = 0;

			for (orders o : food.get(x)) {
				items += o.getProducts().get(prod);
			}
			if (items > max) {
				maxDate = x;
				max = items;
			}
			items = 0;
		}
		// return maxDate;
		String ret = simpleDateFormat.format(maxDate) + " with " + max + " " + prod;
		return ret;
	}

	// method 2/10
	public String companyWithMostBurgerOrders(String p) {
		int max = 0;
		int curr = 0;
		String company = "";
		Set<String> companies = new TreeSet<>();
		for (Date x : food.keySet()) {
			for (orders o : food.get(x)) {
				companies.add(o.getCompanyName());
			}
		}
		for (String comp : companies) {
			for (Date x : food.keySet()) {
				for (orders o : food.get(x)) {
					if (o.getCompanyName().equals(comp)) {
						curr += o.getProducts().get(p);
					}
				}
			}
			if (curr > max) {
				max = curr;
				company = comp;
			}
			curr = 0;
		}
		return company;
	}

	// method 3/10
	public String storeThatWentLongest() {

		Set<String> stores = new TreeSet<>();
		for (Date x : food.keySet()) {
			for (orders o : food.get(x)) {
				stores.add(o.getStore());
			}
		}
		int mostDays = 0;
		int days = 0;
		String store = "";
		Date firstDate;
		for (String st : stores) {
			for (Date x : food.keySet()) {
				for (orders o : food.get(x)) {
					if (o.getStore().equals(st)) {
						firstDate = x;
						store = st;
					}
				}
			}
		}
		return store;
	}

	// method 4/10
	public String mostOrderedInAYear(String prod, int year) {
		year -= 1900;
		int most = 0;
		int curr = 0;
		String comp = "";
		Set<String> companies = new TreeSet<>();
		for (Date x : food.keySet()) {
			for (orders o : food.get(x)) {
				companies.add(o.getCompanyName());
			}
		}

		for (String c : companies) {
			for (Date x : food.keySet()) {
				for (orders o : food.get(x)) {
					if (x.getYear() == year) {
						curr += o.getProducts().get(prod);
					}
				}
			}
			if (curr > most) {
				most = curr;
				comp = c;
			}
		}
		return comp + " entered the most " + prod + " in " + (year + 1900) + " with " + most + " " + prod + " ordered";
	}

	// method 5/10
	public Set allOrdersInADay(Date d) {
		Set<orders> o = new TreeSet<>();
		for (Date x : food.keySet()) {
			if (x.equals(d)) {
				for (orders od : food.get(x)) {
					o.add(od);
				}

			}
		}
		return o;
	}

	public Set allOrdersInAMonth(int month) {
		Set<orders> o = new TreeSet<>();
		for (Date x : food.keySet()) {
			if (x.getMonth() == month) {
				for (orders od : food.get(x)) {
					o.add(od);
				}
			}
		}
		return o;
	}

	// method 2/10
	public Date getDateWithMostBurgerOrders(List<orders> orderList) {
		Map<Date, Integer> burgerOrdersByDate = new HashMap<>();

		for (orders order : orderList) {
			Date orderDate = order.getOrderDate();
			int burgersOrdered = order.getProducts().getOrDefault("burgers", 0);

			burgerOrdersByDate.put(orderDate, burgerOrdersByDate.getOrDefault(orderDate, 0) + burgersOrdered);
		}

		Date dateWithMostBurgerOrders = null;
		int maxBurgerOrders = 0;
		for (Map.Entry<Date, Integer> entry : burgerOrdersByDate.entrySet()) {
			if (entry.getValue() > maxBurgerOrders) {
				maxBurgerOrders = entry.getValue();
				dateWithMostBurgerOrders = entry.getKey();
			}
		}

		return dateWithMostBurgerOrders;
	}

	public String allTheDates() {
		String ret = "";
		for (Date x : food.keySet()) {
			for (orders o : food.get(x)) {
				ret += "" + x + o.getTotItems();
				ret += "\n";
			}
		}
		return ret;
	}

	// method 2/10
	public String getCompanyWithMostBurgers(List<orders> orderList) {
		Map<String, Integer> burgerOrdersByCompany = new HashMap<>();

		for (orders order : orderList) {
			String companyName = order.getCompanyName();
			int burgersOrdered = order.getProducts().getOrDefault("burgers", 0);

			burgerOrdersByCompany.put(companyName, burgerOrdersByCompany.getOrDefault(companyName, 0) + burgersOrdered);
		}

		String companyWithMostBurgers = null;
		int maxBurgerOrders = 0;
		for (Map.Entry<String, Integer> entry : burgerOrdersByCompany.entrySet()) {
			if (entry.getValue() > maxBurgerOrders) {
				maxBurgerOrders = entry.getValue();
				companyWithMostBurgers = entry.getKey();
			}
		}

		return companyWithMostBurgers;
	}

	// method 3/10
	public static String findStoreWithLongestGap(String line) throws ParseException {
		Map<String, Date> lastOrderDateByStore = new HashMap<>();
		Map<String, Long> longestGapByStore = new HashMap<>();

		String[] parts = line.split(" ");
		String storeName = parts[1];
		Date orderDate = new SimpleDateFormat("dd-MM-yyyy").parse(parts[0]);

		// Update the last order date for the store
		Date lastOrderDate = lastOrderDateByStore.getOrDefault(storeName, null);
		lastOrderDateByStore.put(storeName, orderDate);

		// Calculate the gap between the last order date and the current order date
		if (lastOrderDate != null) {
			long gap = (orderDate.getTime() - lastOrderDate.getTime()) / (1000 * 60 * 60 * 24);
			long longestGap = longestGapByStore.getOrDefault(storeName, 0L);
			if (gap > longestGap) {
				longestGapByStore.put(storeName, gap);
			}

		}

		// Find the store with the longest gap between orders
		String storeWithLongestGap = null;
		long maxGap = 0;
		for (Map.Entry<String, Long> entry : longestGapByStore.entrySet()) {
			if (entry.getValue() > maxGap) {
				maxGap = entry.getValue();
				storeWithLongestGap = entry.getKey();
			}
		}

		return storeWithLongestGap;
	}

	// returns the year a company ordered the most items in
	public int mostFinanciallyActiveYear(String company) {
		int mostYear = 2010;
		int mostOrders = 0;
		int currYear = 2010;
		int currOrders = 0;

		for (Date date : food.keySet()) {
			if (date.getYear() != currYear) {
				if (currOrders > mostOrders) {
					mostOrders = currOrders;
					mostYear = currYear;
					currOrders = 0;
					currYear = date.getYear();
				}
			}
			for (orders o : food.get(date)) {
				if (o.getCompanyName().equals(company)) {
					currOrders += Integer.parseInt(o.getTotItems());
				}
			}
		}
		return mostYear;
	}

	// returns a Set of companies that put in orders on given Date
	public Set<String> getCompaniesWithOrdersOnDate(Date targetDate) {
		Set<String> companiesWithOrders = new HashSet<>();
		for (Date x : food.keySet()) {
			if (x.equals(targetDate)) {
				for (orders o : food.get(x)) {
					companiesWithOrders.add(o.getCompanyName());
				}
			}
		}
		return companiesWithOrders;
	}

	public void addUserOrder(Date date, orders ord) throws IOException {
		Scanner input = new Scanner(System.in);
		System.out.println("Do you want your output as Screen or File");
		String answer = input.nextLine();
		if (answer.equalsIgnoreCase("Screen")) {
			System.out.println(date + " " + ord);
		}
		if (answer.equalsIgnoreCase("File")) {
			System.out.println("What is the name of the file you want to print to");
			String filename = input.nextLine();
			if (filename.equals("supplyOrders.dat")) {
				FileWriter fwriter = new FileWriter("supplyOrders.dat", true);
				PrintWriter File = new PrintWriter(fwriter);
				File.print("\n" + date + " " + ord + "\n");
				File.close();
			} else {
				PrintWriter userFile = new PrintWriter(filename);
				userFile.print("" + date + ord);
			}
		}
	}

	public void changePrice() throws IOException {
		Scanner input = new Scanner(System.in);
		System.out.println("What food do you want to change the price of?");
		String answer = input.nextLine();

		Scanner inp = new Scanner(System.in);
		System.out.println("What's the new price");
		String ans = input.nextLine();

		FileWriter fwriter = new FileWriter("priceList.dat", true);
		PrintWriter File = new PrintWriter(fwriter);

		prices.put(answer, Double.parseDouble(ans));
		File.print("\n" + answer + "-" + ans);

		File.close();
	}

	public double moneyOnDate(Date date) throws FileNotFoundException {
		double sum = 0;
		for (orders x : food.get(date)) {
			for (String item : x.getProducts().keySet()) {
				sum += x.getProducts().get(item) * prices.get(item);
			}
		}
		return sum;
	}

	public double moneyOnDateInterval(Date date1, Date date2) throws FileNotFoundException {
		double sum = 0;

		for (Date date : food.keySet()) {
			if (date1.getYear() <= date.getYear() && date1.getMonth() <= date.getMonth()
					&& date1.getDay() <= date.getDay() && date.getYear() <= date2.getYear()
					&& date.getMonth() <= date2.getMonth() && date.getDay() <= date2.getDay()) {

				for (orders x : food.get(date1)) {
					for (String item : x.getProducts().keySet()) {
						sum += x.getProducts().get(item) * prices.get(item);
					}
				}
			}
		}
		return sum;
	}

	public String billingStatement(String company, Date date1, Date date2) throws FileNotFoundException {
		int cokesyrup = 0;
		int burgers = 0;
		int napkins = 0;
		int fries = 0;
		int buns = 0;
		int cups = 0;
		int straws = 0;

		String statement = "BILLING STATEMENT FOR COMPANY: " + company + " ON DATE INTERVAL "
				+ simpleDateFormat.format(date1) + " TO " + simpleDateFormat.format(date2);

		for (Date date : food.keySet()) {
			for (orders o : food.get(date)) {
				if (date1.getYear() <= date.getYear() && date1.getMonth() <= date.getMonth()
						&& date1.getDay() <= date.getDay() && date.getYear() <= date2.getYear()
						&& date.getMonth() <= date2.getMonth() && date.getDay() <= date2.getDay()) {

				}
				cokesyrup += o.getProducts().get("cokesyrup") * prices.get("cokesyrup");
				burgers += o.getProducts().get("burgers") * prices.get("burgers");
				napkins += o.getProducts().get("napkins") * prices.get("napkins");
				fries += o.getProducts().get("fries") * prices.get("fries");
				buns += o.getProducts().get("buns") * prices.get("buns");
				cups += o.getProducts().get("cups") * prices.get("cups");
				straws += o.getProducts().get("straws") * prices.get("straws");
			}
		}
		statement += "\n";
		statement += "BUNS: $" + buns + "\n";
		statement += "BURGERS: $" + burgers + "\n";
		statement += "COKESYRUP: $" + cokesyrup + "\n";
		statement += "CUPS: $" + cups + "\n";
		statement += "FRIES: $" + fries + "\n";
		statement += "NAPKINS: $" + napkins + "\n";
		statement += "STRAWS: $" + straws + "\n";

		return statement;
	}

	public void mostYear() throws IOException {
		Map<Integer, Double> x = new HashMap<>();

		for (Date dat : food.keySet()) {
			if (!(x.containsKey(dat.getYear()))) {
				x.put(dat.getYear(), 0.0);
			}

			x.put(dat.getYear(), x.get(dat.getYear()) + moneyOnDate(dat));
		}
		int year = 0;
		double curr = 0;
		for (Integer i : x.keySet()) {
			if (curr < x.get(i)) {
				year = i;
				curr = x.get(i);
			}
		}

		System.out.println("The year with the most revenue is " + (year + 1900) + " with $" + curr);
	}

	public void itemRevenue(String item, int Year, String company) {
		double rev = 0;
		for (Date d : food.keySet()) {
			for (orders o : food.get(d)) {
				if (o.getProducts().containsKey(item)) {
					String comp = o.getCompanyName();
					if(comp.length()>0 && comp.contains("#")) {
					comp = comp.substring(0, comp.indexOf("#"));
					}
					if (o.getCompanyName().equals(comp)) {
						if (d.getYear() == Year) {
							rev += o.getProducts().get(item) * prices.get(item);
						}
					}
				}
			}
		}
		System.out.println(prices.get("burgers"));
		System.out.println(
				"In the year " + (Year + 1900) + ", " + company + " made $" + rev + " in revenue from " + item);
	}

	public void invoice(Date date) throws FileNotFoundException {
		Map<String, Double> prices = new HashMap<>();
		Scanner file = new Scanner(new File("priceList.dat"));
		for (int i = 0; i <= 8; i++) {
			String line = file.nextLine();
			((FoodSupplier) prices).add(line);
		}

	}

	Map<Date, File> weeklyFiles = new HashMap<>();

	// .print("hello");
	// supplyOrd.close();
	// String filename = "" + ((int)date.getMonth()+1) + "-" + date.getDate() + "-"
	// + ((int) date.getYear()+1900) + ".txt";
	// PrintWriter outputFile = new PrintWriter(new File(filename));

//		Scanner keyboard = new Scanner(System.in);
//		System.out.println("Add your order");
//		PrintWriter outputFile = new PrintWriter("userOrders.txt");

	// outputFile.print("" + date + ord);

	// returns
	public Map getFood() {
		return food;
	}

	public void setFood(Map f) {
		food = f;
	}

	public String toString() {
		String output = "";
		for (Date date : food.keySet()) {

			output += date + " " + food.get(date) + "\n";
		}
		return output;
	}

}
