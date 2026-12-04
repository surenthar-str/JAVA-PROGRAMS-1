import java.util.Scanner;
public class ThirdSmallest{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("Enter 5 numbers:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int smallest=999;
        int secondSmallest=999;
        int thirdSmallest=999;
        for(int i=0;i<5;i++){
            if(arr[i]<smallest){
                thirdSmallest=secondSmallest;
                secondSmallest=smallest;
                smallest=arr[i];
            }
            else if(arr[i]<secondSmallest && arr[i]!=smallest){
                thirdSmallest=secondSmallest;
                secondSmallest=arr[i];
            }
            else if(arr[i]<thirdSmallest && arr[i]!=secondSmallest && arr[i]!=smallest){
                thirdSmallest=arr[i];
            }
        }
        System.out.println("Third smallest number: " + thirdSmallest);
        sc.close();
    }
}