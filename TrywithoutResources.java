//try without resources means here try block is having the resource scanner object so we didnt write any resource within it so it is called try without resources
//so we have to close it by using scanner.close() so that memory leaks wont happen and our system resources will be fine and safe 
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        try{
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        int res=num1/num2;
        System.out.println(res);
        }catch(Exception e){
            System.out.println("Exception is handled");
        }
        finally{
            System.out.println("This is such block which should always executed weather exception occurs or not ocurs");
            scanner.close();
        }
        
    }
}
