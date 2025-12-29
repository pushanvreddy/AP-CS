
/**
 * Quote how much it will take to sit the user's pet based on type of pet, how many days and how often a day
 *
 * Pushan Reddy Vutukur
 * 5 October 2025
 */

import java.util.Scanner;
public class Quote
{
    public static void main(String [] args)
    {
        Scanner in = new Scanner(System.in);
        
        String name;
        String petName;
        int daysSitting;
        int numVisits;
        String petType;
        
        
        System.out.println("Please enter your name below: ");
        name = in.nextLine();
        
        System.out.println("Please enter your pet's name: ");
        petName = in.nextLine();
        
        System.out.println("How many days will you need a sitting: ");
        daysSitting = in.nextInt();
        
        System.out.println("How many visits would you like to have each day (1 or 2)? ");
        numVisits = in.nextInt();
        
        System.out.println("Select the category that is closest to your pet.");
        System.out.println("[A] Bird");
        System.out.println("[B] Cat");
        System.out.println("[C] Dog");
        System.out.println("[D] Fish");
        System.out.println("[E] Reptile");
        System.out.println("[F] Small Animal");
        System.out.println("Please enter the letter corresponding to you pet: ");
        in.nextLine();
        petType = in.nextLine().toUpperCase();
        
        
        double cost = 0.0;
        boolean validPet = true;
        
        if (petType.equalsIgnoreCase("A")) 
            petType = "Bird";
        else if (petType.equalsIgnoreCase("B")) 
            petType = "Cat";
        else if (petType.equalsIgnoreCase("C")) 
            petType = "Dog";
        else if (petType.equalsIgnoreCase("D")) 
            petType = "Fish";
        else if (petType.equalsIgnoreCase("E")) 
            petType = "Reptile";
        else if (petType.equalsIgnoreCase("F")) 
            petType = "Small Animal";
        else 
            validPet = false;
        
            
        if (petType.equalsIgnoreCase("Bird") && (numVisits == 1 || numVisits == 2))
        {
            if (numVisits == 1) 
            {
                cost = 7.0;
            } 
            else 
            {
                cost = 12.0;
            }
        } 
        else if (petType.equalsIgnoreCase("Cat") && (numVisits == 1 || numVisits == 2)) 
        {
            if (numVisits == 1) 
            {
                cost = 10.0;
            } 
            else 
            {
                cost = 15.0;
            }
        } 
        else if (petType.equalsIgnoreCase("Dog") && (numVisits == 1 || numVisits == 2)) 
        {
            if (numVisits == 1) 
            {
                cost = 15.0;
            } 
            else 
            {
                cost = 20.0;
            }
        } 
        else if (petType.equalsIgnoreCase("Fish") && (numVisits == 1 || numVisits == 2)) 
        {
            if (numVisits == 1) 
            {
                cost = 5.0;
            } 
            else 
            {
                cost = 7.0;
            }
        } 
        else if (petType.equalsIgnoreCase("Reptile") && (numVisits == 1 || numVisits == 2)) 
        {
            if (numVisits == 1) 
            {
                cost = 9.0;
            } 
            else 
            {
                cost = 15.0;
            }
        } 
        else if (petType.equalsIgnoreCase("Small Animal") && (numVisits == 1 || numVisits == 2)) 
        {
            if (numVisits == 1) 
            {
                cost = 12.0;
            } 
            else 
            {
                cost = 17.0;
            }
        } 
        else 
        {
            validPet = false;
        }
       
        
        if (validPet) 
        {
            double total = cost * daysSitting;
            System.out.println("--- Quote Summary ---");
            System.out.print("Customer: " + name + "\t");
            System.out.println("Pet Name: " + petName);
            System.out.print("Days of Service: " + daysSitting + "\t");
            System.out.println("Visits per Day: " + numVisits);
            System.out.println("Total Cost: $" + total);
        } else 
        {
            System.out.println("Error: Invalid pet type entered. Please select from the menu.");
        }
        
        in.close();
    }
}