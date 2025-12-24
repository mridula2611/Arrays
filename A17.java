import java.util.Scanner;
public class A17{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        boolean distinct = true;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
               if(arr[i]==arr[j]){
                distinct = false;
                break;
            }
        }
        if(!distinct){
            break;
        }
        }
        if(distinct){
            System.out.print("All are distinct");
        }else{
            System.out.print("Not distinct");
        }
    }
}