
/**
 * Calculates the gravitational force on the planet Neptune 
 *
 * Pushan Reddy Vutukur
 * October 19 2025
 */

public class PlanetGravity 
{
    public static void main(String[] args) 
    {
        String planet = "Neptune";
        double diameter = 49532;
        double mass = 1.0247e26;
        double radius;
        double gravity;

        radius = (diameter * 1000) / 2;
        printHeader();
        gravity = calculateGravity(mass, radius);
        printPlanetData(planet, diameter, mass, gravity);
    }

    public static void printHeader()
    {
        System.out.println("Planetary Data");
        System.out.println("-------------------------------------------------------------");
    }

    public static double calculateGravity(double mass, double radius) 
    {
        double G = 6.67e-11;
        double g = (G * mass) / Math.pow(radius, 2);
        return g;
    }

    public static void printPlanetData(String planet, double diameter, double mass, double gravity) 
    {
        System.out.println("Planet: " + planet);
        System.out.println("Diameter: " + diameter);
        System.out.println("Mass: " + mass);
        System.out.println("Gravity: " + gravity);
    }
}