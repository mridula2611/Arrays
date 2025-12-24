*import java.util.Scanner;
public class AD49{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        int max = 0;
        for(int i=0 ;i<n; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        boolean[] present = new boolean[max+1];
        for(int i=0;i<n;i++){
            if(arr[i] > 0 && arr[i] <= n){
                present[arr[i]] = true;
            }
        }
        int miss = -1;
        for(int i = max;i>=1;i--){
            if(!present[i]){
                miss = i;
                break;
            }
        }
        System.out.print(miss);
    }
}+