import java.util.*;
public class Main{
    public static int minelement(int arr[]){
        int minindex=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[minindex]){
                minindex=i;
            }
        }
        return minindex;
    }

    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=minelement(arr);
        System.out.println(result);
    }
}
