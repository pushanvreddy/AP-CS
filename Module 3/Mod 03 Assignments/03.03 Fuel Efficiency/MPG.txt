
/**
 * Calculates how the user is fuel efficiency with information provided about your trip
 *
 * Pushan Reddy Vutukur
 * October 2 2025
 */
import java.util.Scanner;
public class MPG
{
    public static void main (String [] args)
    {
        Scanner in = new Scanner(System.in);
        
        String tripName;
        double milesDriven;
        double gallonsConsumed;
        String carTypeName = "";
        int carType;
        double mpg = 0.0;
        String category = "";
        
        
        System.out.println("Please enter a name for this trip: ");
        tripName = in.nextLine();
        
        System.out.println("Please enter the miles driven on the trip: ");
        milesDriven = in.nextDouble();
        
        System.out.println("Please enter the number of gallons consumed on the trip: ");
        gallonsConsumed = in.nextDouble();
        
        System.out.println("Please enter the type of car driven: 0 for traditional, 1 for hybrid, 2 for electric: ");
        carType = in.nextInt();
        
        if (carType == 0)
        {
            carTypeName = "Traditional";
        }
        else if (carType == 1)
        {
            carTypeName = "Hybrid";
        }
        else if (carType == 2)
        {
            carTypeName = "Electric";
        }
        
        if (carType == 0 || carType == 1)
        {
            mpg = (int)(milesDriven / gallonsConsumed);
        }
        
        if (carType ==2)
        {
            category = "Electric Efficiency";
        }
        else
        {  
            if (mpg < 15)
            {
                category = "Poor";
            }
            else if (mpg < 21)
            {
                category = "Fair";
            }
            else if (mpg < 31)
            {
                category = "Average";
            }
            else if (mpg < 41)
            {
                category = "Good";
            }
            else
            {
                category = "Excellent";
            }
        }
        
        if (carType == 1 && category.equals("Good") || category.equals("Excellent"))
        {
            category = "Hybrid Efficiency";
        }
        
        System.out.println("                 Trip Summary                 ");
        System.out.println("**********************************************");
        
        System.out.println("Trip Name: " + tripName);
        System.out.println("Vehicle Type: " + carTypeName);
        System.out.println("Miles Driven: " + milesDriven);
        System.out.println("Gallons of Gas Used: " + gallonsConsumed);
        System.out.println("Trip MPG: " + mpg);
        System.out.println("Your trip's fuel efficiency: " + category);
    }
}