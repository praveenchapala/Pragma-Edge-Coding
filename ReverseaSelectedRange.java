import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        
        int left=scanner.nextInt();
        int right=scanner.nextInt();
        if(left<0||right>=size||left>right){
            System.out.println(-1);
            return;
        }
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
        }
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
