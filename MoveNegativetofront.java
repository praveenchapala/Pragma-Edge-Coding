import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner= new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int left=0;
        int right=arr.length-1;
        while(left<right){
            while(left<right && arr[left]<0){
                left++;
            }
            while(left<right && arr[right]>=0){
                right--;
            }
            if(left<right){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        }
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
