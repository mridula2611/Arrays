import java.util.*;
public class A22{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        int k = scan.nextInt();
        if(k>n || k<=0){
            System.out.print("Invalid");
            return;
        }
        Arrays.sort(arr);
        int max = arr[n-k];
        System.out.print(max);
    }
}