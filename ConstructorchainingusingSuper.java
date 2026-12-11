
import java.util.*;

class UnderAgeException extends Exception {

    public UnderAgeException(String msg) {
        super(msg);
    }
}

class OverAgeException extends Exception {

    public OverAgeException(String msg){
        super(msg);
    }
}

class DLEligibility {

    int age;
    Scanner scanner = new Scanner(System.in);

    void takeuserinput() {
        System.out.println("Enter your age:");
        age = scanner.nextInt();
    }

    void verify(int age)
            throws UnderAgeException, OverAgeException {

        if (age >= 18 && age <= 65) {

            System.out.println("You are eligible");

        } else if (age < 18) {

            throw new UnderAgeException("You are too young to apply");

        } else {

            throw new OverAgeException("You are too old to apply");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        DLEligibility de = new DLEligibility();

        try {

            de.takeuserinput();
            de.verify(de.age);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}
