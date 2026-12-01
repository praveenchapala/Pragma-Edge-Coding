import java.util.*;
public class Main{
    public static int countgreaterelements(int arr[],int target){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>target){
                count++;
            }
        }
        return count;
    }

    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int target=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=countgreaterelements(arr,target);
        System.out.println(result);
    }
}
