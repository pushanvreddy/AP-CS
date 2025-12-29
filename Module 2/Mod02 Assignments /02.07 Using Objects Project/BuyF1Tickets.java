
/**
 * The program aims to help the user to buy Formula 1 tickets and print out the recipt
 *
 * Pushan Reddy Vutukur
 * September 27 2025
 */
import java.util.Scanner;
public class BuyF1Tickets
{
  public static double calcTotalPrice (int numTickets, double ticketPrice)
  {
      double totalPrice = (double) numTickets * ticketPrice;
      return totalPrice;
  }
  
  public static void main(String [] args)
  {
      Scanner in = new Scanner(System.in);
      
      String fullName;
      String grandPrix;
      String date;
      String cardNumber;
      String last4CardNum;
      String cardDetailsRedacted;
      int numTickets;
      int pinNumber;
      double ticketPrice;
      
    
      System.out.print("Please state your first and last name: ");
      fullName = in.nextLine();
      
      System.out.print("Enter today's date (mm/dd/yyyy): ");
      date = in.nextLine();
      
      System.out.print("Which Country's grand prix would you like to see? ");
      grandPrix = in.nextLine();
      
      System.out.print("How many tickets? ");
      numTickets = in.nextInt();
      in.nextLine();
      
      System.out.print("What is the ticket price? $");
      ticketPrice = in.nextDouble();
      in.nextLine(); 
      
      System.out.print("What is your debit/credit number (#### #### #### ####): ");
      cardNumber = in.nextLine();
      
      System.out.print("Please enter your pin (####): ");
      pinNumber = in.nextInt();
      
      
      double totalPrice = calcTotalPrice(numTickets, ticketPrice);
      
      last4CardNum = cardNumber.substring(cardNumber.length() - 4);
      cardDetailsRedacted = ("#### #### #### " + last4CardNum);
      
      System.out.println("\n**************************************************");
        System.out.println("**************************************************");
        System.out.println("Your e-Receipt\n");
        System.out.println(date);
        System.out.println("Account: " + cardDetailsRedacted);
        System.out.println("Grand Prix: " + grandPrix);
        System.out.println("Number of Tickets: " + numTickets);
        System.out.println("Ticket Price: $" + ticketPrice);
        System.out.println();
        System.out.println("$" + totalPrice + " will be debited from your account.");
        System.out.println();
        System.out.println("Thank you. Enjoy the " + grandPrix + " Formula 1 Grand Prix!");
        System.out.println("**************************************************");
        System.out.println("**************************************************");

      
      
  }
}