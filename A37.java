import java.util.Scanner;
public class A37{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scan.nextInt();
        }
        int k = scan.nextInt();
        k = k%n;
        int res[] = new int[n];
        for(int i=0;i<n-k;i++){
            res[i]=arr[i + k];
        }
        for(int i=n-k;i<n;i++){
            res[i]=arr[i-(n-k)];
        }
        for(int num:res){
            System.out.print(num + " ");
        }
    }
}