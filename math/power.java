
import java.util.*;

public class power {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        int n = sc.nextInt();

        long power = n;

        if (power < 0) {
            x = 1 / x;
            power = -power;
        }

        double ans = 1;

        while (power > 0) {
            ans = ans * x;
            power--;
        }

        System.out.println(ans);

        
    }
}
