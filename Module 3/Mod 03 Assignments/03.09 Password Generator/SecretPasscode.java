/**
 * Randomly generate passwords.
 *
 * Pushan Reddy Vutukur
 * 8 October 2025
 * 
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;

public class SecretPasscode
{
    public static void main(String [] args) throws IOException
    {
        String userChoice = "Y";
        int pwLength = 0;
        int randNum = 0; 
        String password = "";

        Scanner in = new Scanner(System.in);
        File file = new File("passwords.txt");
        PrintWriter outFile = new PrintWriter(file);

        System.out.println("Welcome to a simple password generator.");
        System.out.println("The password will include lowercase, uppercase, & numbers.");
	    
        while (userChoice.equalsIgnoreCase("Y"))
        {
            System.out.print("Enter a password length (6 or more): ");
            pwLength = in.nextInt();
            in.nextLine(); 

            while (pwLength < 6)
            {
                System.out.print("Password length too short. Please try again: ");
                pwLength = in.nextInt();
                in.nextLine();
            }

            password = ""; 
            for (int i = 0; i < pwLength; i++)
            {
                int charType = (int)(Math.random() * 3); 
                
                if (charType == 0)
                {
                    randNum = (int)(Math.random() * 10) + 48;
                }
                else if (charType == 1)
                {
                    randNum = (int)(Math.random() * 26) + 65;
                }
                else
                {
                    randNum = (int)(Math.random() * 26) + 97;
                }
                
                password += (char)randNum;
            }
	
            outFile.println(password);
            System.out.println("A password has been written to the text file.");

            System.out.print("Would you like to generate another password? (Y/N): ");
            userChoice = in.nextLine();
        }

        outFile.close();

        Scanner readFile = new Scanner(file);
        System.out.println("Thank you for using the Pass Code Generator.");
        System.out.println("Here are your randomly generated codes:");

        int count = 1;
        while (readFile.hasNext())
        {
            System.out.println(count + ". " + readFile.nextLine());
            count++;
        }

        readFile.close();
        in.close();
    } 
} 