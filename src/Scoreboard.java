import java.util.Random;

public class Scoreboard
{
    public static void main(String[] args)
    {
        Random rand = new Random();

        int[][] scores = new int[3][5];

        for (int i = 0; i < scores.length; i++)
        {
            for (int j = 0; j < scores[i].length; j++)
            {
                scores[i][j] = rand.nextInt(101);
            }
        }

        System.out.println(" Scoreboard:");
        for (int i =0; i < scores.length; i++)
        {
            System.out.print("Player " + (i + 1) + ": ");
            for (int j = 0; j < scores[i].length; j++)
            {
                System.out.print(scores[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nTotal Score:");
        for (int i = 0; i < scores.length; i++)
        {
            int total = 0;
            for (int j = 0; j < scores[i].length; j++)
            {
                total += scores[i][j];
            }
            System.out.println("Player " + (i + 1) + " total = " + total);
        }
    }
}