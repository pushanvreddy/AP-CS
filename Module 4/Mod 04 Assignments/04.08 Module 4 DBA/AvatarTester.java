
/**
 * Implement the Tester of the Program Avatar
 *
 * Pushan Reddy Vutukur
 * November 8 2025
 */

import java.util.Scanner;

public class AvatarTester 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your avatar's name: ");
        String userName = input.nextLine();

        Avatar player = new Avatar(userName, 0);

        for (int num = 1; num <= 3; num++) 
        {
            System.out.print("Enter level change for game " + num + ": ");
            int change = input.nextInt();
            player.newLevel(change);
        }

        System.out.println("Avatar name: " + player.getName());
        System.out.println("Current level: " + player.getLevel());
        
        input.close();
    }
}