
/**
 * FInd the total number of all the values of a roll anywhere from a 6 sided dice to a 20 sides die
 *
 * Pushan Reddy Vutukur
 * October 6 2025
 */

import java.util.Scanner;
public class Dice
{
    public static void main (String [] args)
    {
        Scanner in = new Scanner(System.in);
        
        int numSides = 0;
        int numThrows;
        int rollNumber = 1;
        int total = 0;
        
        System.out.println("Please enter the number of sides on your dice: ");
        numSides = in.nextInt();
        
        while (numSides < 6 || numSides > 20)
        {
            System.out.println(numSides + " is not a valid entry. Please try again.");
            System.out.println("Please enter the number of sides on your dice: ");
            numSides = in.nextInt();
        }
        
        System.out.println("Please enter number of throws: ");
        numThrows = in.nextInt();
        
        System.out.println("\t\tResults for the " + numSides + "-sided Dice thrown " + numThrows + " times");
        System.out.println("**************************************************************************");
        
        while (rollNumber <= numThrows)
        {
            int roll = (int)(Math.random() * numSides) + 1; 
            System.out.println("Roll " + rollNumber + " is " + roll);
            total += roll;
            rollNumber++;  
        }
        
        System.out.println("\nTotal of all rolls: " + total);
        
        in.close();
    }
}