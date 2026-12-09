import java.util.*;
public class Array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         System.out.println("array elements:");
        for(int i=0;i<n;i++){
        System.out.println(arr[i]);
    }
    }
}
//tc:0(n)
//sc:0(n)