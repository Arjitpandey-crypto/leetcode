//leetcode problem:-319

import java.util.*;
public class bulb_switcher {
    public static int bulb(int n){
         return (int)Math.sqrt(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(bulb(n));
    }
}
