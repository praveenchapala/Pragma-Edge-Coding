import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        int size=scanner.nextInt();
        int arr1[]=new int[size];
        for(int i=0;i<size;i++){
            arr1[i]=scanner.nextInt();
        }
        int element=40;
        int position=4;
        int arr2[]=new int[size+1];
        for(int i=0;i<position;i++){
            arr2[i]=arr1[i];
        }
        arr2[position]=element;
        for(int i=position;i<size;i++){
            arr2[i+1]=arr1[i];
        }
        System.out.println(Arrays.toString(arr2));
        scanner.close();
    }
}
