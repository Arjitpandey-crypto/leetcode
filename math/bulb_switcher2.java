
    
import java.util.*;

public class bulb_switcher2 {

    public static int flipLights(int n, int presses) {

        n = Math.min(n, 3);

        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            if (presses == 1) {
                return 3;
            }
            return 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bulbs: ");
        int n = sc.nextInt();

        System.out.print("Enter number of presses: ");
        int presses = sc.nextInt();

        int result = flipLights(n, presses);

        System.out.println("Output: " + result);

        sc.close();
    }
}


