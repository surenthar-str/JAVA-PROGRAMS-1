import java.util.Scanner;
public class SumofArray{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[2];
        System.out.println("Enter 2 numbers:");
        for(int i=0;i<2;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<2;i++){
            sum+=arr[i];
        }
        System.out.println("Sum of array elements " + sum);
        sc.close();
    }
}