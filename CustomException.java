import java.util.*;
public class Main{
    public static void main(String args[]){
        Bank bnk=new Bank();
        bnk.initiate();
    }
}
class Atm{
    int userpin;
    void takeinput(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the pin");
        userpin=scanner.nextInt();
    }
    void verifypin(int pin) throws Exception{
        if(pin==userpin){
            System.out.println("User is Valid you can acess your account");
        }else{
            InvalidPinException ipe=new InvalidPinException();
            throw ipe;
            
        }
    }
}

class Bank{
    int pin=1234;
    void initiate(){
        Atm atm=new Atm();
        try{
        atm.takeinput();
        atm.verifypin(pin);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}

class InvalidPinException extends Exception{
    public String message(){
        String message="Entered Wrong Pin";
        return message;
}
}
