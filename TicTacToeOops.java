import java.util.*;

class Player 
{
    String name, symbol;

    Player(String name, String symbol) 
    {
        this.name = name;
        this.symbol = symbol;
    }
}

class Board {
    String[][] ticboard = {{"00","01","02"},{"10","11","12"},{"20","21","22"}};

    void Display() 
    {
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) 
            {
                System.out.print(ticboard[i][j] + "  ");
            }
            System.out.println();
        }
    }

    boolean Pos(String pos, String sym) 
    {
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) 
            {
                if (ticboard[i][j].equals(pos)) 
                {
                    ticboard[i][j] = sym;
                    return true;
                }
            }
        }
        return false;
    }

    boolean checkwin() 
    {
        if (ticboard[0][0].equals(ticboard[0][1]) && ticboard[0][1].equals(ticboard[0][2])) return true;
        if (ticboard[1][0].equals(ticboard[1][1]) && ticboard[1][1].equals(ticboard[1][2])) return true;
        if (ticboard[2][0].equals(ticboard[2][1]) && ticboard[2][1].equals(ticboard[2][2])) return true;
        if (ticboard[0][0].equals(ticboard[1][0]) && ticboard[1][0].equals(ticboard[2][0])) return true;
        if (ticboard[0][1].equals(ticboard[1][1]) && ticboard[1][1].equals(ticboard[2][1])) return true;
        if (ticboard[0][2].equals(ticboard[1][2]) && ticboard[1][2].equals(ticboard[2][2])) return true;
        if (ticboard[0][0].equals(ticboard[1][1]) && ticboard[1][1].equals(ticboard[2][2])) return true;
        if (ticboard[2][0].equals(ticboard[1][1]) && ticboard[1][1].equals(ticboard[0][2])) return true;

        return false;
    }
}

public class TicTacToeOops {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        String p1, p2, choice;

        System.out.printf("%15s","*****WELCOME TO*****\n");
        System.out.printf("%15s","    TIC TAC TOE     \n\n");

        do {
            System.out.println("PLAY    EXIT");
            System.out.print("Enter your choice (PLAY/EXIT) : ");
            choice = sc.next().toUpperCase();
            System.out.println();

            if (choice.equals("PLAY")) 
            {

                System.out.print("Enter Player 1 name : ");
                p1 = sc.next().toUpperCase();

                System.out.print("Enter Player 2 name : ");
                p2 = sc.next().toUpperCase();
                System.out.println();

                Player play1 = new Player(p1, "X");
                Player play2 = new Player(p2, "O");

                Board board = new Board();

                System.out.println("X for " + p1);
                System.out.println("O for " + p2);
                System.out.println();

                boolean win = false;
                int count = 0;

                board.Display();

                do {
                    Player cur = (count % 2 == 0) ? play1 : play2;

                    System.out.println("\n" + cur.name + "'s turn");
                    System.out.print("Choose a position : ");
                    String pos = sc.next();
                    boolean valid = board.Pos(pos, cur.symbol);
                    if (!valid) 
                    {
                        System.out.println("Invalid position! Try again.");
                        continue;
                    }

                    board.Display();
                    win = board.checkwin();
                    count++;

                } while (count < 9 && !win);
                if (win) 
                {
                    Player winner = (count % 2 == 1) ? play1 : play2;
                    System.out.println("\n" + winner.name + " WINS!!!!!");
                } 
                else 
                {
                    System.out.println("\nMATCH DRAW!!!!!!");
                }

            } 
            else if (choice.equals("EXIT")) 
            {
                System.out.println("THANK YOU !!!!!!");
            } 
            else 
            {
                System.out.println("Invalid choice");
            }

        } while (choice.equals("PLAY"));
    }
}