/**
 * City Weather object class
 * 
 * Pushan Reddy Vutukur
 * December 2 2025
 */

public class CityWeather
{
    private String[] months;
    private double[] temperature;
    private double[] precipitation;

    public CityWeather(String[] m, double[] t, double[] p)
    {
        months = m;
        temperature = t;
        precipitation = p;
    }

    public String[] getterMths()
    {
        return months;
    }

    public double[] getterTemp()
    {
        return temperature;
    }

    public double[] getterPrec()
    {
        return precipitation;
    }

    public double calcAvgTemp()
    {
        double total = 0;
        for (int i = 0; i < temperature.length; i++)
        {
            total += temperature[i];
        }
        return total / temperature.length;
    }

    public double calcTotalPrec()
    {
        double total = 0;
        for (int i = 0; i < precipitation.length; i++)
        {
            total += precipitation[i];
        }
        return total;
    }

    public double convertToC(double tempF)
    {
        return (tempF - 32) * (5.0 / 9.0);
    }

    public double convertToCm(double inches)
    {
        return inches * 2.54;
    }
}
