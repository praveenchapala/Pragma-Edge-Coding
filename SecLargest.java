import java.util.*;
public class Main{
    public static int seclargestelement(int arr[]){
        int largest=Integer.MIN_VALUE;
        int seclargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                seclargest=largest;
                largest=arr[i];  
            }
            else if(arr[i]<largest && arr[i]>seclargest){
                seclargest=arr[i];
            }
        }
        if(seclargest==Integer.MIN_VALUE){
            return -1;
        }
        return seclargest;
    
    }

    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int result=seclargestelement(arr);
        System.out.println(result);
    }
}
