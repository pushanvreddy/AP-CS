
/**
 * This code fins the hypotenuse of a triangle using pythagoream theorem 
 *
 * Pushan Reddy Vutukur
 * September 18 2025
 */
public class PyTheorem
{
    public static void main (String [] args)
    {
        int minNumber = 5;
        int maxNumber = 23;
        
        double sideA1 = (int) (Math.random() * (maxNumber - minNumber + 1) + minNumber);
        double sideB1 = (int) (Math.random() * (maxNumber - minNumber + 1) + minNumber);
        
        double hypotenuse1 = Math.sqrt(Math.pow(sideA1, 2) + Math.pow(sideB1, 2));
        
        
        double sideA2 = (int) (Math.random() * (maxNumber - minNumber + 1) + minNumber);
        double sideB2 = (int) (Math.random() * (maxNumber - minNumber + 1) + minNumber);
        
        double hypotenuse2 = Math.sqrt(Math.pow(sideA2, 2) + Math.pow(sideB2, 2));
        
        System.out.println("Triangle 1: " + "\t" + "Side 1: " + sideA1 + "\t" + "Side 2: " + sideB1 + "\t" + "Hypotenuse: " + hypotenuse1);
        System.out.println("Triangle 2: " + "\t" + "Side 1: " + sideA2 + "\t" + "Side 2: " + sideB2 + "\t" + "Hypotenuse: " + hypotenuse2);
        
    }
}