import java.util.Scanner;
public class A34{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int key = scan.nextInt();
        int first = -1;
        int last = -1;
        for(int i=0;i<n;i++){
            if(arr[i]==key){
                if(first==-1){
                    first =  i;
                }
                last = i;
            }
        }
        System.out.print(first + " " + last);
    }
}