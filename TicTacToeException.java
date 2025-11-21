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
class Board 
{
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
    int Pos(String pos, String sym) 
    {
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) 
            {
                String coord = "" + i + j;
                if (pos.equals(coord)) 
                {
                    
                    if (ticboard[i][j].equals("X") || ticboard[i][j].equals("O")) 
                    {
                        return -1; 
                    }
                    else 
                    {
                        ticboard[i][j] = sym;
                        return 1; 
                    }
                }
            }
        }
        return 0;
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

public class TicTacToeException {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        String p1, p2, choice;
        System.out.println("\n\n\n");
        System.out.printf("%15s","*****WELCOME TO*****\n");
        System.out.printf("%15s","    TIC TAC TOE     \n\n\n");

        do {
            System.out.printf("%1s %15s","PLAY","EXIT\n\n");
            System.out.print("Enter your choice (PLAY/EXIT) : ");
            choice = sc.next().toUpperCase();
            System.out.println();

            if (choice.equals("PLAY")) 
            {
                System.out.print("\nEnter Player 1 name : ");
                p1 = sc.next().toUpperCase();
                System.out.print("\nEnter Player 2 name : ");
                p2 = sc.next().toUpperCase();
                System.out.println();

                Player play1 = new Player(p1, "X");
                Player play2 = new Player(p2, "O");

                Board board = new Board();

                System.out.println("\n X for " + p1);
                System.out.println("\n O for " + p2);

                boolean win = false;
                int count = 0;
                System.out.println();
                board.Display();

                do {
                    System.out.println();
                    Player cur = (count % 2 == 0) ? play1 : play2;
                    System.out.println("\n" + cur.name + "'s turn \n");

                    boolean valid = false;   
                    int status = 0;

                    do {
                        try {
                            System.out.print("\n Choose where u need to replace (enter coordinate like 00,01,22) : ");
                            String pos = sc.next().trim();
                            System.out.println();

                            status = board.Pos(pos, cur.symbol);

                            if (status == 1) valid = true;
                            else if (status == 0) throw new Exception("Invalid position !!! (use 00..22)");
                            else if (status == -1) throw new Exception("Already Taken!!!");

                        } catch (Exception e) {
                            System.out.println("Exception caught: " + e.getMessage());
                        }
                    } while (!valid);

                    board.Display();
                    win = board.checkwin();
                    count++;
                } while (count < 9 && (!win));

                
                if (win) 
                {
                    
                    int lastPlayer = (count - 1) % 2; 
                    if (lastPlayer == 0) System.out.println("\n" + p1 + "  WINS!!!!!");
                    else System.out.println("\n" + p2 + "  WINS!!!!!");
                } 
                else 
                {
                    System.out.println("\n MATCH DRAW!!!!!!");
                }

            } 
            else if (choice.equals("EXIT")) 
            {
                System.out.println("\n THANK YOU !!!!!!");
            } 
            else 
            {
                System.out.println("\n Invalid choice");
            }
        } while (choice.equals("PLAY"));

        sc.close();
    }
}