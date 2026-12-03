import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int index=0;
        int target=scanner.nextInt();
        for(int i=0;i<size;i++){
            if(arr[i]!=target){
                arr[index]=arr[i];
                index++;
            }
        }
        for (int i = 0; i < index; i++) {
    System.out.print(arr[i] + " ");
}
        
    }
}
