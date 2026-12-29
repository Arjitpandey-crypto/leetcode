//leetcode problem:-1394
import java.util.*;
public class lucky_integer_array {
    public static int findLucky(int[] arr) {

        int[] freq = new int[501];

        // Frequency count
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }

        // Largest lucky integer find
        for (int i = 500; i >= 1; i--) {
            if (freq[i] == i) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = findLucky(arr);

        System.out.println("Lucky Integer: " + result);
    }
}

