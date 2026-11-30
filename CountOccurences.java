import java.util.*;
public class Main{
    public static int countoccurence(int arr[],int target,int size){
        int count=0;
        for(int i=0;i<size;i++){
            if(arr[i]==target){
                count++;
            }
            
        }
        return count;
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int target=scanner.nextInt();
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=countoccurence(arr,target,size);
        System.out.println(result);
        scanner.close();
    }
}
