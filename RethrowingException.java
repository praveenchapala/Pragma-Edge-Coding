import java.util.*;
public class Main{
    public static void main(String args[]){
        try{
        divide();
        }
        catch(Exception e){
            System.out.println("Exception is handled in main method");
        }
        
    }
    static void divide() throws Exception{ //here throws is used to give a warning that this method might generate exception and be ready to hand;e it
        Scanner scanner=new Scanner(System.in);
        System.out.println("Divide method started executing");
        try{
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        int res=num1/num2;
        System.out.println(res);
        }
        catch(Exception e){
            System.out.println("Exception is handled in divide method");
            throw e; //rethrowing the exception to the caller method
        }
        finally{
            System.out.println("This block should be executed whateveer happen or not weather exception got or not");
        }
        
    }
}
