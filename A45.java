import java.util.Scanner;
public class A45{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for (int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        } 
        boolean palin = true;
        for(int i=0;i<n/2;i++){
            if(arr[i] != arr[n-i-1]){
                palin = false;
                break;
            }
        }
        if(palin){
            System.out.print("Palindrome");
        }else{
            System.out.print("Not");
        }
    }
}