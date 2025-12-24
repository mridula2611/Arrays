import java.util.Scanner;
public class AD18{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int row = scan.nextInt();
        int col = scan.nextInt();
        int matrix[][] = new int[row][col];
        int trans[][] = new int [col][row];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
            matrix[i][j] = scan.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
           trans[j][i] = matrix[i][j];
            }
        }
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
            System.out.print(trans[i][j] + " " );
            }
            System.out.println();
        }
    }
}