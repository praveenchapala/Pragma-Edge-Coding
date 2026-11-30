import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        int target=scanner.nextInt();
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        boolean found=false;
        for(int i=0;i<size;i++){
            if(arr[i]==target){
                found=true;
                System.out.println("Element Found at index:"+i);
                break;
            }
        }
        if(!found){
            System.out.println("Element Not Found");
        }
        
        
    }
}
