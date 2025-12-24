import java.util.Scanner;
public class AD20{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int matrix[][] = new int[n][n];
        int trans[][] = new int [n][n];
        boolean sym = true;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
            matrix[i][j] = scan.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
           trans[j][i] = matrix[i][j];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(trans[i][j]!=matrix[i][j]){
                sym = false;
                break;
               }
            }
        }
        if(sym){
            System.out.print("is sym");
        }else{
            System.out.print("not");
        }
}
}