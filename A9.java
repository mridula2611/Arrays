import java.util.Scanner;
public class A9{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int arr[] = new int[a];
        for(int i=0;i<a;i++){
            arr[i] = scan.nextInt();
        }
        int j = 0;
        for(int i = 0;i<a;i++){
            if(arr[i] < 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        for(int x : arr){
            System.out.print(x + " ");
        }
    }
}