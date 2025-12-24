import java.util.Scanner;
public class A36{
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
        for(int i=0;i<k;i++){
            res[i]=arr[n-k+i];
        }
        for(int i=k;i<n;i++){
            res[i]=arr[i-k];
        }
        for(int num:res){
            System.out.print(num + " ");
        }
    }
}