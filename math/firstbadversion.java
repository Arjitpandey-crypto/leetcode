//leetcode problem:-278
    
import java.util.*;
public class firstbadversion  {
    public static int firstBadVersion(int n, int bad) {
        int left = 1;
        int right = n;
        int ans = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (mid >= bad) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total versions: ");
        int n = sc.nextInt();

        System.out.print("Enter first bad version: ");
        int bad = sc.nextInt();

        int result = firstBadVersion(n, bad);

        System.out.println("First Bad Version: " + result);

    
    }
}

