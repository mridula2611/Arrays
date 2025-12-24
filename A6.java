import java.util.Scanner;
public class A6{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i] = scan.nextInt();
        }
        int odd = 0;
        for(int i=0;i<arr.length;i++){
             if(arr[i]%2!=0){
                 odd++;
             }
        }
        System.out.print(odd);
    }
}