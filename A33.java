import java.util.Scanner;
public class A33{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        int target = scan.nextInt();
        int first = 0;
        int last = n-1;
        while(first<=last){
            int mid = (first + last)/2;
            if(arr[mid]==target){
                System.out.print(arr[mid]);
                return;
            }
            if(arr[mid]<target)
               first = mid+1; 
            else
                last = mid - 1;
        }System.out.print(-1);
    } 
}