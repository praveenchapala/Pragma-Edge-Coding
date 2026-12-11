//try with resources so here within try we have specified resource of scanner object so we dont worry to cloose using scanner.close() again so this is the java update
import java.util.*;
public class Main{
    public static void main(String args[]){
        try(Scanner scanner=new Scanner(System.in)){
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        int res=num1/num2;
        System.out.println(res);
        }catch(Exception e){
            System.out.println("Exception is handled");
        }
        finally{
            System.out.println("This is such block which should always executed weather exception occurs or not ocurs");
        }
    }
}
