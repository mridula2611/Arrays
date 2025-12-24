import java.util.Scanner;
public class A13{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        boolean dup =false;
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
            if(arr[i] == arr[j]){
              dup = true;
              break;
            }
        }
        if(dup){
            break;
        }
        }
        if(dup){
                System.out.print("duplicate found");
        }else{
            System.out.print("No duplicate found");
        }
    }
}