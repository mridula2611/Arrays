import java.util.Scanner;
public class A15{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        boolean not = true;
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]>arr[i+1])
            not = false;
            break;
        }
        if(not){
            System.out.print("Asceneding");
        }else{
            System.out.println("Not");
        }
    }
}