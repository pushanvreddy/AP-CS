/**
 * 
 * Pushan Reddy Vutukur
 * October 10 2025
 * 
 * This Math trick and many more can be found at: http://www.pleacher.com/handley/puzzles/mtricks.html
 *
 */

public class MathTrick 
{
	public static int getRandomNum() 
	{	
		int num = (int)(Math.random() * 900) + 100; // random 100–999
		int firstDigit = num / 100;
		int lastDigit = num % 10;

		while (Math.abs(firstDigit - lastDigit) < 2)
		{
			num = (int)(Math.random() * 900) + 100;
			firstDigit = num / 100;
			lastDigit = num % 10;
		}

		return num;
	}


	public static int reverseDigits(int num)
	{
		int reversed = 0;
		while (num > 0)
		{
			reversed = reversed * 10 + (num % 10);
			num = num / 10;
		}
		return reversed;
	}


	public static String replaceLtr(String str)
	{
		String newStr = "";
		int i = 0;

		while (i < str.length())
		{
			String ch = str.substring(i, i + 1);

			if (ch.equals("0"))
				newStr = newStr + "Y";
			else if (ch.equals("1"))
				newStr = newStr + "M";
			else if (ch.equals("2"))
				newStr = newStr + "P";
			else if (ch.equals("3"))
				newStr = newStr + "L";
			else if (ch.equals("4"))
				newStr = newStr + "R";
			else if (ch.equals("5"))
				newStr = newStr + "O";
			else if (ch.equals("6"))
				newStr = newStr + "F";
			else if (ch.equals("7"))
				newStr = newStr + "A";
			else if (ch.equals("8"))
				newStr = newStr + "I";
			else if (ch.equals("9"))
				newStr = newStr + "B";
			else
				newStr = newStr + ch;

			i++;
		}

		return newStr;
	}

	public static String reverseString(String str)
	{
		String reversed = "";
		int i = str.length() - 1;

		while (i >= 0)
		{
			reversed = reversed + str.substring(i, i + 1);
			i--;
		}

		return reversed;
	}
		
	public static void main(String[] args) 
	{
		int num1 = getRandomNum();
		System.out.println("Random number: " + num1);

		int num2 = reverseDigits(num1);
		System.out.println("Reversed number: " + num2);

		int diff = Math.abs(num1 - num2);
		System.out.println("Difference: " + diff);

		int revDiff = reverseDigits(diff);
		int sum = diff + revDiff;
		System.out.println("Sum (difference + reversed difference): " + sum);

		int multiplied = sum * 1000000;
		System.out.println("After multiplying by 1,000,000: " + multiplied);

		int result = multiplied - 733361573;
		System.out.println("After subtracting 733,361,573: " + result);

		String str = String.valueOf(result);
		String replaced = replaceLtr(str);
		System.out.println("After replacing digits with letters: " + replaced);

		String finalMsg = reverseString(replaced);
		System.out.println("Final reversed message: " + finalMsg);
	} 
}