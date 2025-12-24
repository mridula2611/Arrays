import java.util.*;
public class A35{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr1[] = new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=scan.nextInt();
        }
        int d = scan.nextInt();
        int arr2[] = new int[d];
        for(int i=0;i<d;i++){
            arr2[i]=scan.nextInt();
        }
        int[] merge = new int[arr1.length + arr2.length];
        int k = 0;
        for(int i=0;i<arr1.length;i++){
            merge[k++] = arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            merge[k++]=arr2[i];
        }
        Arrays.sort(merge);
        for(int x:merge){
            System.out.print(x + " ");
        }
    }
}