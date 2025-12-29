
/**
 * Stores data to calculate power to weight ratio
 *
 * Pushan Reddy Vutukur
 * 10 December 2025
 */
public class PtoWTester
{
    public static void main(String[] args)
    {
        double pwratio = 0.0;
        
        PtoW[] cars = 
        {
            new PtoW("Ferrari F40", 471, 2717),
            new PtoW("Porsche 992.2 GT3 RS", 518, 3260),
            new PtoW("2023 Audi Q7", 335, 4795),
            new PtoW("Lamborghini Aventador", 769, 3472),
            new PtoW("Ferrari LaFerrari", 949, 3495)
        };

        System.out.printf("%-20s %10s %10s %15s%n",
                          "Model", "HP", "Weight", "HP/Weight");
        System.out.println("=====================================================================");

        for (PtoW c: cars)
        {
            pwratio = c.calcPToW();
            System.out.println(c + " " + pwratio);
        }
    }
}