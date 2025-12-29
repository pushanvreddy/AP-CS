
/**
 * Finds out the percentage of boys and girls in a family 
 *
 * Pushan Reddy Vutukur
 * October 7 2026
 */

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Family 
{
    public static void main(String[] args) throws IOException 
    {
        File file = new File("familyMembers.txt");

        Scanner inFile = new Scanner(file);

        int totalFamilies = 0;
        int twoBoys = 0;
        int twoGirls = 0;
        int oneBoyOneGirl = 0;

        while (inFile.hasNextLine()) 
        {
            String line = inFile.nextLine().trim();
            totalFamilies++;

            if (line.equals("BB")) 
            {
                twoBoys++;
            } else if (line.equals("GG")) 
            {
                twoGirls++;
            } else if (line.equals("BG") || line.equals("GB")) 
            {
                oneBoyOneGirl++;
            }
        }

        inFile.close();

        double percentageBoys = (double) twoBoys / totalFamilies * 100;
        double percentageGirls = (double) twoGirls / totalFamilies * 100;
        double percentageBoyGirl = (double) oneBoyOneGirl / totalFamilies * 100;

    
        System.out.println("Composition statistics for families with 2 children.\n");
        System.out.println("Total number of families: " + totalFamilies + "\n");
        System.out.println("Number of families with");
        System.out.println("2 boys: " + twoBoys + " represents " + Math.round(percentageBoys) + "%");
        System.out.println("2 girls: " + twoGirls + " represents " + Math.round(percentageGirls) + "%");
        System.out.println("1 boy 1 girl: " + oneBoyOneGirl + " represents " + Math.round(percentageBoyGirl) + "%");
    }
}