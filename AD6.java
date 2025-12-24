import java.util.Scanner;
public class AD6{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[][] = new int[n][n];
        int sum = 0;
        for(int i=0;i<n;i++){
            for(int j =0;j<n;j++){
                arr[i][j]=scan.nextInt();
                if(i==j){
                    sum+=arr[i][j];
                }
                if(i+j == n-1){
                    sum+=arr[i][j];
                }
            }
        }
        if(n%2 != 0){
            sum-=arr[n/2n][n/2];
        }
        System.out.print(sum);
    }
}