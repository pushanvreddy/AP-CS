
/**
 * Uses a 3 digit number inputed by the user to predict and come to the number 
 *
 * Pushan Reddy Vutukur
 * September 29 2025
 */

import java.util.Scanner;

public class MagicTrick
{
    public static void main (String [] args)
    {
        Scanner in = new Scanner(System.in);
        
        String fullName;
        String firstInitial;
        String lastName;
        String lowerLimitStr;
        String upperLimitStr;
        String sixDigitStr;
        int lowerLimitInt;
        int upperLimitInt;
        int originalRand;
        int step1;
        int step2;
        int step3;
        int step4;
        
        System.out.println("Welcome to Pushan's Magic Show!");
        System.out.println("This program will show you a quick magic trick based on just a few questions!\n");
        
        System.out.print("Please enter your first and last name: ");
        fullName = in.nextLine();
        
        firstInitial = fullName.substring(0, 1);
        lastName = fullName.substring(fullName.indexOf(" ") + 1);

        System.out.print("Enter the minimum number for a 3-digit number: ");
        lowerLimitStr = in.nextLine();
        System.out.print("Enter the maximum number for a 3-digit number: ");
        upperLimitStr = in.nextLine();
        
        lowerLimitInt = Integer.parseInt(lowerLimitStr);
        upperLimitInt = Integer.parseInt(upperLimitStr);
        
        originalRand = (int)(Math.random() * (upperLimitInt - lowerLimitInt + 1)) + lowerLimitInt;
        
        step1 = originalRand * 1000 + originalRand;
        step2 = step1 / 7;
        step3 = step2 / 11;
        step4 = step3 / 13;
        
        displayResults(firstInitial, lastName, originalRand, step1, step2, step3, step4);
    }
    public static void displayResults(String firstInitial, String lastName, int originalRand, int step1, int step2, int step3, int step4)
    {
        System.out.println("\nWelcome to Pushan's Magic Show, " + firstInitial + ". " + lastName + "!");
        System.out.println("\nYour random number is: " + originalRand);
        System.out.println("The new number is: " + step1);
        System.out.println("Divided by 7 is: " + step2);
        System.out.println("Divided by 11 is: " + step3);
        System.out.println("Divided by 13 is: " + step4);
        System.out.println("\nThe result is back to: " + originalRand);
        System.out.println("\nHave a fun time at my Magic Show today!");
    }
}