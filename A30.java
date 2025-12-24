import java.util.Scanner;
public class A30{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n-1;i++){
            arr[i]=scan.nextInt();
        }
        int expect = n*(n+1)/2;
        int sum = 0;
        for(int num : arr){
            sum +=num;
        }
        int missing = expect - sum;
        System.out.print(missing);
    }
}