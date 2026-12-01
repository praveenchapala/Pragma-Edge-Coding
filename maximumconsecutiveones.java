import java.util.*;
public class Main{
public static void maximumconsecutiveones(int arr[]){
    int currstreak=0;
    int maxstreak=0;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==1){
            currstreak++;
            if(currstreak>maxstreak){
                maxstreak=currstreak;
            }
        }
        else{
            currstreak=0;
        }
        
        
        
    }
    System.out.println(maxstreak);
}
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        maximumconsecutiveones(arr);
        
        
    }
}
