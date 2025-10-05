//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String playA = "";
        String playB = "";
        String areDone = "";
        boolean done = false;
        boolean done1 = false;

        do {
            do {

                System.out.println("Enter move for player A [RPS]: ");
                playA = in.nextLine();
                playA = playA.toUpperCase();

                System.out.println("Enter move for player B [RPS]: ");
                playB = in.nextLine();
                playB = playB.toUpperCase();

                System.out.println("\nPlayer A: " + playA + "\nPlayer B: " + playB);

                if (playA.matches("[RPS]") && playB.matches("[RPS)]")) {
                    done = true;
                }else
                    System.out.println("\n Illegal move:\nPlayer A: " + playA + "\nPlayer B: " + playB);

                }while (!done); //play the game
            {
                if (playA.equals("R")) {
                    if (playB.equals("R")) {
                        System.out.println("Rock vs. Rock! It's a Tie!");
                    } else if (playB.equals("P")) {
                        System.out.println("Paper covers rock, player B wins!");
                    } else //PlayerB is scissors
                    {
                        System.out.println("Rock breaks scissors, player A wins!");
                    }
                } else if (playA.equals("P")) {
                    if (playB.equals("R")) {
                        System.out.println("Paper covers rock, Player A wins!");
                    } else if (playB.equals("P")) {
                        System.out.println("Paper vs. Paper! It's a tie!");
                    } else //PlayerB is scissors
                    {
                        System.out.println("Scissors cut paper, Player B wins!");
                    }
                } else //it has to be scissors
                {
                    if (playB.equals("R")) {
                        System.out.println("Rock breaks scissors, player B wins!");
                    } else if (playB.equals("P")) {
                        System.out.println("Scissors cut paper, player A wins!");
                    } else //PlayerB is scissors
                    {
                        System.out.println("Scissors vs. Scissors! It's a tie!");
                    }
                }
            }
            System.out.println("Are you done? [Y/N]: ");
            areDone = in.nextLine();
            if(areDone.equalsIgnoreCase("Y")) {
                done1 = true;
            }
        }while (!done1);
    }
}