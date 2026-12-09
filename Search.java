import java.util.Scanner;
public class Search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Array Size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter element to Search:");
        int search=sc.nextInt();
        boolean found=false;
        for(int i=0;i<n;i++){
            if(arr[i]==search){
                System.out.println("Index value of the element"+i);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("element not found");
        }

    }
    
}
