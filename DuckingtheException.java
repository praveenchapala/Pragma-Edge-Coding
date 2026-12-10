import java.util.*;
public class Main{
    public static void main(String args[]){
        System.out.println("Main method is started");
        try{
            divide();
        }
        catch(Exception e){
            System.out.println("Exception is handled in main method");
        }
        System.out.println("Main method ended");
    }
    static void divide() throws Exception { //here this method is ducking the exception means it is not interested to handle tthe exception so it is giving warning simply to the caller method that this method might generate exception so be careful and be ready to handle it so this scenario is called ducking the exception
        Scanner scanner=new Scanner(System.in);
        System.out.println("Divide method started");
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        int res=num1/num2;
        System.out.println(res); 
    }
    
}
