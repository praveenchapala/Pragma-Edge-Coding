
import java.util.*;

class UnderAgeException extends Exception {

    public String getMessage() {
        return "You are too young";
    }
}

class OverAgeException extends Exception {

    public String getMessage() {
        return "You are too old to apply";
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

            UnderAgeException ue = new UnderAgeException();
            throw ue;

        } else {

            OverAgeException og = new OverAgeException();
            throw og;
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
