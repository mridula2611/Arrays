import java.util.Scanner;
public class AD16{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int row = scan.nextInt();
        int col = scan.nextInt();
        int matrix1[][] = new int[row][col];
        int matrix2[][] = new int[row][col];
        int sub[][] = new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               matrix1[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                matrix2[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
             sub[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               System.out.print(sub[i][j] + " ");
            }
        }
    }
}