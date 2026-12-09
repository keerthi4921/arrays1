import java.util.Scanner;
public class Copy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Array Size");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int copy[]=new int[n];
        System.out.println("Enter Array ELements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            copy[i]=arr[i];

        }
        System.out.println("Copied Array");
        for(int i=0;i<n;i++){
            System.out.println(copy[i]);
        }
    }
    
}
