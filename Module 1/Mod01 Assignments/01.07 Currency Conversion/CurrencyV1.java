/**
 * The Currency class converts an amount of money from a specific
 * country into the equivalent currency of another country given 
 * the current exchange rate.
 *
 * Pushan Reddy Vutukur
 * September 13 2025
 */
public class CurrencyV1
{
    public static void main(String [ ] args)
    {
        
        double startingUSDollars = 6500.00;		

        double nzSpent = 1513;
        double nzExchangeRate = 1.59;
        double dollarsSpentInNewZealand = 0.0;
        double dollarsAfterNewZealand = 0.0;
        
        double sgdSpent = 1003;
        double sgdExchangeRate = 1.22;
        double dollarsSpentInSingapore = 0.0;
        double dollarsAfterSingapore = 0.0;
        
        double uaeSpent = 9923;
        double uaeExchangeRate = 3.44;
        double dollarsSpentInUAE = 0.0;
        double dollarsAfterUAE = 0.0;
        
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("This program converts an amount of money");
        System.out.println("from a specific country into the equivalent");
        System.out.println("currency of another country given the current");
        System.out.println("exchange rate.");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();

        dollarsSpentInNewZealand = nzSpent / nzExchangeRate;
        dollarsAfterNewZealand = startingUSDollars - dollarsSpentInNewZealand;
        System.out.println("NEW ZEALAND");
        System.out.println("New Zealand Dollars Spent: $" + nzSpent);
        System.out.println("US Dollar Equivalent Spent: $" + dollarsSpentInNewZealand);
        System.out.println("Money in US Dollars after New Zealand: $" + dollarsAfterNewZealand + "\n");
        
        dollarsSpentInSingapore = sgdSpent / sgdExchangeRate;
        dollarsAfterSingapore = startingUSDollars - dollarsSpentInSingapore;
        System.out.println("SINGAPORE");
        System.out.println("Singapore Dollars Spent: $" + sgdSpent);
        System.out.println("US Dollar Equivalent Spent: $" + dollarsSpentInSingapore);
        System.out.println("Money in US Dollars after Singapore: $" + dollarsAfterSingapore + "\n");
        
        dollarsSpentInUAE = uaeSpent / uaeExchangeRate;
        dollarsAfterUAE = startingUSDollars - dollarsSpentInUAE;
        System.out.println("UNITED ARAB EMIRATES");
        System.out.println("United Arab Emirates Dirhams Spent: د.إ" + uaeSpent);
        System.out.println("US Dollar Equivalent Spent: د.إ" + dollarsSpentInUAE);
        System.out.println("Money in US Dollars after United Arab Emirates: د.إ" + dollarsAfterUAE + "\n");
        

 		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Souvenir Purchases");
		System.out.println(" (all values in US Dollars) ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");


		int costItem1 = 12;  					
		int budget1 = 100;   				
		int totalItems1 = budget1 / costItem1; 	
		int fundsRemaining1 = budget1 % costItem1;  

		System.out.println("Item 1");
		System.out.println("   Cost per item: $" + costItem1 );
		System.out.println("   Budget: $"+ budget1);
		System.out.println("   Total items purchased: " +  totalItems1);
		System.out.println("   Funds remaining: $"  +  fundsRemaining1 + "\n");


		double costItem2 = 29.99;  						
		int budget2 = 500;   							
		int totalItems2 = (int)(budget2 / costItem2);	
		double fundsRemaining2 = budget2 % costItem2;  	

		System.out.println("Item 2");
		System.out.println("   Cost per item: $" + costItem2 );
		System.out.println("   Budget: $"+ budget2);
		System.out.println("   Total items purchased: " +  totalItems2);
		System.out.println("   Funds remaining: $"  +  fundsRemaining2);

    } 
}
