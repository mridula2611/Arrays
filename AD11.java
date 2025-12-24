import java.util.Scanner;
public class AD11{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int min = arr[i][0];
            for(int j=0;j<n;j++){
                if(arr[i][j]<min){
                    min=arr[i][j];
                }
            }
            System.out.println(min + " ");
        }
    }
}