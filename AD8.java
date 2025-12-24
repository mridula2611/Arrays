import java.util.Scanner;
public class AD8{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            arr[i][j]=scan.nextInt();
            }
        }
        int min= Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j] < min){
                    min = arr[i][j];
                }
            }
        }
        System.out.print(min);
        
    }
}