import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scanner.nextInt();
        }
        int left=0;
        int right=arr.length-1;
        boolean ispalindrome=true;
        while(left<right){
            if(arr[left]!=arr[right]){
                ispalindrome=false;
                break;
            }
            left++;
            right--;
            
        }
        if(ispalindrome){
            System.out.println("Palindome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
    
}
