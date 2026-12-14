
import java.util.Scanner;

public class RockPaperScissors
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String playerAMove;
        String playerBMove;
        String result;
        String playAgain;
        boolean done = false;

        do
        {
            playerAMove = getValidMove(in, "Player A");
            playerBMove = getValidMove(in, "Player B");

            if (playerAMove.equals(playerBMove))
            {
                result = moveName(playerAMove) + " vs " + moveName(playerBMove) + " it's a Tie!";
            }
            else if (playerAMove.equals("R"))
            {
                if (playerBMove.equals("S"))
                {
                    result = "Rock breaks Scissors (Player A wins)";
                }
                else
                {
                    result = "Paper covers Rock (Player B wins)";
                }
            }
            else if (playerAMove.equals("P"))
            {
                if (playerBMove.equals("R"))
                {
                    result = "Paper covers Rock (Player A wins)";
                }
                else
                {
                    result = "Scissors cuts Paper (Player B wins)";
                }
            }
            else
            {
                if (playerBMove.equals("P"))
                {
                    result = "Scissors cuts Paper (Player A wins)";
                }
                else
                {
                    result = "Rock breaks Scissors (Player B wins)";
                }
            }

            System.out.println(result);

            playAgain = getYesNo(in);
            done = playAgain.equals("N");
            System.out.println();
        } while (!done);

        System.out.println("Thanks for playing!");
    }

    // Loops until the user enters R, P or S (any case); returns uppercase
    private static String getValidMove(Scanner in, String playerName)
    {
        String move;
        boolean valid;

        do
        {
            System.out.print(playerName + ", enter your move [R/P/S]: ");
            move = in.nextLine().trim().toUpperCase();
            valid = move.equals("R") || move.equals("P") || move.equals("S");
            if (!valid)
            {
                System.out.println("Invalid move: \"" + move + "\". Please enter R, P or S.");
            }
        } while (!valid);

        return move;
    }

    // Loops until the user enters Y or N (any case); returns uppercase
    private static String getYesNo(Scanner in)
    {
        String answer;
        boolean valid;

        do
        {
            System.out.print("Play again? [Y/N]: ");
            answer = in.nextLine().trim().toUpperCase();
            valid = answer.equals("Y") || answer.equals("N");
            if (!valid)
            {
                System.out.println("Invalid entry. Please enter Y or N.");
            }
        } while (!valid);

        return answer;
    }

    private static String moveName(String move)
    {
        if (move.equals("R"))
        {
            return "Rock";
        }
        else if (move.equals("P"))
        {
            return "Paper";
        }
        return "Scissors";
    }
}
