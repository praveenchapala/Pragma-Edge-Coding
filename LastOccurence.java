import java.util.*;
public class Main{
    public static int firstoccurence(int arr[],int target,int size){
        int lastindex=-1;
        for(int i=0;i<size;i++){
            if(arr[i]==target){
                lastindex=i;
            }
            
        }
        return lastindex;
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int target=scanner.nextInt();
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=firstoccurence(arr,target,size);
        System.out.println(result);
        scanner.close();
    }
}
