import java.util.Scanner;
public class A8{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i = 0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int end = 0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[end] = arr[i];
                end++;
            } 
        }
        for(int i=end;i<n;i++){
            arr[i]=0;
        }
        for(int i=0;i<n;i++){
        System.out.print(arr[i] + " ");
    }
    }
}