import java.util.Scanner;
public class AD48{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        boolean[] present = new boolean[n+1];
        for(int i=0;i<n;i++){
            if(arr[i] > 0 && arr[i] <= n){
                present[arr[i]] = true;
            }
        }
        int miss = 1;
        for(int i = 1;i<=n;i++){
            if(!present[i]){
                miss = i;
                break;
            }
        }
        System.out.print(miss);
    }
}