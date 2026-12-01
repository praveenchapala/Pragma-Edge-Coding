import java.util.*;
public class Main{
public static int issorted(int arr[]){
    int sorted=1;
    for(int i=0;i<arr.length-1;i++){
        if(arr[i]>arr[i+1]){
            sorted=0;
            break;
            
        }
        
    }
    return sorted;
}
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=issorted(arr);
        System.out.println(result);
        
    }
}
