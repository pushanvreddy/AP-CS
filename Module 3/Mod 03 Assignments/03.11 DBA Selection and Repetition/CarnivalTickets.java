/**
 * Finds out users ticket pricing based on age, veteran status and first responder status
 *
 * Pushan Reddy Vutukur
 * October 13 2025
 */

import java.util.Scanner;

public class CarnivalTickets 
{
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        
        String name;
        int age;
        String firstResponder;
        String veteran;
        

        System.out.print("Enter your full name (first and last): ");
        name = in.nextLine();

        System.out.print("Enter your age: ");
        age = in.nextInt();
        in.nextLine();

        System.out.print("Are you a first responder? (Y / N): ");
        firstResponder = in.nextLine();

        System.out.print("Are you a veteran? (Y / N): ");
        veteran = in.nextLine();
        
        double price;
        if (age < 3) 
        {
            price = 2.0;
        } else if (age <= 5) 
        {
            price = 9.0;
        } else if (age <= 18) 
        {
            price = 11.0;
        } else 
        {
            price = 12.0;
        }

        if (age > 18 && (firstResponder.equalsIgnoreCase("Y") || veteran.equalsIgnoreCase("Y"))) 
        {
            price = price / 2.0;
        }
        
        String firstInitial;
        String lastName;
        int randomNum;
        String userID;
        
        int spaceIndex = name.indexOf(" ");
        firstInitial = name.substring(0, 1).toUpperCase();
        lastName = name.substring(spaceIndex + 1);
        randomNum = (int)(Math.random() * 1000 + 1);
        userID = firstInitial + lastName + randomNum;

        printTicket(name, userID, price);

        in.close();
    }
    
    public static void printTicket(String name, String id, double price) 
    {
        System.out.println("Welcome to the APCS Carnival, " + name + "!");
        System.out.println("Your user ID is " + id);
        System.out.println("The cost of your ticket is $" + price + ".");
        System.out.println("Have a great time at the APCS Carnival today!");
    }
}