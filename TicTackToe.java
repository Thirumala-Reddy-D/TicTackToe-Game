import java.util.*;
class Game{
    char player;
    Scanner sc = new Scanner(System.in);
    public char values[][] = new char[3][3];
    public void startGame(){
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                values[i][j]= ' ';
            }
        }
        player = 'X';
        showBoard();
    }
    public void showBoard(){
        for(int i=0;i<3;i++)
        {
            System.out.println("-------------");
            System.out.println("| "+values[i][0]+" | "+values[i][1]+" | "+values[i][2]+" |");
        }
        System.out.println("-------------");
    }
    public void start(){
        int row,col;
        System.out.println("The player '"+player+"' need to choose two numbers as (0-2)(0-2) :");
        boolean firstTime = true;
        do{
            if(!firstTime)
                System.out.println("Invalid Input positions please check and re-enter or entered the occupied cell number.");
            row = sc.nextInt();
            col = sc.nextInt();
            firstTime = false;
        }while((row > 2 || row < 0 || col > 2|| col < 0) || values[row][col] !=' ');
        values[row][col] = player;
        showBoard();
        char whoWon = checkWon();
        if(whoWon == 'X' || whoWon == 'O'){
            System.out.println("Congratulations to player '"+whoWon+"' you Won the game.!!!\nEnter 1 to play again else enter 0.");
            int play = sc.nextInt();
            if(play == 1){
                startGame();
                start();
            }
            else 
                return;
        }
        else if(whoWon == 'N')
        {
            System.out.println("The game was 'DRAW'.\nEnter 1 to play again else enter 0.");
            int play = sc.nextInt();
            if(play == 1){
                startGame();
                start();
            }
            else 
                return;
        }
        player = (player == 'X')?'O':'X';
        start();
    }
    public char checkWon(){
        for(int i=0;i<3;i++)
        {
            if(values[i][0]!=' ' && values[i][0]==values[i][1] && values[i][1]==values[i][2]){
                return values[i][0];
            }
        }
        for(int i=0;i<3;i++)
        {
            if(values[0][i]!=' ' && values[0][i]==values[1][i] && values[1][i]==values[2][i]){
                return values[0][i];
            }
        }
        if(values[0][0]!=' ' && values[0][0]==values[1][1] && values[1][1] == values[2][2])
            return values[2][2];
        if(values[0][2]!=' ' && values[0][2]==values[1][1] && values[1][1] == values[2][0])
            return values[1][1];
        boolean hasEmpty = false;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                if(values[i][j]==' ')
                hasEmpty = true;
            }
        }
        if(!hasEmpty)return 'N';
        return ' ';
    }
}
public class TicTackToe {
    public static void main(String a[])
    {
        Game g = new Game();
        System.out.println("Welcome to the Thirumala's Tic-Tack-Toe Game.");
        g.startGame();
        g.start();
    }
}
