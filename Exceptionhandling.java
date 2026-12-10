import java.util.*;
public class Main{
    public static void main(String args[]){
        System.out.println("Main started");
        method1();
        System.out.println("Main ended");
        
    }
    static void method1(){  //here this method1 will not able to know that exception is handled in method2() so in method2() after handling the exception we have to throw that exception to the caller method which is  to the method1();
        System.out.println("Method1 started");
        try{
        method2();
        }
        catch(Exception e){
            System.out.println("Exception is handled in method1()");
        }
        System.out.println("Method1 Ended");
    }
    static void method2() throws Exception{  //here throws keyword is used to provide warning to the caller method that exception might generate the caller method be ready to handle it 
        try{
        System.out.println("Method 2 started");
        Scanner scanner = new Scanner(System.in);
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        int res=num1/num2;
        System.out.println(res);
        System.out.println("Method 2 ended");
    }
catch(Exception e){
    System.out.println("Exception is handled program termination normally");
    throw e; 
}
finally{ //this finally block is executed definately before throwing the exception to the caller method so this block is written that mandatrorily this has to be excecuted no matter what you do this has to be executed 
        System.out.println("Finally this block has to printed");
}
    }
}
