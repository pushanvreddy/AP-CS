/**
 * City Weather client class
 * 
 * Pushan Reddy Vutukur
 * December 3 2025
 */
import java.util.Scanner;
public class CityWeatherTester 
{

    public static void printWeather(String city, String state, String[] mths, double[] temp, double[] prec, String tempChosen, String precChosen, double avgTemp, double totalPrec) 
    {
        System.out.println();
        System.out.println("           Weather Data");
        System.out.println("      Location: " + city + ", " + state);
        System.out.println("Month          Temperature (" + tempChosen + ")     Precipitation (" + precChosen + ")");
        System.out.println("***************************************************");
        for (int i = 0; i < mths.length; i++) 
        {
            System.out.printf("%-15s", mths[i]);
            System.out.printf("%10.4f", temp[i]);
            System.out.printf("%10.4f%n", prec[i]);
        }
        System.out.println("***************************************************");
        System.out.printf("%-15s", "Average:");
        System.out.printf("%10.4f%n", avgTemp);

        System.out.printf("%-15s", "Total:");
        System.out.printf("%10.4f%n", totalPrec);
    }

    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);

        String city = "Daytona Beach";
        String state = "FL";

        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        double[] temperature = {58.4, 60.0, 64.7, 68.9, 74.8, 79.7, 81.7, 81.5, 79.9, 74.0, 67.0, 60.8};
        double[] precipitation = {3.1, 2.7, 3.8, 2.5, 3.3, 5.7, 5.2, 6.1, 6.6, 4.5, 3.0, 2.7};

        String tempLabel = "F";
        String precipLabel = "in.";

        CityWeather cityWeather = new CityWeather(months, temperature, precipitation);

        System.out.print("Do you want temperature in Fahrenheit or Celsius? (F/C): ");
        String tempChoice = in.next();
        System.out.print("Do you want precipitation in Inches or Centimeters? (in/cm): ");
        String precipChoice = in.next();

        if (tempChoice.equalsIgnoreCase("C")) 
        {
            tempLabel = "C";
            for (int i = 0; i < temperature.length; i++) 
            {
                temperature[i] = cityWeather.convertToC(temperature[i]);
            }
        }

        if (precipChoice.equalsIgnoreCase("cm")) 
        {
            precipLabel = "cm";
            for (int i = 0; i < precipitation.length; i++) 
            {
                precipitation[i] = cityWeather.convertToCm(precipitation[i]);
            }
        }

        double avgTemp = cityWeather.calcAvgTemp();
        double totalPrecip = cityWeather.calcTotalPrec();

        printWeather(city, state, months, temperature, precipitation, tempLabel, precipLabel, avgTemp, totalPrecip);
    }
}