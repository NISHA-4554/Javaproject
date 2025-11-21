import java.util.Scanner;

class ForTicTacToe
{
    static boolean checking(String[][] arr)
    {
        if(arr[0][0].equals(arr[0][1])&&arr[0][1].equals(arr[0][2])) return false;
        if(arr[1][0].equals(arr[1][1])&&arr[1][1].equals(arr[1][2])) return false;
        if(arr[2][0].equals(arr[2][1])&&arr[2][1].equals(arr[2][2])) return false;
        if(arr[0][0].equals(arr[1][0])&&arr[1][0].equals(arr[2][0])) return false;
        if(arr[0][1].equals(arr[1][1])&&arr[1][1].equals(arr[2][1])) return false;
        if(arr[0][2].equals(arr[1][2])&&arr[1][2].equals(arr[2][2])) return false;
        if(arr[0][0].equals(arr[1][1])&&arr[1][1].equals(arr[2][2])) return false;
        if(arr[2][0].equals(arr[1][1])&&arr[1][1].equals(arr[0][2])) return false;

        return true;
    }

    void display(String[][] arr)
    {
        for(int i=0; i<3; i++)
        {
            for(int j=0; j<3; j++)
            {
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println("\n");
        }
    }
}

public class TicTacToe
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String name1,name2,choose="",choice;
        boolean bool;

        ForTicTacToe tictactoe=new ForTicTacToe();
        System.out.println("\n\n\n");
        System.out.printf("%15s","*****WELCOME TO*****\n");
        System.out.printf("%15s","    TIC TAC TOE     \n\n\n");

        do
        {
            System.out.println();
            String[][] arr= {{"00","01","02"},{"10","11","12"},{"20","21","22"}};
            int count=0;

            System.out.printf("%1s %15s","PLAY","EXIT\n\n");
            System.out.print("Enter your choice (PLAY/EXIT) : ");
            choice=sc.next().toUpperCase();
            System.out.println();

            if(choice.equals("PLAY"))
            {
                System.out.print("Enter player 1 name : ");
                name1=sc.next().toUpperCase();

                System.out.print("Enter player 2 name : ");
                name2=sc.next().toUpperCase();

                System.out.println("X for "+name1);
                System.out.println("O for "+name2);

                do {
                    if(count%2==0)
                    {
                        System.out.println("\n"+name1 +"'s turn : ");
                        tictactoe.display(arr);
                        System.out.println("Choose where you need to put X ");
                        choose=sc.next();
                    }
                    else
                    {
                        System.out.println("\n"+name2 +"'s turn : ");
                        tictactoe.display(arr);
                        System.out.println("Choose where you need to put O ");
                        choose=sc.next();
                    }

                    for(int i=0; i<3; i++)
                    {
                        for(int j=0; j<3; j++)
                        {
                            if(arr[i][j].equals(choose))
                            {
                                arr[i][j]= (count%2==0) ? "X" : "O";
                            }
                        }
                    }

                    tictactoe.display(arr);
                    bool = ForTicTacToe.checking(arr);  
                    count++;

                    if(count==9) break;

                } while(bool);

                
                if(count==9 && bool!=false)
                {
                    System.out.println("Match Draw!!!!!!");
                }
                else if(count%2==1)   
                {
                    System.out.println(name1 +" wins the match!!!");
                }
                else               
                {
                    System.out.println(name2 +" wins the match!!!");
                }
            }
            else if(choice.equals("EXIT"))
            {
                System.out.println("Bye Bye!!!");
            }
            else
            {
                System.out.println("Invalid input try again!!!!!");
            }

        } while(choice.equals("PLAY"));

        sc.close();
    }
}