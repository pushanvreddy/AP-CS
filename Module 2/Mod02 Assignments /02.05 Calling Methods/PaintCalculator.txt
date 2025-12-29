/**
 * This program calculates the number of gallons of paint you need to paint a square room.
 *
 * Pushan Reddy Vutukur
 * September 26 2025
 */

import java.util.Scanner;
public class PaintCalculator
{
    public static void greeting(String name)
    {
        System.out.println("Hello, " + name + "!");
    }
    
    public static int calcRoomArea(int length, int height)
    {
        int roomArea = length * height * 4;
        return roomArea;
    }
    
    public static double calcPaint(int roomArea, int sqftPerGallon)
    {
        double numGallons = (double) roomArea / sqftPerGallon;
        return numGallons;
    }
    
    public static void main(String [] args)
    {
        Scanner in = new Scanner(System.in);
        String userName;
        int userLength;
        int userHeight;
        int userArea;
        int paintSqft;
        double numberOfGallons;
        
        System.out.print("Please enter your name: ");
        userName = in.nextLine();

        greeting(userName);
        
        System.out.print("Please enter the length of one wall: ");
        userLength = in.nextInt();
        System.out.print("Please enter the height of one wall: ");
        userHeight = in.nextInt();
        
        userArea = calcRoomArea (userLength, userHeight);
        
        System.out.println("Your room's area is: " + userArea + " square feet");
        
        System.out.print("How many square feet does a gallon of your paint cover? ");
        paintSqft = in.nextInt();
        
        numberOfGallons = calcPaint(userArea, paintSqft);        
       
        System.out.println("You need " + numberOfGallons + " gallons of paint to paint your room.");              
    }
}