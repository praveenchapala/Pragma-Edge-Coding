import java.util.*;
public class Main{
    public static void printoccurenceindex(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
              System.out.println(i);
            }
            
        }
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int target=scanner.nextInt();
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        printoccurenceindex(arr,target);
        scanner.close();
    }
}
