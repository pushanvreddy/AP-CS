
/**
 * Calculates the Power to Weight Ratio
 *
 * Pushan Reddy Vutukur
 * 9 December 2025
 */
public class PtoW
{
    private String model;
    private int horsepower;
    private double weight;

    public PtoW(String m, int hp, double w)
    {
        model = m;
        horsepower = hp;
        weight = w;
    }

    public String getModel() 
    { 
        return model; 
    }
    public int getHorsepower() 
    { 
        return horsepower; 
    }
    public double getWeight() 
    { 
        return weight; 
    }

    public double calcPToW()
    {
        return horsepower / weight;
    }

    public String toString()
    {
        return String.format("%-20s %10d %10.0f", model, horsepower, weight);
    }
}