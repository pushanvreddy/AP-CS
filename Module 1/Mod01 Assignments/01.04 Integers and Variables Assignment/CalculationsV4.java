
/**
 * A program that shows and displays different mathematic arithmetics in code
 *
 * Pushan Reddy Vutukur
 * September 9 2025
 */
public class CalculationsV4
{
     public static void main (String [ ] args)
     {
         int iNum1 = 33;
         int iNum2 = 10;
         int iNum3 = 87;
         int iNum4 = 13;
         int iNum5 = 48;
         int iNum6 = 67;
         int iNum7 = 5;
         int iNum8 = 97;
         int iNum9 = 78;
         
         System.out.println("Addition: ");
         System.out.println(iNum1 + " + " + iNum2 + " = " + (iNum1 + iNum2));
         System.out.println("\n");
         
         System.out.println("Subtraction: ");
         System.out.println(iNum3 + " - " + iNum4 + " = " + (iNum3 - iNum4));
         System.out.println("\n");
         
         System.out.println("Multiplication: ");
         System.out.println(iNum5 + " x " + iNum6 + " = " + (iNum5 * iNum6));
         System.out.println("\n");
         
         System.out.println("Division: ");
         System.out.println(iNum2 + " / " + iNum7 + " = " + (iNum2 / iNum7));
         System.out.println("\n");
         
         System.out.println("Modulus: ");
         System.out.println(iNum9 + " % " + iNum1 + " = " + (iNum9 % iNum1));
         System.out.println("\n");
         
         System.out.println("Additional Integer Equations: ");
         System.out.println(iNum1 + " + " + iNum2 + " - " + iNum3 + " = " + (iNum1 + iNum2 - iNum3));
         System.out.println(iNum5 + " - " + iNum8 + " x " + iNum2 + " % " + iNum3 + " = " + (iNum5 - iNum8 * iNum2 % iNum3));
         System.out.println(iNum5 + " - " + iNum7 + " x " + iNum9 + " % " + iNum1 + " / " + iNum3 + " = " + (iNum5 - iNum7 * iNum9 % iNum1 / iNum3));
     }
}