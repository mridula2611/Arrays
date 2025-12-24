import java.util.Scanner;
public class AD12{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for(int j=0;j<n;j++){
            int max = arr[0][j];
             for(int i=1;i<n;i++){
                if(arr[i][j]>max){
                    max =arr[i][j];
                }
            }
            System.out.println(max + " ");
        }
    }
}