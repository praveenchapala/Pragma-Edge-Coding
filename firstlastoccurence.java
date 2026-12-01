import java.util.*;
public class Main{
public static void firstlastoccurence(int arr[],int target){
    int firstoccurence=-1;
    int lastoccurence=-1;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
            if(firstoccurence==-1){
                firstoccurence=i;
            }
            lastoccurence=i;
        }
    }
    System.out.println("Firstoccurence:"+firstoccurence);
    System.out.println("LastOccurence:"+lastoccurence);
}
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int target=scanner.nextInt();
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        firstlastoccurence(arr,target);
    }
}
