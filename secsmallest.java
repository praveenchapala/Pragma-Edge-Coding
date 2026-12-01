
import java.util.*;

public class Main {

    public static int secsmallest(int arr[]) {

        int firstsmallest = Integer.MAX_VALUE;
        int secsmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < firstsmallest) {
                secsmallest = firstsmallest;
                firstsmallest = arr[i];

            } else if (arr[i] > firstsmallest && arr[i] < secsmallest) {
                secsmallest = arr[i];
            }
        }

        if (secsmallest == Integer.MAX_VALUE) {
            return -1;
        }

        return secsmallest;
    }

    public static void main(String args[]) {

        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int arr[] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int result = secsmallest(arr);
        System.out.println(result);

        scanner.close();
    }
}
