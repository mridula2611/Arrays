import java.util.Scanner;
public class A14{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan .nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int j = 0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
              int temp = arr[i];
              arr[i] = arr[j];
              arr[j] = temp;
              j++;
            }
        }
        for(int x:arr){
            System.out.print(x + " ");
        }
    }
}