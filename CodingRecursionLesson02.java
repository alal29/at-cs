
public class CodingRecursionLesson02 {

	public static String reverseString(String text) {
		if(text.length()==0) return text;
		return text.charAt(text.length()-1) + reverseString(text.substring(0, text.length()-1));
	}


	public static boolean isPalindrome(String text) {
		if(reverseString(text).equals(text)){return true;}
		return false;
	}


	public static int countOddDigits(int num)	{
		if (num==0) return 0;
		int digit = Math.abs(num%10);
		return ((digit%2)==1 ? 1:0) + countOddDigits(Math.abs(num)/10);
	}
}
